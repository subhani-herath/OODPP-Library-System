// SRP: Member only holds member data
public class Member {
    protected String name;
    protected String type;   // "TEACHER", "STUDENT", "VISITOR"
    protected String email;
    protected String phone;

    public Member(String name, String type, String email, String phone) {
        this.name = name;
        this.type = type;
        this.email = email;
        this.phone = phone;
    }

    public String getName() { return name; }
    public String getType() { return type; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }

    public void borrow(String title) {
        System.out.println(name + " borrowed " + title);
    }
}
