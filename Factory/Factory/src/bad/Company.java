package bad;

public class Company {

    public Coach createCoach(String firstName, String lastName) {
        return new Coach(firstName, lastName);
    }

    public Janitor createJanitor(String firstName, String lastName) {
        return new Janitor(firstName, lastName);
    }

}
