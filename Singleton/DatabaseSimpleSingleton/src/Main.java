//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // PROBLEM: Too much of connections for nothing...
        /*
        Connection connection = new Connection("MySQL1"); // WE DON'T WANT TO ALLOW THIS!!!
        connection.connect();
        connection.disconnect();
        Connection connection2 = new Connection("MySQL2"); // WE DON'T WANT TO ALLOW THIS!!!
        connection2.connect();
        connection2.disconnect();
        Connection connection3 = new Connection("MySQL3"); // WE DON'T WANT TO ALLOW THIS!!!
        connection3.connect();
        connection3.disconnect();
         */

        // BETTER:
        Database database = new Database();
        Connection connection1 = database.getConnection("MySQL");
        connection1.connect();
        connection1.disconnect();
        // basically no way tp create multiple connections of same DB now...

    }
}