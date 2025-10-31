package iterator;

import item.Item;
import item.ItemPost;
import item.ItemProfile;

import java.util.ArrayList;
import java.util.LinkedList;

public class ConcreteIteratorArrayList implements Iterator {

    private ArrayList<ItemProfile> collectionArrayList; // the representation of the timeline of posts
    private int position;

    public ConcreteIteratorArrayList(ArrayList<ItemProfile> collectionArrayList) {
        this.collectionArrayList = collectionArrayList;
        this.position = 0;
    }

    // NOTICE: We cannot have the iterator based on some iteration strategy yet because the implementation is tightly coupled
    // to a chosen data structure
    @Override
    public Item getNext() {
        // NOTICE: We are not using the foreach since this is encapsulated thing itself
        this.position += 1;
        return collectionArrayList.get(this.position);
    }

    @Override
    public boolean hasMore() {
        return position < collectionArrayList.size() - 1;
    }
}
