package DIP;

interface Database {
    void connect();
}

class MySQLDatabase implements Database {
    public void connect() {
        System.out.println("MySQL connected");
    }
}

class Application {
    private Database db;

    public Application(Database db) {
        this.db = db;
    }
}
