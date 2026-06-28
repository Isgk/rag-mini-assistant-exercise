import service.RagService;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        RagService ragService = new RagService();

        System.out.println("Mini RAG Assistant");
        System.out.println("Ask a question or type exit.");

        while (true) {
            System.out.print("\nQuestion: ");
            String question = scanner.nextLine();

            if (question.equalsIgnoreCase("exit")) {
                break;
            }

            String answer = ragService.ask(question);
            System.out.println("\n--- RAG Output ---");
            System.out.println(answer);
        }

        scanner.close();
    }
}
