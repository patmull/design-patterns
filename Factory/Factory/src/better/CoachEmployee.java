package better;

public class CoachEmployee extends Employee {
    public CoachEmployee(String firstName, String lastName) {
        super(firstName, lastName);
    }

    @Override
    public void doWork() {
        System.out.println("Coaching...");
    }
}
