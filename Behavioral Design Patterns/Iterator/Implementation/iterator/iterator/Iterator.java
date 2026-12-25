package iterator.iterator;

import java.util.function.Consumer;

public interface Iterator<T> {
    Boolean HasMore();
    T GetNext();
    void Foreach(Consumer<T> action);
    void Reset();
}
