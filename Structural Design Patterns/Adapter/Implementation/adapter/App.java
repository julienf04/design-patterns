package adapter;

public class App {

    public static void main(String[] args) {
        AITextBased ai = new ChatGPTAdapter();
        String generatedPrompt = ai.Prompt("Summarize the latest world news for me.");

        System.out.println(generatedPrompt);
    }
}
