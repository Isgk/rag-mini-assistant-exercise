package service;

import model.Document;
import java.util.ArrayList;
import java.util.List;

public class Chunker {

    public List<Document> splitIntoChunks(List<Document> documents, int chunkSize, int overlap) {
        List<Document> chunks = new ArrayList<>();

        for (Document doc : documents) {
            String text = doc.getContent();
            int chunkIndex = 1;

            // TODO 1:
            // Split each document into chunks.
            // Each chunk should contain at most chunkSize characters.
            // The next chunk should start overlap characters before the previous chunk ends.
            // Example: chunkSize = 100, overlap = 20
            // Chunk 1: characters 0-100
            // Chunk 2: characters 80-180
            // Create each chunk as a new Document with:
            // id = original id + "_chunk_" + chunkIndex
            // title = original title + " - chunk " + chunkIndex
            // content = the chunk text

        }

        return chunks;
    }
}
