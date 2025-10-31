package collection;

import iterator.Iterator;

public class ConcreteCollectionTimeline implements Collection {

    Iterator iterator;
    public ConcreteCollectionTimeline(Iterator iterator) {
        this.iterator = iterator;
    }

    public void traverseCollectionAndDoSomething() {
        /*
        // "old" way without iterator
        for (item.ItemProfile item  : collectionLinkedList) {
            item.doSomething();
        } */
        int i = 0;
        while(iterator.hasMore()) {
            String exampleLoadedPostTextFromDb = "content #" + i;
            iterator.getNext().doSomething(exampleLoadedPostTextFromDb);
            i++;
        }
    }
}
