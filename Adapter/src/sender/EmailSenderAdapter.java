package sender;

import external.SendGridSDK;

public class EmailSenderAdapter implements NotificationSender {
    private final SendGridSDK sdk;

    public EmailSenderAdapter(SendGridSDK sdk) {
        this.sdk = sdk;
    }

    @Override
    public void send(String recipient, String subject, String body) {
        String htmlBody = "<p>" + body + "</p>";
        sdk.sendEmail(recipient, "noreply@shopwave.com", subject, htmlBody);
    }

    @Override
    public String getChannelName() {
        return "Email";
    }
}
