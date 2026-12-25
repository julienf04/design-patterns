package iterator.collection.impl;

import iterator.collection.Collection;
import iterator.iterator.Iterator;
import iterator.iterator.impl.FileIterator;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class File implements Collection<String> {
    Path path;

    public File(String name) {
        this.path = Path.of(name);
    }

    public File(String name, String path){
        this.path = Path.of(path, name);
    }

    @Override
    public Iterator<String> CreateIterator() {
        return new FileIterator(this);
    }

    public Boolean Write(String text) {
        Boolean success;
        try {
            Files.writeString(path, text, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
            success = true;
        } catch (IOException e) {
            e.printStackTrace();
            success = false;
        }
        return success;
    }

    public Boolean WriteLine(String text) {
        return Write(text + System.lineSeparator());
    }

    public Boolean Delete() {
        Boolean success;
        try {
            success = Files.deleteIfExists(path);
        } catch (IOException e) {
            e.printStackTrace();
            success = false;
        }
        return success;
    }

    public int Length() {
        int length = 0;
        try {
            length = (int)Files.lines(path).count();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return length;
    }

    public String GetAt(int line) {
        String result = null;
        try {
            result = Files.lines(path).skip(line).findFirst().orElse(null);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return result;
    }
}
