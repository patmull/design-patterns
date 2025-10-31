package collection;

public interface Collection {

    // while we cannot completely generalize the traverse strategy and the collection itself since the implementation
    // of the traversal will differ, we can at least make abstraction of the behaviour above the collection
    void traverseCollectionAndDoSomething();
}
