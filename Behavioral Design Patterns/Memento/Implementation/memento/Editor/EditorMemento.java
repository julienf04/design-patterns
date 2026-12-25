package memento.Editor;

import memento.memento.Memento;

public class EditorMemento implements Memento {
    Editor editor;
    String text;

    EditorMemento(Editor editor, String text) {
        this.editor = editor;
        this.text = text;
    }

    @Override
    public void Restore() {
        editor.SetState(text);
    }
}
