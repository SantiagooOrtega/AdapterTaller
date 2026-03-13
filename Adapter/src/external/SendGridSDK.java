package external;

public class SendGridSDK {
    private final String apiKey;

    public SendGridSDK(String apiKey) {
        this.apiKey = apiKey;
    }

    public void sendEmail(String to, String fromAlias, String htmlSubject, String htmlBody) {
        System.out.printf("[SendGrid API] key=%s | to=%s | from=%s%n", apiKey, to, fromAlias);
        System.out.printf("  Subject : %s%n", htmlSubject);
        System.out.printf("  Body    : %s%n", htmlBody);
    }
}
