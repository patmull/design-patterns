package better.employees.it_department;

import better.Employee;

public class DevOps implements Employee {

    @Override
    public void doWork() {
        System.out.println("Doing the devops work...");
    }

    @Override
    public void checkIn() {
        System.out.println("DevOps checking in...");
    }

    @Override
    public void checkOut() {
        System.out.println("DevOps checking out...");
    }
}
