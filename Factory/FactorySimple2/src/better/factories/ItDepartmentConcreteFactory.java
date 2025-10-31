package better.factories;
import better.Employee;
import better.employees.it_department.DevOps;
import better.employees.it_department.ItDev;

import java.util.ArrayList;

public class ItDepartmentConcreteFactory implements CompanyFactory {


    @Override
    public ArrayList<Employee> createEmployees() {
        ArrayList<Employee> employees = new ArrayList<>();
        employees.add(new ItDev());
        employees.add(new DevOps());
        return employees;
    }
}
