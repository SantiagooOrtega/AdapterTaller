package notification;

import sender.NotificationSender;

public abstract class Notification {
    protected final NotificationSender sender;

    protected Notification(NotificationSender sender) {
        this.sender = sender;
    }

    public abstract void dispatch(String recipient, String orderDetails);

    protected String formatCurrency(double amount) {
        return String.format("$%.2f", amount);
    }
}
