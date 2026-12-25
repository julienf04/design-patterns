package mediator.aihistory;

public class QuestionAndAnswerAI {
    String question;
    String answer;

    public QuestionAndAnswerAI(String question, String answer) {
        this.question = question;
        this.answer = answer;
    }

    public String GetQuestion() {
        return question;
    }
    public String GetAnswer() {
        return answer;
    }
}
