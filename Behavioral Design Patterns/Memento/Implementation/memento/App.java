package memento;

import memento.Editor.Editor;
import memento.Editor.EditorHistory;
import memento.memento.Memento;

public class App {
    public static void main(String[] args) {
        // Instantiate classes
        Editor editor = new Editor();
        EditorHistory editorHistory = new EditorHistory();


        // Oh! The user wants to write something!
        // In any part of the code, you call editor.Write() and create a memento
        // to save the state when and where you consider it.

        // You can save it before each character written, before each minimum change:
        editorHistory.Add(editor.CreateMemento());
        editor.Write("H");
        editorHistory.Add(editor.CreateMemento());
        editor.Write("e");
        editorHistory.Add(editor.CreateMemento());
        editor.Write("l");
        editorHistory.Add(editor.CreateMemento());
        editor.Write("l");
        editorHistory.Add(editor.CreateMemento());
        editor.Write("o");
        editorHistory.Add(editor.CreateMemento());
        editor.Write("!");

        System.out.println(editor.Show());
        editorHistory.Undo();
        System.out.println(editor.Show());
        editorHistory.Undo();
        System.out.println(editor.Show());
        editorHistory.Undo();
        System.out.println(editor.Show());
        editorHistory.Undo();
        System.out.println(editor.Show());
        editorHistory.Undo();
        System.out.println(editor.Show());
        editorHistory.Undo();
        System.out.println(editor.Show());



        // Or you can save it before a bunch of written characters or words, or when some time passed,
        // or when you want
        Memento memento = editor.CreateMemento();
        editorHistory.Add(memento);

        editor.Write("H");
        editor.Write("e");
        editor.Write("l");
        editor.Write("l");
        editor.Write("o");
        editor.Write("!");

        System.out.println(editor.Show());
        editorHistory.Undo();
        System.out.println(editor.Show());
    }
}
