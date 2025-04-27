package com.ThomasReynolds.FypCode;

import org.apache.lucene.analysis.en.EnglishAnalyzer;
import org.apache.lucene.document.Document;
import org.apache.lucene.index.DirectoryReader;
import org.apache.lucene.queryparser.classic.QueryParser;
import org.apache.lucene.search.*;
import org.apache.lucene.search.similarities.*;
import org.apache.lucene.store.FSDirectory;

import java.io.*;
import java.nio.file.Paths;

public class Searcher2 {
    public static void main(String[] args) {
        if (args.length < 2) {
            System.err.println("Usage: java Searcher2 <indexDir> <queryFile>");
            System.exit(1);
        }

        String indexDir = args[0];
        String queryFile = args[1];

        try {
            runModel(indexDir, queryFile, "bm25", new BM25Similarity());
            runModel(indexDir, queryFile, "lmdir", new LMDirichletSimilarity(2000));
            runModel(indexDir, queryFile, "lmjm", new LMJelinekMercerSimilarity(0.1f));
            runModel(indexDir, queryFile, "tfidf", new ClassicSimilarity());
            System.out.println("Retrieval complete. All result files generated.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void runModel(String indexDir, String queryFile, String modelName, Similarity similarity) throws Exception {
        FSDirectory dir = FSDirectory.open(Paths.get(indexDir));
        DirectoryReader reader = DirectoryReader.open(dir);
        IndexSearcher searcher = new IndexSearcher(reader);
        searcher.setSimilarity(similarity);

        EnglishAnalyzer analyzer = new EnglishAnalyzer();
        QueryParser parser = new QueryParser("content", analyzer);

        BufferedReader br = new BufferedReader(new FileReader(queryFile));
        BufferedWriter writer = new BufferedWriter(new FileWriter("retrieval_results_" + modelName + ".trec"));

        String line;
        while ((line = br.readLine()) != null) {
            String[] parts = line.split("\t");
            if (parts.length != 3) continue;

            String queryId = parts[0];
            String queryText = parts[2];

            // Parse without escaping so Lucene respects boosts (e.g. term^2.0)
            Query query = parser.parse(queryText);
            TopDocs results = searcher.search(query, 1000);

            for (int rank = 0; rank < results.scoreDocs.length; rank++) {
                ScoreDoc sd = results.scoreDocs[rank];
                Document doc = searcher.doc(sd.doc);
                String docId = doc.get("docID");
                float score = sd.score;

                writer.write(String.format("%s\tQ0\t%s\t%d\t%f\t%s\n",
                        queryId, docId, rank + 1, score, modelName));
            }
        }

        writer.close();
        br.close();
        reader.close();

        System.out.println("Finished " + modelName.toUpperCase() + " → retrieval_results_" + modelName + ".trec");
    }
}
