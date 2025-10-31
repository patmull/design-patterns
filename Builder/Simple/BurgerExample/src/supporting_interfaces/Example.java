package supporting_interfaces;

public interface Example {
    default void printInfo() {
        System.out.println("Example");
        // but the only way for this to being useful is to get attributes by using getters
    }
}
