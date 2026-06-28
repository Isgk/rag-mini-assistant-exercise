# Mini RAG Assistant Exercise

## Goal
This project is a small Java CLI exercise for practicing the RAG architectural pattern.

RAG means Retrieval-Augmented Generation. The application retrieves relevant text chunks from a small internal knowledge base, builds an augmented prompt, and simulates sending it to a language model.

## Project Structure

```text
rag-mini-assistant-exercise/
├── README.md
└── src/
    ├── Main.java
    ├── model/
    │   └── Document.java
    ├── service/
    │   ├── Chunker.java
    │   ├── Retriever.java
    │   ├── PromptBuilder.java
    │   └── RagService.java
    └── util/
        └── DocumentScore.java
```

## Student Tasks
Complete all TODOs in the following files:

1. `src/service/Chunker.java`
2. `src/service/Retriever.java`
3. `src/service/PromptBuilder.java`
4. `src/service/RagService.java`

## Required TODOs

### TODO 1: Chunking with overlap
Split every document into chunks of maximum `chunkSize` characters.
Each new chunk should start `overlap` characters before the previous chunk ends.

### TODO 2: Hybrid score
Calculate the retrieval score:

```java
hybridScore = 0.6 * vectorScore + 0.4 * keywordScore;
```

### TODO 3: Top-K retrieval
Return only the top K chunks after sorting by score.

### TODO 4: Keyword score
Count how many words from the question appear in the chunk text.

### TODO 5: Prompt augmentation
Build a prompt that contains:

1. Instructions
2. Retrieved context chunks
3. User question
4. Answer prefix

### TODO 6: Ingestion pipeline
Use the `Chunker` inside `RagService` to prepare the chunks.

### TODO 7: Full RAG flow
Inside `ask()`:

1. Retrieve top 3 chunks.
2. Build the augmented prompt.
3. Return the generated answer.

## Compile
From the project root, run:

```bash
javac -d out src/Main.java src/model/*.java src/service/*.java src/util/*.java
```

## Run

```bash
java -cp out Main
```

## Test Questions

Try these questions:

```text
What is RAG?
Why do we use chunk overlap?
Why is hybrid search useful?
What are the disadvantages of RAG?
What is the weather tomorrow?
```

## Expected Behavior
The program should retrieve relevant chunks and print an augmented prompt.

For example, when asking:

```text
What is RAG?
```

The output should include context from `RAG Definition`.

## Submission Requirements
Submit the full project folder or a ZIP file containing:

```text
README.md
src/
```

The project must compile and run from the terminal using the commands above.
