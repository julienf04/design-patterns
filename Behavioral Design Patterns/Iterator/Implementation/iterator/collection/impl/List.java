package iterator.collection.impl;

import iterator.collection.Collection;
import iterator.iterator.Iterator;
import iterator.iterator.impl.ListIterator;
import java.util.ArrayList;

public class List<T> implements Collection<T> {
    // I won't implement a list from scratch... sorry
    java.util.List<T> list;

    public List() {
        this.list = new ArrayList<T>();
    }

    @Override
    public Iterator<T> CreateIterator() {
        return new ListIterator<T>(this);
    }

    public int Length() {
        return list.size();
    }

    public T GetElementAt(Integer index) {
        return list.get(index);
    }

    public void Add(T element) {
        list.add(element);
    }

    public boolean Remove(T element) {
        return list.remove(element);
    }

    public T RemoveAt(int index) {
        return list.remove(index);
    }
}
