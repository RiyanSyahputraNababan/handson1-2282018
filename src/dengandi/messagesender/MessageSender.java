package dengandi.messagesender;

public class MessageSender {

    private Messenger messenger;

    // Dependency Injection via constructor
    public MessageSender(Messenger messenger) {
        this.messenger = messenger;
    }

    public void sendMessage(String message) {
        messenger.send(message);
    }
}
