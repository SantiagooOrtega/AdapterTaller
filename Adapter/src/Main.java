import external.FirebaseSDK;
import external.SendGridSDK;
import external.TwilioSDK;
import sender.EmailSenderAdapter;
import sender.PushSenderAdapter;
import sender.SmsSenderAdapter;
import service.NotificationService;

public class Main {
    public static void main(String[] args) {
        SendGridSDK sendGrid = new SendGridSDK("SG_API_KEY_DEMO");
        TwilioSDK twilio = new TwilioSDK("AC_SID_DEMO", "AUTH_TOKEN_DEMO");
        FirebaseSDK firebase = new FirebaseSDK("shopwave-prod");

        EmailSenderAdapter emailAdapter = new EmailSenderAdapter(sendGrid);
        SmsSenderAdapter smsAdapter = new SmsSenderAdapter(twilio);
        PushSenderAdapter pushAdapter = new PushSenderAdapter(firebase);

        NotificationService service = new NotificationService();
        service.registerChannel(emailAdapter);
        service.registerChannel(smsAdapter);
        service.registerChannel(pushAdapter);

        service.notifyOrderConfirmed(
                "alice@example.com / +573001234567 / device_token_abc",
                "ORD-20260313-001",
                149.99,
                "2x Wireless Headphones"
        );

        service.notifyShipment(
                "alice@example.com / +573001234567 / device_token_abc",
                "TRK-9987654321",
                "FedEx",
                "March 15, 2026",
                "ORD-20260313-001"
        );

        service.notifyPromotion(
                "alice@example.com / +573001234567 / device_token_abc",
                "SHOPWAVE20",
                20,
                "Valid until March 31, 2026. Minimum purchase $50."
        );
    }
}
