public class LoggerDecorator extends Decorator {

    public LoggerDecorator(Notification notification) {
        super(notification);
    }

    @Override
    public void send(String msg) {
        System.out.println("Loged - " + msg);
        notification.send(msg);
    }
}
