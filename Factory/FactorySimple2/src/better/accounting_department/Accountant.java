package better.accounting_department;

import better.Employee;

public class Accountant implements Employee {
    @Override
    public void doWork() {
        System.out.println("Accountant doing work...");
    }

    @Override
    public void checkIn() {
        System.out.println("Accountant checking in...");
    }

    @Override
    public void checkOut() {
        System.out.println("Accountant checking out...");
    }
}
