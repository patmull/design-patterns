package iterator;

import item.Item;

public interface Iterator {

    Item getNext();
    boolean hasMore();
}
