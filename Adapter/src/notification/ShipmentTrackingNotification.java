package notification;

import sender.NotificationSender;

public class ShipmentTrackingNotification extends Notification {
    private final String trackingCode;
    private final String carrier;
    private final String estimatedDelivery;

    public ShipmentTrackingNotification(NotificationSender sender, String trackingCode,
                                         String carrier, String estimatedDelivery) {
        super(sender);
        this.trackingCode = trackingCode;
        this.carrier = carrier;
        this.estimatedDelivery = estimatedDelivery;
    }

    @Override
    public void dispatch(String recipient, String orderDetails) {
        String subject = "Your package is on the way!";
        String body = "Carrier: " + carrier
                + " | Tracking: " + trackingCode
                + " | Estimated delivery: " + estimatedDelivery
                + ". Order: " + orderDetails;
        sender.send(recipient, subject, body);
    }
}
