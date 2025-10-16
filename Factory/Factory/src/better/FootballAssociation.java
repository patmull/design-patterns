package better;

public class FootballAssociation extends MinistryOfSport {
    @Override
    public Employee createEmployee(String firstName, String lastName, String position) throws Exception {

        // or switch...
        if (position.equals("coach")) {
            return new CoachEmployee(firstName, lastName);
        } else if (position.equals("janitor")) {
            return new JanitorEmployee(firstName, lastName);
        } else {
            throw new Exception("Option not supported");
        }
    }

    @Override
    public String getAssociationName() {
        return "FAČR";
    }

}
