package memento.Editor;

import java.util.Stack;
import memento.memento.Memento;

public class EditorHistory {
    Stack<Memento> history =  new Stack<>();

    public void Add(Memento memento){
        history.add(memento);
    }

    public void Undo() {
        if(!history.isEmpty()){
            history.pop().Restore();
        }
    }
}
