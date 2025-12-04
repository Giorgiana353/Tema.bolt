public class ChatDemo {
    public static void run() {
        ChatMediator mediator = new SimpleChatMediator();

        ChatUser ana = new ConcreteChatUser("Ana");
        ChatUser bob = new ConcreteChatUser("Bob");

        mediator.registerUser(ana);
        mediator.registerUser(bob);

        ana.goOnline();
        ana.send("Bob", "Salut Bob!");
        ana.send("Bob", "Esti offline acum.");

        System.out.println("=== Bob intra online ===");
        bob.goOnline();
        bob.send("Ana", "Salut Ana!");
    }
}