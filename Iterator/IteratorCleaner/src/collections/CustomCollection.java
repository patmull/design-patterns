package collections;

import item.Item;
import iterators.BackwardIterator;
import iterators.ForwardIterator;

public interface CustomCollection {

    Item getItemAtPosition(int position);
    int getCollectionLength();
    ForwardIterator createForwardIterator();
    BackwardIterator createBackwardIterator();
}
