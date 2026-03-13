package external;

public class FirebaseSDK {
    private final String projectId;

    public FirebaseSDK(String projectId) {
        this.projectId = projectId;
    }

    public void pushNotification(String deviceToken, String title, String payload) {
        System.out.printf("[Firebase API] project=%s | device=%s%n", projectId, deviceToken);
        System.out.printf("  Title   : %s%n", title);
        System.out.printf("  Payload : %s%n", payload);
    }
}
