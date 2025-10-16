import bad.Coach;
import bad.Company;
import bad.Janitor;
import better.HandballAssociation;
import better.Employee;
import better.FootballAssociation;
import better.MinistryOfSport;

import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        // most bad
        Coach coach = new Coach("Ivan", "Hašek");
        Janitor janitor = new Janitor("Petr", "Chechelský");

        coach.doCoaching();
        janitor.doJanitorWork();
        // ...
        // also bad:
        Company company = new Company();
        coach = company.createCoach("Ivan", "Hašek");
        janitor = company.createJanitor("Petr", "Chechelský");
        coach.signContract();
        janitor.signContract();
        janitor.doJanitorWork();
        coach.doCoaching();
        // this would be really long...

        HandballAssociation handballAssociation = new HandballAssociation();
        MinistryOfSport footballAssociation = new FootballAssociation();
        // or rather: FootballAssociation footballAssociation = new
        // this is just for the display that we can do this...

        try {
            Employee employee = handballAssociation.createEmployee("Stanislav", "Brůna", "coach");
            handballAssociation.addEmployee(employee);
            employee = handballAssociation.createEmployee("Jan", "Filip", "coach");
            handballAssociation.addEmployee(employee);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        try {
            Employee employee = footballAssociation.createEmployee("Ivan", "Hašek", "coach");
            footballAssociation.addEmployee(employee);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        ArrayList<MinistryOfSport> associations = new ArrayList<>();
        associations.add(handballAssociation);
        associations.add(footballAssociation);

        for (MinistryOfSport association : associations) {
            association.printEmployees(association);
        }

    }
}