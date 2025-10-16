package bad;

public class Janitor {
    private String firstName;
    private String lastName;

    public Janitor(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public void signContract() {
        System.out.println(firstName + " " + lastName + "signing the contract...");
    }

    public void doJanitorWork() {
        System.out.println(firstName + " " + lastName + " doing the service work of janitors");
    }
}
