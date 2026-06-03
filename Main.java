import core.*;

public class Main {

    public static void main(String[] args) {

        MonitorSystem system =
                new MonitorSystem();

        User user1 =
                new User(
                        1,
                        "Sara",
                        "Sara@test.com"
                );

        Website website1 =
                new Website(
                        "https://example.com"
                );

        Subscription subscription1 =
                new Subscription(
                        100,
                        website1
                );

        system.createAccount(user1);

        system.registerSubscription(
                user1,
                subscription1
        );

        system.runChecks();
    }
}