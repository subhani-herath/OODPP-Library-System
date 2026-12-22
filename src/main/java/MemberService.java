import java.util.ArrayList;
import java.util.List;

// SRP: only manages members
public class MemberService {
    private List<Member> members = new ArrayList<>();
    private Repository database;
    private NotificationService notifier;

    // DIP: dependencies are passed in through the constructor
    public MemberService(Repository database, NotificationService notifier) {
        this.database = database;
        this.notifier = notifier;
    }

    public void registerMember(Member member) {
        members.add(member);
        System.out.println("Register " + member.getPolicy().getTypeName() + ": " + member.getName());
        database.save("INSERT INTO members (type) VALUES ('" + member.getPolicy().getTypeName() + "')");
        notifier.sendWelcomeEmail(member.getEmail());
    }

    public List<Member> getMembers() {
        System.out.println("Total members: " + members.size());
        return members;
    }
}
