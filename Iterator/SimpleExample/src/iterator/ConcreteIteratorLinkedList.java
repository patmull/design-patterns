package iterator;

import item.Item;
import item.ItemPost;
import item.ItemProfile;

import java.util.LinkedList;

public class ConcreteIteratorLinkedList implements Iterator {

    LinkedList<ItemPost> collectionLinkedList; // the representation of the timeline of posts
    int position;

    public ConcreteIteratorLinkedList(LinkedList<ItemPost> collectionLinkedList) {
        this.collectionLinkedList = collectionLinkedList;
    }

    @Override
    public Item getNext() {
        // NOTICE: We are not using the foreach since this is encapsulated thing itself
        this.position += 1;
        return collectionLinkedList.get(this.position);
        // NOTE: since both LinkedList and ArrayLists are the implementation of the iterator design pattern itself,
        // the code might be the same,
        // but imagine we need to deal with this differently
    }

    @Override
    public boolean hasMore() {
        return position < collectionLinkedList.size() - 1;
    }
}
