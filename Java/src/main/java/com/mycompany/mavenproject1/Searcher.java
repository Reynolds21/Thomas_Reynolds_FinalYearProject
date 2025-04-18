package com.ThomasReynolds.FypCode;

import org.apache.lucene.analysis.en.EnglishAnalyzer;
import org.apache.lucene.document.Document;
import org.apache.lucene.index.DirectoryReader;
import org.apache.lucene.queryparser.classic.QueryParser;
import org.apache.lucene.search.*;
import org.apache.lucene.store.FSDirectory;
import org.apache.lucene.search.similarities.BM25Similarity;
import org.apache.lucene.search.similarities.ClassicSimilarity;

import java.nio.file.Paths;
import java.util.Scanner;

public class Searcher {
    private static final String INDEX_DIR = "FullIndex"; // Path to Lucene index

    public static void main(String[] args) {
        try {
            Scanner scanner = new Scanner(System.in);
            System.out.print("Enter your search query: ");
            String queryStr = scanner.nextLine();
            scanner.close();

            searchIndex(queryStr);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void searchIndex(String queryString) throws Exception {
        // Open Lucene index
        FSDirectory dir = FSDirectory.open(Paths.get(INDEX_DIR));
        DirectoryReader reader = DirectoryReader.open(dir);

        // Create two searchers: one using BM25, one using TF-IDF
        IndexSearcher bm25Searcher = new IndexSearcher(reader);
        bm25Searcher.setSimilarity(new BM25Similarity()); // Default Lucene scoring

        IndexSearcher tfidfSearcher = new IndexSearcher(reader);
        tfidfSearcher.setSimilarity(new ClassicSimilarity()); // TF-IDF scoring

        EnglishAnalyzer analyzer = new EnglishAnalyzer();
        QueryParser parser = new QueryParser("content", analyzer);
        Query query = parser.parse(queryString);

        // Search using BM25
        TopDocs bm25Results = bm25Searcher.search(query, 10);
        ScoreDoc[] bm25Hits = bm25Results.scoreDocs;

        // Search using TF-IDF
        TopDocs tfidfResults = tfidfSearcher.search(query, 10);
        ScoreDoc[] tfidfHits = tfidfResults.scoreDocs;

        // Print results from BM25
        System.out.println("\n🔍 BM25 Search Results:");
        for (ScoreDoc hit : bm25Hits) {
            Document doc = bm25Searcher.doc(hit.doc);
            System.out.println("Title: " + doc.get("title"));
            System.out.println("URL: " + doc.get("url"));
            System.out.println("BM25 Score: " + hit.score);
            System.out.println("----------------------------------");
        }

        // Print results from TF-IDF
        System.out.println("\n🔍 TF-IDF Search Results:");
        for (ScoreDoc hit : tfidfHits) {
            Document doc = tfidfSearcher.doc(hit.doc);
            System.out.println("Title: " + doc.get("title"));
            System.out.println("URL: " + doc.get("url"));
            System.out.println("TF-IDF Score: " + hit.score);
            System.out.println("----------------------------------");
        }

        reader.close();
    }
}
