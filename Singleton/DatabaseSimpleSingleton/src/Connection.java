public class Connection {

    private String connectionName;

    /*
    Connection(String connectionName) {
        this.connectionName = connectionName;
    }
    */
    // NOTICE: This is key for banning the client code from creating the multiple instances of the same thing
    Connection(String connectionName) {
        this.connectionName = connectionName;
    }

    /*
    private Connection(String connectionName) {
        this.connectionName = connectionName;
    }*/

    public void connect() {
        System.out.println("Connecting " + this.connectionName);
    }

    public void disconnect() {
        System.out.println("Disconnecting "  + this.connectionName);
    }

}
