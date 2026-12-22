// SRP: only sends messages
public class NotificationService {
    private String smtpServer = "smtp.gmail.com";

    public void sendEmail(String to, String message) {
        System.out.println("Connecting to " + smtpServer + "...");
        System.out.println("EMAIL to " + to + ": " + message);
    }

    public void sendSMS(String phone, String message) {
        System.out.println("Connecting to Dialog SMS Gateway...");
        System.out.println("SMS to " + phone + ": " + message);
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
