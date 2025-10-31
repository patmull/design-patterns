package better.factories;

import better.Employee;

import java.util.ArrayList;

public interface CompanyFactory {

    // if we make this abstract class, it would be the Factory Method design pattern

    ArrayList<Employee> createEmployees();
}
