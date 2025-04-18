package com.ThomasReynolds.FypCode;

import org.apache.lucene.analysis.en.EnglishAnalyzer;
import org.apache.lucene.document.*;
import org.apache.lucene.index.*;
import org.apache.lucene.store.FSDirectory;

import java.io.*;
import java.nio.file.Paths;

public class Indexer {
    private static final String INDEX_DIR = "FullIndex";  // Directory for storing the Lucene index
    private static final String TSV_FILE = "CleanDataset.tsv";  // Input dataset file

    public static void main(String[] args) {
        try {
            indexTSV();
            System.out.println("**** INDEXING HAS BEEN COMPLETED ****");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void indexTSV() throws Exception {
        // Set up Lucene components with EnglishAnalyzer for better preprocessing
        FSDirectory dir = FSDirectory.open(Paths.get(INDEX_DIR));
        EnglishAnalyzer analyzer = new EnglishAnalyzer();
        IndexWriterConfig config = new IndexWriterConfig(analyzer);
        IndexWriter writer = new IndexWriter(dir, config);

        // Read the TSV file
        try (BufferedReader br = new BufferedReader(new FileReader(TSV_FILE))) {
            String line;
            boolean firstLine = true; // Skip header row

            while ((line = br.readLine()) != null) {
                if (firstLine) {
                    firstLine = false;
                    continue;
                }

                String[] fields = line.split("\t");

                if (fields.length < 4) continue; // Skip incomplete rows

                String docID = fields[0].trim();
                String articleUrl = fields[1].trim();
                String title = fields[2].trim();
                String content = fields[3].trim();

                // Create a new Lucene document
                Document doc = new Document();
                doc.add(new StringField("docID", docID, Field.Store.YES));        // Exact match
                doc.add(new StoredField("url", articleUrl));                      // For display only
                doc.add(new TextField("title", title, Field.Store.YES));          // Indexed and stored
                doc.add(new TextField("content", content, Field.Store.YES));      // Indexed and stored

                writer.addDocument(doc);
            }
        }

        System.out.println("DOCUMENT COUNT: " + writer.getDocStats().maxDoc);
        writer.close();
        System.out.println("Index successfully created in: " + INDEX_DIR);
    }
}
