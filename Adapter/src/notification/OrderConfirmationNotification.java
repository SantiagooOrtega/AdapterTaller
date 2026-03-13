package notification;

import sender.NotificationSender;

public class OrderConfirmationNotification extends Notification {
    private final String orderId;
    private final double total;

    public OrderConfirmationNotification(NotificationSender sender, String orderId, double total) {
        super(sender);
        this.orderId = orderId;
        this.total = total;
    }

    @Override
    public void dispatch(String recipient, String orderDetails) {
        String subject = "Order Confirmed – #" + orderId;
        String body = "Thank you for your purchase! Order #" + orderId
                + " totaling " + formatCurrency(total)
                + " is now being processed. Details: " + orderDetails;
        sender.send(recipient, subject, body);
    }
}
