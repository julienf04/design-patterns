package mediator.aihistory;

import java.util.ArrayList;
import java.util.List;

public class AIHistory {
    List<QuestionAndAnswerAI> history;

    public AIHistory() {
        this.history = new ArrayList<QuestionAndAnswerAI>();
    }

    public void Add(QuestionAndAnswerAI QandA) {
        history.add(QandA);
    }

    public List<QuestionAndAnswerAI> GetHistory() {
        return history;
    }

    public void Clear() {
        history.clear();
    }
}
