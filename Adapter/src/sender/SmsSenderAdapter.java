package sender;

import external.TwilioSDK;

public class SmsSenderAdapter implements NotificationSender {
    private final TwilioSDK sdk;

    public SmsSenderAdapter(TwilioSDK sdk) {
        this.sdk = sdk;
    }

    @Override
    public void send(String recipient, String subject, String body) {
        String compactMessage = subject + ": " + body;
        if (compactMessage.length() > 160) {
            compactMessage = compactMessage.substring(0, 157) + "...";
        }
        sdk.dispatchSMS(recipient, "+15550001234", compactMessage);
    }

    @Override
    public String getChannelName() {
        return "SMS";
    }
}
