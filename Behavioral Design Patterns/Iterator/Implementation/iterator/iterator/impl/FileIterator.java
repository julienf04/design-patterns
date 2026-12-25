package iterator.iterator.impl;

import iterator.collection.impl.File;
import iterator.iterator.Iterator;
import java.util.function.Consumer;

public class FileIterator implements Iterator<String> {
    File file;
    Integer lineNumber;

    public FileIterator(File file) {
        this.file = file;
        lineNumber = 0;
    }

    @Override
    public Boolean HasMore() {
        return file.Length() > lineNumber;
    }

    @Override
    public String GetNext() {
        return file.GetAt(lineNumber++);
    }

    @Override
    public void Foreach(Consumer<String> action) {
        while (HasMore()) {
            action.accept(GetNext());
        }
    }

    @Override
    public void Reset() {
        lineNumber = 0;
    }
}
