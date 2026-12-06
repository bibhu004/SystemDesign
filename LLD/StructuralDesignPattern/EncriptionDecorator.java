public class EncriptionDecorator extends Decorator {

    public EncriptionDecorator(Notification notification) {
        super(notification);
    }

    @Override
    public void send(String msg) {
        System.out.println("Msg Encripted");
        notification.send(msg);
    }

}
