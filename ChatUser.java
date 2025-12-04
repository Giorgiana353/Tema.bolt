public abstract class ChatUser {
    private final String id;
    private boolean online;
    protected ChatMediator mediator;

    public ChatUser(String id) {
        this.id = id;
    }

    public String getId() { return id; }
    public boolean isOnline() { return online; }
    public void setOnline(boolean online) { this.online = online; }
    public void setMediator(ChatMediator mediator) { this.mediator = mediator; }

    public void goOnline() { mediator.userOnline(id); }
    public void goOffline() { mediator.userOffline(id); }

    public void send(String toUserId, String text) {
        mediator.sendMessage(id, toUserId, text);
    }

    public abstract void receive(Message message);
}