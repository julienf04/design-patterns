package iterator.iterator.impl;

import iterator.collection.impl.List;
import iterator.iterator.Iterator;
import java.util.function.Consumer;

public class ListIterator<T> implements Iterator<T> {
    List<T> list;
    Integer index;

    public ListIterator(List<T> list) {
        this.list = list;
        index = 0;
    }

    @Override
    public Boolean HasMore() {
        return list.Length() > index;
    }

    @Override
    public T GetNext() {
        if (HasMore()) {
            return list.GetElementAt(index++);
        }
        return null;
    }

    @Override
    public void Foreach(Consumer<T> action) {
        while (HasMore()) {
            action.accept(GetNext());
        }
    }

    @Override
    public void Reset() {
        index = 0;
    }
}
