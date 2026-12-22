// Member keeps its rules in a MemberPolicy object instead of a type string
public class Member {
    protected String name;
    protected MemberPolicy policy;
    protected String email;
    protected String phone;

    public Member(String name, MemberPolicy policy, String email, String phone) {
        this.name = name;
        this.policy = policy;
        this.email = email;
        this.phone = phone;
    }

    public String getName() { return name; }
    public MemberPolicy getPolicy() { return policy; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }

    public void borrow(String title) {
        System.out.println(name + " borrowed " + title);
    }
}
