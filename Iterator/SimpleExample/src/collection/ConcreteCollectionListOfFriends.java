package collection;

import item.ItemProfile;
import iterator.ConcreteIteratorArrayList;
import iterator.Iterator;

public class ConcreteCollectionListOfFriends implements Collection {

    Iterator iterator;
    // NOTICE: This is not that great though...
    // yet to use interface, not abstract class, we cannot have a common field
    // and we want interface so we are not doing the inheritance...
    // solution: using createIterator() (see below)

    public ConcreteCollectionListOfFriends(
            Iterator iterator
            /*
            // NOTICE: while we cannot generalize the concrete implementation of the atomic traversal methods getNext() and hasMore(),
            we can generalize what we do with those atomic operations...
            */
    ) {
        this.iterator = iterator;
    }

    // EVEN BETTER:
    public Iterator createIterator() {
        new ConcreteIteratorArrayList();
    }

    public void traverseCollectionAndDoSomething(
    ) {
        /*
        // "old" way without iterator
        for (item.ItemProfile item  : collectionLinkedList) {
            item.doSomething();
        } */
        System.out.println("Sending notification to all friends...");
        while(iterator.hasMore()) {
            ItemProfile currentItemProfile = (ItemProfile) iterator.getNext();
            currentItemProfile.doSomething("Hi! " + currentItemProfile + ". You are invited to my birthday party!");
        }
    }
}
