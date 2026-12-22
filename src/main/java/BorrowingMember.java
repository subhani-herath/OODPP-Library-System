// LSP: only members who can really borrow (Teacher, Student) are BorrowingMember
public class BorrowingMember extends Member {

    public BorrowingMember(String name, MemberPolicy policy, String email, String phone) {
        super(name, policy, email, phone);
    }

    public void borrow(String title) {
        System.out.println(name + " borrowed " + title);
    }
}
