import collection.Collection;
import collection.ConcreteCollectionListOfFriends;
import collection.ConcreteCollectionTimeline;
import item.ItemPost;
import item.ItemProfile;
import iterator.ConcreteIteratorArrayList;
import iterator.ConcreteIteratorLinkedList;

import java.util.ArrayList;
import java.util.LinkedList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        // loading the demo data
        ArrayList<ItemProfile> profiles = new ArrayList<>();
        profiles.add(new ItemProfile("Profile 1"));
        profiles.add(new ItemProfile("Profile 2"));
        profiles.add(new ItemProfile("Profile 3"));
        profiles.add(new ItemProfile("Profile 4"));

        LinkedList<ItemPost> posts = new LinkedList<>();
        posts.add(new ItemPost());
        posts.add(new ItemPost());
        posts.add(new ItemPost());
        posts.add(new ItemPost());
        posts.add(new ItemPost());
        posts.add(new ItemPost());

        ConcreteIteratorArrayList concreteIteratorArrayList = new ConcreteIteratorArrayList(profiles);
        ConcreteIteratorLinkedList concreteIteratorLinkedList = new ConcreteIteratorLinkedList(posts);

        ConcreteCollectionListOfFriends friends = new ConcreteCollectionListOfFriends(concreteIteratorArrayList);
        ConcreteCollectionTimeline timeline = new ConcreteCollectionTimeline(concreteIteratorLinkedList);

        ArrayList<Collection> collections = new ArrayList<>();
        collections.add(friends);
        collections.add(timeline);

        // using the advantage of the collections for doing some bulk actions...
        for(Collection collection : collections) {
            collection.traverseCollectionAndDoSomething();
        }

    }
}