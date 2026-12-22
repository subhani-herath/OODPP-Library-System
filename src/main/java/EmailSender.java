public class EmailSender implements MessageSender {
    private String smtpServer = "smtp.gmail.com";

    public void send(String to, String message) {
        System.out.println("Connecting to " + smtpServer + "...");
        System.out.println("EMAIL to " + to + ": " + message);
    }
}
