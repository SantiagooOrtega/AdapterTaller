package external;

public class TwilioSDK {
    private final String accountSid;
    private final String authToken;

    public TwilioSDK(String accountSid, String authToken) {
        this.accountSid = accountSid;
        this.authToken = authToken;
    }

    public void dispatchSMS(String phoneNumber, String senderNumber, String message) {
        System.out.printf("[Twilio API] sid=%s | to=%s | from=%s%n", accountSid, phoneNumber, senderNumber);
        System.out.printf("  Message : %s%n", message);
    }
}
