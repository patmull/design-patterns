package iterators;

import collections.CustomCollection;
import item.Item;

public class ForwardIterator implements CustomIterator {

    int searchedItem;
    int currentPosition;
    CustomCollection customCollection;

    public ForwardIterator(CustomCollection collection) {
        // NOTICE: We can use universally some custom collection, we do not need to use the concrete one, this gives
        // the ability to extend the system of different collections and switch the collections in the runtime dynamically
        currentPosition = 0;
        this.customCollection = collection;
    }

    @Override
    public Item getNext() {
        Item returnedItem = this.customCollection.getItemAtPosition(this.currentPosition);
        this.currentPosition++;
        return returnedItem; // to keep short as possible and having the single responsibility principle there, we as hasMore() outside
    }

    @Override
    public boolean hasMore() {
        return this.currentPosition < this.customCollection.getCollectionLength();
    }
}
