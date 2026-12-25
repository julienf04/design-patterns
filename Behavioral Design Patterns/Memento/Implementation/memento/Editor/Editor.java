package memento.Editor;

import memento.memento.Memento;
import memento.memento.Originator;

public class Editor implements Originator {
    String text = "";

    @Override
    public Memento CreateMemento() {
        return new EditorMemento(this,  text);
    }

    public void SetState(String text) {
        this.text = text;
    }

    public void Write(String text) {
        this.text += text;
    }

    // This function is only to show the state for educational purpose
    public String Show() {
        return text;
    }
}
