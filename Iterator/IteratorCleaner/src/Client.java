import collections.ConcreteCollectionArray;
import item.Item;
import iterators.ForwardIterator;

public class Client {

    // some class using this iterator

    public void search(int searchedId) {
        ConcreteCollectionArray concreteCollectionArray = new ConcreteCollectionArray();

        ForwardIterator forwardIterator = new ForwardIterator(concreteCollectionArray);

        Item item;
        boolean itemFound = false;
        while (forwardIterator.hasMore()) {
            item = forwardIterator.getNext(); // getNext is universal no matter if we go forward or backwards.
            if (item.getId() == searchedId) {
                System.out.println("Item found :-)");
                itemFound = true;
            }
        }

        if (!itemFound) {
            System.out.println("Item not found :-/");
        }
    }
}
