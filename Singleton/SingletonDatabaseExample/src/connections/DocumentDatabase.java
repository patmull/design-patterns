package connections;

import java.util.ArrayList;

public interface DocumentDatabase {

    ArrayList<String> listAll();
    ArrayList<String> getKeys();
}
