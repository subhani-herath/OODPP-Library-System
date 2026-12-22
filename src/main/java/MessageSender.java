// DIP: NotificationService depends on this abstraction, not on SMTP or an SMS gateway
public interface MessageSender {
    void send(String to, String message);
}
