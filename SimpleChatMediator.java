import java.util.*;

public class SimpleChatMediator implements ChatMediator {

    private final Map<String, ChatUser> users = new HashMap<>();
    private final Map<String, List<Message>> offlineMessages = new HashMap<>();

    @Override
    public void registerUser(ChatUser user) {
        users.put(user.getId(), user);
        user.setMediator(this);
    }

    @Override
    public void sendMessage(String fromUserId, String toUserId, String messageText) {
        ChatUser toUser = users.get(toUserId);
        Message message = new Message(fromUserId, toUserId, messageText);

        if (toUser == null || !toUser.isOnline()) {
            offlineMessages.computeIfAbsent(toUserId, k -> new ArrayList<>()).add(message);
            System.out.println("[SERVER] " + toUserId + " este offline, mesaj salvat.");
        } else {
            toUser.receive(message);
        }
    }

    @Override
    public void userOnline(String userId) {
        ChatUser user = users.get(userId);
        if (user == null) return;

        user.setOnline(true);
        System.out.println("[SERVER] " + userId + " este acum online.");

        List<Message> pending = offlineMessages.remove(userId);
        if (pending != null) {
            for (Message m : pending) {
                user.receive(m);
            }
        }
    }

    @Override
    public void userOffline(String userId) {
        ChatUser user = users.get(userId);
        if (user != null) {
            user.setOnline(false);
            System.out.println("[SERVER] " + userId + " a devenit offline.");
        }
    }
}