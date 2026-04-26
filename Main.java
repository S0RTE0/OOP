public class Main {
    public static void main(String[] args) {
        Creator creator1 = new Creator("TechGuru");
        Creator creator2 = new Creator("GamerX");
        Creator creator3 = new Creator("DailyNews");

        User user1 = new User("Alice");
        User user2 = new User("Bob");
        User user3 = new User("Charlie");
        User user4 = new User("Diana");
        User user5 = new User("Eve");
        User user6 = new User("Frank");
        User user7 = new User("Grace");

        creator1.add(user1);
        creator1.add(user2);
        creator1.add(user3);

        creator2.add(user3);
        creator2.add(user4);
        creator2.add(user5);

        creator3.add(user1);
        creator3.add(user6);
        creator3.add(user7);
        creator3.add(user5);

        System.out.println("--- First wave of posts ---");
        creator1.publishPost("New Java 21 features explained!");
        creator2.publishPost("Top 10 upcoming games of the year.");

        System.out.println("\n--- Second wave of posts ---");
        creator3.publishPost("Breaking: Market hits all-time high.");
        creator1.publishPost("Why SOLID principles matter.");
    }
}