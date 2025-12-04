public class ConcreteChatUser extends ChatUser {

    public ConcreteChatUser(String id) {
        super(id);
    }

    @Override
    public void receive(Message message) {
        System.out.println("[CHAT] " + message.getFrom() + " -> " + message.getText());
    }
}