public class Main {
    public static void main(String[] args) throws Exception {

        Burger burgerBuilder = new Burger();

        Burger finishedBurger = burgerBuilder
                .addBun()
                .addSalad()
                .addMeat("beef")
                .addCheese("cheddar");
        System.out.println(finishedBurger);

        ExampleInterface.staticMethod(); // VALID
        // ExampleInterface.defaultMethod(); // ERROR

    }
}