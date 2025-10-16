package better;

public class IndoorFacilityManager extends Employee {
    IndoorFacilityManager(String firstName, String lastName) {
        super(firstName, lastName);
    }

    @Override
    public void doWork() {
        System.out.println("Doing work of the indoor facility manager...");
    }
}
