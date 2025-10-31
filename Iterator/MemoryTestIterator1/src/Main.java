import connections.RelationalDatabaseSystems;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws Exception {
        // Database Database = new Database(); //  we don't want to let just create new instance of this
        // Database db2 = new Database(); // PROBLEM: Creating new and new connection would lead to reaching DB provider connection limits
        RelationalDatabaseSystems rdbs = Database.connect("mysql");
        rdbs.select();
        rdbs.insertOne("Something", "Song");

        rdbs = Database.connect("pgsql");
        rdbs.insertOne("Something", "Song");
        rdbs.select();

        rdbs = Database.connect("pgsql");
        Database.disconnect();
        rdbs = Database.connect("pgsql");
        rdbs.insertOne("Something", "Song");
        rdbs.select();
    }
}