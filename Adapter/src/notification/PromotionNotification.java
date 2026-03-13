package notification;

import sender.NotificationSender;

public class PromotionNotification extends Notification {
    private final String promoCode;
    private final int discountPercent;

    public PromotionNotification(NotificationSender sender, String promoCode, int discountPercent) {
        super(sender);
        this.promoCode = promoCode;
        this.discountPercent = discountPercent;
    }

    @Override
    public void dispatch(String recipient, String orderDetails) {
        String subject = discountPercent + "% OFF just for you!";
        String body = "Use code " + promoCode + " to get " + discountPercent
                + "% off your next order. " + orderDetails;
        sender.send(recipient, subject, body);
    }
}
