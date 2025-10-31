import connections.MySQL;
import connections.PostgreSQL;
import connections.RelationalDatabaseSystems;

public class Database {

    private static RelationalDatabaseSystems RDBS;
    // NOTICE: WE need static attribute because we need private constructor

    // MOST IMPORTANT! OTHERWISE NOT PREVENTING THE MULTIPLE INSTANTIATION!
    private Database() {

    }

    // NOTICE: WE need static method because we need private constructor
    public static RelationalDatabaseSystems connect(String rdbsType) throws Exception {
        System.out.println("Checking credentials and other routines...");
        RelationalDatabaseSystems rdbsLocalReference = useExistingConnectionOrCreate(rdbsType);
        // NOTICE: I cannot set this to the attribute since it would defy the purpose of this pattern.
        // It must be handled by the singleton method useExistingConnectionOrCreate(String rdbsType)
        System.out.println("Checking database connectivity...");
        boolean connectionOk = true; // NOTE: just mocking the return from some other method
        if(connectionOk) {
            return rdbsLocalReference;
        } else {
            throw new Exception("Could not connect to database.");
        }
    }

    // NOTICE: This should be private, not used from outside
    private static RelationalDatabaseSystems useExistingConnectionOrCreate(String rdbsType) throws Exception {
        if (RDBS == null) { // NOTICE: We cannot use "this" keyword for static variable
            if (rdbsType.equals("mysql")) {
                RDBS = new MySQL();
            } else if (rdbsType.equals("pgsql")) {
                RDBS = new PostgreSQL();
            } else {
                throw new Exception("This database system is not supported.");
            }
        } else {
            System.out.println("Cannot connect to other DBS system, already connected!");
        }

        return RDBS;
    }

    public static void disconnect() {
        RDBS = null;
    }
}
