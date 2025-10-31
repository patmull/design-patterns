package collections;

import item.Item;
import iterators.BackwardIterator;
import iterators.ForwardIterator;

import java.util.ArrayList;

public class ConcreteCollectionArray implements CustomCollection {

    public Item[] arrayOfItems;

    public ConcreteCollectionArray() {
        arrayOfItems = this.loadDataForConcreteCollectionArray();
    }

    public Item[] loadDataForConcreteCollectionArray() {
        Item item1 = new Item(1);
        Item item2 = new Item(2);
        Item item3 = new Item(3);
        Item item4 = new Item(4);
        Item item5 = new Item(5);

        Item[] items = {item1, item2, item3, item4, item5};
        return items;
    }

    public Item getItemAtPosition(int position) {
        return arrayOfItems[position];
    }

    @Override
    public int getCollectionLength() {
        return arrayOfItems.length;
    }

    @Override
    public ForwardIterator createForwardIterator() {
        return new ForwardIterator(this);
    }

    @Override
    public BackwardIterator createBackwardIterator() {
        return new BackwardIterator(this);
    }
}
