public class Database {

    private Connection connection = null;

    Database() {

    }

    public Connection getConnection(String type) {
        if (this.connection != null) {
            return this.connection;
        } else {
            this.connection = new Connection(type);
            return this.connection;
        }
    }

}
