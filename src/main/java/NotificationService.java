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

    // still if/else on member type (Udani's OCP part)
    public void sendOverdueNotice(Member member) {
        if (member.getType().equals("TEACHER")) {
            sendEmail(member.getEmail(), "Dear Sir/Madam, your book is overdue");
        } else if (member.getType().equals("STUDENT")) {
            sendEmail(member.getEmail(), "Your book is overdue! Return it now!");
            sendSMS(member.getPhone(), "Your book is overdue!");
        }
    }
}
