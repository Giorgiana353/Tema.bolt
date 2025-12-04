public interface ChatMediator {
    void registerUser(ChatUser user);
    void sendMessage(String fromUserId, String toUserId, String message);
    void userOnline(String userId);
    void userOffline(String userId);
}