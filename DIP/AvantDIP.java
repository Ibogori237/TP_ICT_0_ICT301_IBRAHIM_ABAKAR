package DIP;

class MySQLDatabase {
    public void connect() {
        System.out.println("MySQL connected");
    }
}

class Application {
    private MySQLDatabase db = new MySQLDatabase();
}
