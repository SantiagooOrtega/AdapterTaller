package service;

import notification.Notification;
import notification.OrderConfirmationNotification;
import notification.PromotionNotification;
import notification.ShipmentTrackingNotification;
import sender.NotificationSender;

import java.util.ArrayList;
import java.util.List;

public class NotificationService {
    private final List<NotificationSender> registeredChannels = new ArrayList<>();

    public void registerChannel(NotificationSender sender) {
        registeredChannels.add(sender);
        System.out.println("[Service] Channel registered: " + sender.getChannelName());
    }

    public void notifyOrderConfirmed(String recipient, String orderId, double total, String details) {
        System.out.println("\n=== ORDER CONFIRMED ===");
        for (NotificationSender channel : registeredChannels) {
            Notification notification = new OrderConfirmationNotification(channel, orderId, total);
            notification.dispatch(recipient, details);
        }
    }

    public void notifyShipment(String recipient, String trackingCode,
                                String carrier, String estimatedDelivery, String details) {
        System.out.println("\n=== SHIPMENT UPDATE ===");
        for (NotificationSender channel : registeredChannels) {
            Notification notification = new ShipmentTrackingNotification(
                    channel, trackingCode, carrier, estimatedDelivery);
            notification.dispatch(recipient, details);
        }
    }

    public void notifyPromotion(String recipient, String promoCode, int discount, String details) {
        System.out.println("\n=== PROMOTION ===");
        for (NotificationSender channel : registeredChannels) {
            Notification notification = new PromotionNotification(channel, promoCode, discount);
            notification.dispatch(recipient, details);
        }
    }
}
