import java.util.ArrayList;
import java.util.List;

// SRP: only manages members
public class MemberService {
    private List<Member> members = new ArrayList<>();
    private Database database = new Database();                         // DIP problem kept
    private NotificationService notifier = new NotificationService();  // DIP problem kept

    public void registerMember(Member member) {
        members.add(member);
        System.out.println("Register " + member.getType() + ": " + member.getName());
        database.save("INSERT INTO members (type) VALUES ('" + member.getType() + "')");
        notifier.sendWelcomeEmail(member.getEmail());
    }

    public List<Member> getMembers() {
        System.out.println("Total members: " + members.size());
        return members;
    }
}