// SRP: only decides which messages to send
// DIP: the senders are passed in through the constructor
public class NotificationService {
    private MessageSender emailSender;
    private MessageSender smsSender;

    public NotificationService(MessageSender emailSender, MessageSender smsSender) {
        this.emailSender = emailSender;
        this.smsSender = smsSender;
    }

    public void sendEmail(String to, String message) {
        emailSender.send(to, message);
    }

    public void sendSMS(String phone, String message) {
        smsSender.send(phone, message);
    }

    public void sendWelcomeEmail(String to) {
        sendEmail(to, "Welcome to UWU Library!");
    }

    // OCP: no if/else on member type, the policy gives the message
    public void sendOverdueNotice(Member member) {
        MemberPolicy policy = member.getPolicy();
        if (policy.getOverdueMessage() != null) {
            sendEmail(member.getEmail(), policy.getOverdueMessage());
        }
        if (policy.sendsOverdueSms()) {
            sendSMS(member.getPhone(), "Your book is overdue!");
        }
    }
}
