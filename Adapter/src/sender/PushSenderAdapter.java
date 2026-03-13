package sender;

import external.FirebaseSDK;

public class PushSenderAdapter implements NotificationSender {
    private final FirebaseSDK sdk;

    public PushSenderAdapter(FirebaseSDK sdk) {
        this.sdk = sdk;
    }

    @Override
    public void send(String recipient, String subject, String body) {
        sdk.pushNotification(recipient, subject, body);
    }

    @Override
    public String getChannelName() {
        return "Push";
    }
}
