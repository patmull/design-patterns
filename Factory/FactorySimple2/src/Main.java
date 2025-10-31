import better.Employee;
import better.factories.AccountantConcreteFactory;
import better.factories.ItDepartmentConcreteFactory;

import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ItDepartmentConcreteFactory itDepartmentConcreteFactory = new ItDepartmentConcreteFactory();
        AccountantConcreteFactory accountantConcreteFactory = new AccountantConcreteFactory();

        ArrayList<Employee> itEmployees = itDepartmentConcreteFactory.createEmployees();
        ArrayList<Employee> accountantEmployees = accountantConcreteFactory.createEmployees();

        ArrayList<Employee> employees = new ArrayList<>();
        employees.addAll(accountantEmployees);
        employees.addAll(itEmployees);

        for (Employee employee : employees) {
            employee.checkIn();
            employee.doWork();
            employee.checkOut();
        }
    }
}
