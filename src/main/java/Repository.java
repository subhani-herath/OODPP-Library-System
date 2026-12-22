// DIP: services depend on this abstraction, not on MySQL
public interface Repository {
    void connect();
    void save(String sql);
    void backup();
}
