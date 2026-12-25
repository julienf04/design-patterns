package adapter;

public class ChatGPTAdapter implements AITextBased {
    @Override
    public String Prompt(String prompt) {
        // We call the ChatGPT external service
        // via some communication protocol (like HTTP)

        return "Example generated prompt";
    }
}
