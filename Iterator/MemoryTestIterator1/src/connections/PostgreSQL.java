package connections;

import java.util.ArrayList;

public class PostgreSQL implements RelationalDatabaseSystems {
    private static final String DB_NAME_LABEL = "PostgreSQL";

    @Override
    public ArrayList<String> select() {
        System.out.println("Selecting records via " + DB_NAME_LABEL);
        return null;
    }

    @Override
    public void insertOne(String value, String tableName) {
        System.out.println("Inserting record " + value + " to " + tableName + " table via "  + DB_NAME_LABEL);
    }

}
