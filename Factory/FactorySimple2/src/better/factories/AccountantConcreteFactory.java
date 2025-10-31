package better.factories;

import better.Employee;
import better.accounting_department.Accountant;

import java.util.ArrayList;

public class AccountantConcreteFactory implements CompanyFactory {

    @Override
    public ArrayList<Employee> createEmployees() {
        ArrayList<Employee> employees = new ArrayList<>();

        employees.add(new Accountant());
        employees.add(new Accountant());

        return  employees;
    }
}
