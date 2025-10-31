package connections;

import java.util.ArrayList;

public interface RelationalDatabaseSystems {

    ArrayList<String> select();
    void insertOne(String value, String tableName);
}
