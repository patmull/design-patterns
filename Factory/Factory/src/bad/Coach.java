package bad;

public class Coach {

    private String firstName;
    private String lastName;

    public Coach(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public void signContract() {
        System.out.println(firstName + " " + lastName + " signing the contract...");
    }

    public void doCoaching() {
        System.out.println("Coach " + firstName + " " + lastName +  " is coaching...");
    }
}
