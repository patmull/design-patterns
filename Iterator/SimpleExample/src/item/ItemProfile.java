package item;

public class ItemProfile implements Item {

    private String name;

    public ItemProfile(String name) {
        this.name = name;
    }

    public void doSomething(String content) {
        System.out.println(content);
        System.out.println("Sending notification.");
    }

    @Override
    public String toString() {
        return "ItemProfile{" + this.name + "}";
    }
}
