public class SmsSender implements MessageSender {

    public void send(String phone, String message) {
        System.out.println("Connecting to Dialog SMS Gateway...");
        System.out.println("SMS to " + phone + ": " + message);
    }
}
