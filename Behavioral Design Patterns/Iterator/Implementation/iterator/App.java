package iterator;


import iterator.collection.impl.File;
import iterator.collection.impl.List;
import iterator.iterator.Iterator;

public class App {
    public static void main(String[] args) {
        // Create the collections
        List<Integer> list = new List<>();
        list.Add(1);
        list.Add(3);
        list.Add(5);
        list.Add(7);
        list.Add(9);

        File file = new File("FileForIteratorPattern.txt");
        file.WriteLine("A: Hello World");
        file.WriteLine("B: How are you?");
        file.WriteLine("A: I'm good, thanks for asking");
        file.WriteLine("B: Oh are we just a program?");
        file.WriteLine("A: Yes... it seems so");

        // Iterate the collections in a simple way by using functional programming
        Iterator<Integer> iteratorList = list.CreateIterator();
        iteratorList.Foreach(System.out::println);

        Iterator<String> iteratorFile = file.CreateIterator();
        iteratorFile.Foreach(System.out::println);

        // Iterate the collections by using imperative programming (a little bit custom)
        iteratorList.Reset();
        while (iteratorList.HasMore()) {
            System.out.println(iteratorList.GetNext());
        }

        iteratorFile.Reset();
        while (iteratorFile.HasMore()) {
            System.out.println(iteratorFile.GetNext());
        }


        // Delete the file. This is just because I don't want
        // the file to exist, except to show the example
        file.Delete();
    }
}
