
public class Repository {

    public void save(String data) {
        System.out.println(
            "[DATABASE] Saving: " + data
        );
    }

    public void update(String data) {
        System.out.println(
            "[DATABASE] Updating: " + data
        );
    }

    public void backup() {
        System.out.println(
            "[DATABASE] Backup completed."
        );
    }
}
