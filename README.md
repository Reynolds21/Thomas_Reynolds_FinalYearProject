# Investigating the Background Behind News Stories

Final year project, BSc Computer Science, University College Dublin (2025).
Supervised by Dr Derek Greene.

When you read a news story about the latest turn in a long-running issue, you often lack the background to make sense of it. This project builds a retrieval system that takes a news article as the query and returns earlier articles that give it context. It is the **TREC News Track Background Linking task**, run on the TREC Washington Post collection (728,626 articles and blog posts, 2012 to 2021) and scored against NIST relevance judgements.

**Stack:** Java 21, Apache Lucene 8.8.2, Maven · Python, Pandas, BeautifulSoup, Gensim (Word2Vec), NLTK, Matplotlib, Jupyter · trec_eval

## What it does

1. **Preprocessing (Python).** Parses the raw `.jl` collection into a clean TSV. Keeps `docId`, `title`, `article_url` and the sanitised HTML content, strips the HTML with BeautifulSoup, lowercases and removes stopwords. Topic files (the query articles) are parsed from XML into TSV.
2. **Indexing (Java, Lucene).** Builds an inverted index over the full collection. Title and content are analysed with Lucene's `EnglishAnalyzer` (tokenisation, stopwords, stemming). Similarity is set at search time, so every ranking model runs against the same index without rebuilding it.
3. **Retrieval (Java, Lucene).** Four ranking models, each writing the top 1,000 documents per query in TREC run format:
   - BM25
   - LM Dirichlet (mu = 2000)
   - LM Jelinek-Mercer (lambda = 0.1)
   - TF-IDF (Lucene `ClassicSimilarity`)
4. **Query expansion (Python, Gensim).** Trains a Word2Vec model (100 dimensions, window 5, min count 5) on the full corpus. Each query gets the 10 most cosine-similar terms appended. N = 10 gave the most consistent MAP improvement. To stop the new terms taking over the query, original terms are boosted to 3 and expanded terms to 0.3, settled after several rounds of tuning.
5. **Evaluation (trec_eval, Jupyter).** Every run is scored with `trec_eval` against the NIST qrels for the 2018, 2019, 2020 and 2021 topic sets. Metrics: MAP (primary), MRR, Recall, P@k (k = 5, 10, 20, 100) and nDCG@10 (`-m ndcg_cut.10`). The graded qrels (0 to 16) are treated as binary: any non-zero judgement counts as relevant. Results are charted in `Python/Graphs.ipynb`.

The hardest part was not building the system, it was designing the evaluation.

## Results

MAP for each model, original queries against expanded queries:

| Model | 2018 | 2019 | 2020 | 2021 |
| --- | --- | --- | --- | --- |
| BM25 | 0.1397 → **0.1416** | 0.1623 → **0.1652** | 0.2689 → **0.2718** | **0.3119** → 0.3110 |
| LM Dirichlet | **0.1362** → 0.1353 | 0.1548 → **0.1565** | 0.2504 → **0.2525** | **0.3027** → 0.2978 |
| TF-IDF | 0.1242 → **0.1274** | 0.1338 → **0.1368** | 0.2034 → **0.2092** | **0.2368** → 0.2352 |
| LM Jelinek-Mercer | 0.1024 → **0.1064** | 0.1139 → **0.1170** | 0.1793 → **0.1814** | **0.2179** → 0.2156 |

- **BM25 was the strongest model in every year**, on MAP, MRR and P@10, with and without expansion.
- **LM Dirichlet ran close behind on MAP** and led on nDCG@10 in several years, so it was best at putting the most relevant articles at the very top.
- **Query expansion helped in 12 of 16 model-year runs.** The gains were small but repeated across models and years from 2018 to 2020. On the 2021 topics every model dropped slightly with expansion, which suggests the expansion terms suit some topic sets better than others.

![BM25 baseline vs expanded MAP](BM25Comparison.png)

Per-model comparison charts: [BM25](BM25Comparison.png) · [LM Dirichlet](LMDirComparison.png) · [LM Jelinek-Mercer](LMJMComparison.png) · [TF-IDF](TFIDFComparison.png) · [baseline MAP, all models](Python/map_baseline_models.png)

## Repository layout

```
Java/
  pom.xml                         Maven build (Lucene 8.8.2, Java 21)
  src/main/java/.../Indexer.java  builds the Lucene index from CleanDataset.tsv
  src/main/java/.../Searcher2.java runs all four models over a query file
  src/main/java/.../Searcher.java  BM25 and TF-IDF search
  expandedTopics/                 expanded, boosted queries for 2018 to 2021
  expanded_retrieval_resulsts/    TREC run files for every model and year
Python/
  PreProcessing.ipynb             cleaning, topic parsing, Word2Vec training, query expansion
  Graphs.ipynb                    result charts
*.png                             baseline vs expanded comparison charts
```

## Running it

The Washington Post collection and qrels are distributed by NIST under a data agreement, so they are not included here.

1. Run `Python/PreProcessing.ipynb` against the raw collection to produce `CleanDataset.tsv`, the parsed topic files and the Word2Vec model. The notebooks use absolute paths from my machine, so update them first.
2. Build and index: `cd Java && mvn package`, then run `Indexer`.
3. Run `Searcher2` with a topic file (original or expanded) to produce `.trec` run files.
4. Score each run: `./trec_eval qrels.txt results_file.trec` and `./trec_eval -m ndcg_cut.10 qrels.txt results_file.trec`.

## What I would do next

- Try pseudo-relevance feedback as a second expansion method and compare it with Word2Vec.
- Explore dynamic query reformulation, adapting the query as the context changes.
- Look into why expansion hurt on the 2021 topics.
