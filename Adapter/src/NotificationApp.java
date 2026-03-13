import external.FirebaseSDK;
import external.SendGridSDK;
import external.TwilioSDK;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import notification.OrderConfirmationNotification;
import notification.PromotionNotification;
import notification.ShipmentTrackingNotification;
import sender.EmailSenderAdapter;
import sender.NotificationSender;
import sender.PushSenderAdapter;
import sender.SmsSenderAdapter;
import service.NotificationService;

import java.io.OutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;

public class NotificationApp extends Application {

    private TextArea consoleOutput;
    private CheckBox chkEmail, chkSms, chkPush;
    private NotificationService service;

    @Override
    public void start(Stage stage) {
        stage.setTitle("ShopWave — Notification Engine");
        stage.setMinWidth(860);
        stage.setMinHeight(620);

        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #0f0f1a;");

        root.setTop(buildHeader());
        root.setLeft(buildSidebar());
        root.setCenter(buildConsolePanel());

        Scene scene = new Scene(root, 960, 660);
        stage.setScene(scene);
        stage.show();

        redirectConsole();
        initService();
    }

    private VBox buildHeader() {
        VBox header = new VBox();
        header.setStyle("-fx-background-color: #1a1a2e; -fx-padding: 18 28 14 28;");
        header.setSpacing(4);

        Label badge = new Label("PATRONES DE SOFTWARE");
        badge.setStyle("-fx-background-color: #e94560; -fx-text-fill: white; " +
                "-fx-font-size: 10px; -fx-font-weight: bold; -fx-padding: 3 10; " +
                "-fx-background-radius: 4;");

        Label title = new Label("ShopWave  Notification Engine");
        title.setStyle("-fx-text-fill: white; -fx-font-size: 22px; -fx-font-weight: bold;");

        Label sub = new Label("Adapter + Bridge Pattern  ·  Java 21  ·  POO");
        sub.setStyle("-fx-text-fill: #8892a4; -fx-font-size: 12px;");

        header.getChildren().addAll(badge, title, sub);
        return header;
    }

    private VBox buildSidebar() {
        VBox sidebar = new VBox(14);
        sidebar.setStyle("-fx-background-color: #13132a; -fx-padding: 20 16;");
        sidebar.setPrefWidth(240);

        sidebar.getChildren().add(sectionLabel("CANALES"));

        chkEmail = styledCheckbox("Email  (SendGrid)", "#ff8fa3");
        chkSms   = styledCheckbox("SMS  (Twilio)",     "#7eb8ff");
        chkPush  = styledCheckbox("Push  (Firebase)",  "#6ee7b7");
        chkEmail.setSelected(true);
        chkSms.setSelected(true);
        chkPush.setSelected(true);

        chkEmail.setOnAction(e -> initService());
        chkSms.setOnAction(e -> initService());
        chkPush.setOnAction(e -> initService());

        sidebar.getChildren().addAll(chkEmail, chkSms, chkPush);

        sidebar.getChildren().add(separator());
        sidebar.getChildren().add(sectionLabel("NOTIFICACIONES"));

        sidebar.getChildren().add(actionButton("Order Confirmed",
                "#e94560", "#fff0f3", () -> fireOrderConfirmed()));
        sidebar.getChildren().add(actionButton("Shipment Update",
                "#3b82f6", "#eff6ff", () -> fireShipment()));
        sidebar.getChildren().add(actionButton("Promotion",
                "#8b5cf6", "#f5f3ff", () -> firePromotion()));

        sidebar.getChildren().add(separator());

        Button clearBtn = new Button("Limpiar consola");
        clearBtn.setMaxWidth(Double.MAX_VALUE);
        clearBtn.setStyle("-fx-background-color: transparent; -fx-text-fill: #8892a4; " +
                "-fx-border-color: #2a2a4a; -fx-border-radius: 6; -fx-background-radius: 6; " +
                "-fx-cursor: hand; -fx-font-size: 12px; -fx-padding: 8 0;");
        clearBtn.setOnAction(e -> consoleOutput.clear());

        sidebar.getChildren().add(clearBtn);
        return sidebar;
    }

    private VBox buildConsolePanel() {
        VBox panel = new VBox(10);
        panel.setStyle("-fx-background-color: #0d1117; -fx-padding: 16;");

        Label header = new Label("CONSOLE OUTPUT");
        header.setStyle("-fx-text-fill: #8892a4; -fx-font-size: 10px; " +
                "-fx-font-family: 'Courier New'; -fx-font-weight: bold;");

        consoleOutput = new TextArea();
        consoleOutput.setEditable(false);
        consoleOutput.setStyle(
                "-fx-background-color: #0d1117; -fx-text-fill: #c9d1e3; " +
                "-fx-font-family: 'Courier New'; -fx-font-size: 12.5px; " +
                "-fx-border-color: #21262d; -fx-border-radius: 8; " +
                "-fx-background-radius: 8; -fx-padding: 12;");
        VBox.setVgrow(consoleOutput, Priority.ALWAYS);

        panel.getChildren().addAll(header, consoleOutput);
        return panel;
    }

    private void initService() {
        service = new NotificationService();
        consoleOutput.clear();

        List<NotificationSender> senders = new ArrayList<>();
        if (chkEmail.isSelected()) senders.add(new EmailSenderAdapter(new SendGridSDK("SG_API_KEY_DEMO")));
        if (chkSms.isSelected())   senders.add(new SmsSenderAdapter(new TwilioSDK("AC_SID_DEMO", "AUTH_TOKEN")));
        if (chkPush.isSelected())  senders.add(new PushSenderAdapter(new FirebaseSDK("shopwave-prod")));

        for (NotificationSender s : senders) service.registerChannel(s);
    }

    private void fireOrderConfirmed() {
        service.notifyOrderConfirmed(
                "alice@example.com",
                "ORD-20260313-001",
                149.99,
                "2x Wireless Headphones"
        );
        scrollToBottom();
    }

    private void fireShipment() {
        service.notifyShipment(
                "+573001234567",
                "TRK-9987654321",
                "FedEx",
                "March 15, 2026",
                "ORD-20260313-001"
        );
        scrollToBottom();
    }

    private void firePromotion() {
        service.notifyPromotion(
                "device_token_abc",
                "SHOPWAVE20",
                20,
                "Valid until March 31, 2026. Min. purchase $50."
        );
        scrollToBottom();
    }

    private void redirectConsole() {
        OutputStream out = new OutputStream() {
            private final StringBuilder buffer = new StringBuilder();

            @Override
            public void write(int b) {
                char c = (char) b;
                buffer.append(c);
                if (c == '\n') {
                    String line = buffer.toString();
                    buffer.setLength(0);
                    Platform.runLater(() -> consoleOutput.appendText(line));
                }
            }
        };
        System.setOut(new PrintStream(out, true));
    }

    private void scrollToBottom() {
        Platform.runLater(() -> consoleOutput.setScrollTop(Double.MAX_VALUE));
    }

    private Label sectionLabel(String text) {
        Label lbl = new Label(text);
        lbl.setStyle("-fx-text-fill: #4a5568; -fx-font-size: 10px; -fx-font-weight: bold; " +
                "-fx-font-family: 'Courier New';");
        return lbl;
    }

    private Region separator() {
        Region sep = new Region();
        sep.setPrefHeight(1);
        sep.setStyle("-fx-background-color: #2a2a4a;");
        return sep;
    }

    private CheckBox styledCheckbox(String text, String color) {
        CheckBox cb = new CheckBox(text);
        cb.setStyle("-fx-text-fill: " + color + "; -fx-font-size: 13px;");
        return cb;
    }

    private Button actionButton(String label, String color, String lightBg, Runnable action) {
        Button btn = new Button("▶  " + label);
        btn.setMaxWidth(Double.MAX_VALUE);
        btn.setStyle(
                "-fx-background-color: " + color + "22; " +
                "-fx-text-fill: " + color + "; " +
                "-fx-border-color: " + color + "55; " +
                "-fx-border-radius: 8; -fx-background-radius: 8; " +
                "-fx-cursor: hand; -fx-font-size: 13px; -fx-padding: 9 14; " +
                "-fx-font-weight: bold;");
        btn.setOnAction(e -> action.run());

        btn.setOnMouseEntered(e -> btn.setStyle(
                "-fx-background-color: " + color + "44; " +
                "-fx-text-fill: " + color + "; " +
                "-fx-border-color: " + color + "; " +
                "-fx-border-radius: 8; -fx-background-radius: 8; " +
                "-fx-cursor: hand; -fx-font-size: 13px; -fx-padding: 9 14; " +
                "-fx-font-weight: bold;"));
        btn.setOnMouseExited(e -> btn.setStyle(
                "-fx-background-color: " + color + "22; " +
                "-fx-text-fill: " + color + "; " +
                "-fx-border-color: " + color + "55; " +
                "-fx-border-radius: 8; -fx-background-radius: 8; " +
                "-fx-cursor: hand; -fx-font-size: 13px; -fx-padding: 9 14; " +
                "-fx-font-weight: bold;"));
        return btn;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
