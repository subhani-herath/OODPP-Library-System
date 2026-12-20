// SRP: only talks to the database
// still a concrete MySQL class used directly (Subhani's DIP part)
public class Database {
    private String dbUrl = "jdbc:mysql://localhost:3306/library";
    private String dbUser = "root";
    private String dbPassword = "1234";

    public void connect() {
        System.out.println("Connecting to " + dbUrl + " as " + dbUser + " / " + dbPassword);
    }

    public void save(String sql) {
        System.out.println("[MySQL] " + sql);
    }

    public void backup() {
        System.out.println("Backing up " + dbUrl + " ...");
    }
}

