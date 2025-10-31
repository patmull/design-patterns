package iterators;

import collections.ConcreteCollectionArray;
import item.Item;

public class BackwardIterator implements CustomIterator {
    int currentPosition;
    ConcreteCollectionArray collection;

    public BackwardIterator(ConcreteCollectionArray collection) {
        this.currentPosition = collection.getCollectionLength();
        this.collection = collection;
    }

    @Override
    public Item getNext() {
        Item returnedItem = collection.getItemAtPosition(this.currentPosition);
        this.currentPosition--;
        return returnedItem; // to keep short as possible and having the single responsibility principle there, we as hasMore() outside
    }

    @Override
    public boolean hasMore() {
        return this.currentPosition > 0;
    }
}
