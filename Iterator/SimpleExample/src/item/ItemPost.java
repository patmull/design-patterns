package item;

public class ItemPost implements Item {

    public void doSomething(String content) {
        System.out.println("Loading next post data...");
        System.out.println(content);
    }
}
