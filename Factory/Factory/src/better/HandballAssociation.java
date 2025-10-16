package better;

public class HandballAssociation extends MinistryOfSport {

    @Override
    public Employee createEmployee(String firstName, String lastName, String position) throws Exception {

        // or switch...
        if (position.equals("coach")) {
            return new CoachEmployee(firstName, lastName);
        } else if (position.equals("indoor_facility_manager")) {
            return new IndoorFacilityManager(firstName, lastName);
        } else {
            throw new Exception("Option not supported");
        }
    }

    @Override
    public String getAssociationName() {
        return "ČHF";
    }
}
