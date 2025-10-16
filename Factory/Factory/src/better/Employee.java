package better;

public abstract class Employee {

    private String firstName;
    private String lastName;

    Employee(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String getName() {
        return this.firstName +  " " + this.lastName;
    }

    public abstract void doWork();

    public void signContract() {
        System.out.println(firstName + " " + lastName + " is signing the contract...");
    }
}
