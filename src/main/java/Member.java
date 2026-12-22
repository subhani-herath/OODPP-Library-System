// LSP: base Member only has what EVERY member can do (browse).
// Borrowing is moved to BorrowingMember, so no subclass has to throw an error.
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

    public void browse(String title) {
        System.out.println(name + " is browsing " + title);
    }
}
