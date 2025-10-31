//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public interface ExampleInterface {
    default void defaultMethod() {
        System.out.println("Default");
    }

    static void staticMethod() {
        System.out.println("Static");
    }
}
