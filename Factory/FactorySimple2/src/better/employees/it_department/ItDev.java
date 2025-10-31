package better.employees.it_department;

import better.Employee;

public class ItDev implements Employee {
    @Override
    public void doWork() {
        System.out.println("It dev working...");
    }

    @Override
    public void checkIn() {
        System.out.println("It dev checking in...");
    }

    @Override
    public void checkOut() {
        System.out.println("It dev checking out...");
    }
}
