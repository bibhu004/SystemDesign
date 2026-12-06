public class MainMethod {

    public static void main(String[] args) {
        Notification notification = new EmailNotification();
        notification = new LoggerDecorator(notification);
        notification = new EncriptionDecorator(notification);
        System.out.println("Begins here");
        notification.send("hi, this is a messages");
    }

}
