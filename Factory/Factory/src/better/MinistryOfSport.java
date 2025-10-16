package better;

import java.util.ArrayList;

public abstract class MinistryOfSport {
    // The (Abstract) Factory
    // NOTICE: Contrary to the name, AbstractFactor does not need to be a class but can be also interface,
    // however in this case, it does not make
    // a sense to implement the printEmployees in the particular factories that would implement this Factory interface

    public abstract Employee createEmployee(String lastName, String position, String firstName) throws Exception;
    public abstract String getAssociationName();

    ArrayList<Employee> employees = new ArrayList<>();

    public void addEmployee(Employee employee) {
        this.employees.add(employee);
    }


    public void printEmployees(MinistryOfSport association) {
        System.out.println("Employees of " + association.getAssociationName() + ":");
        for (Employee employee : employees) {
            System.out.println(employee.getName());
        }
    }
}
