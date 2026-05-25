package core;

import java.util.ArrayList;
import java.util.List;

import notification.*;

public class MonitorSystem {

    private int id;

    private List<User> users;

    private UpdateChecker checker;

    public MonitorSystem() {

        users = new ArrayList<>();

        checker = new UpdateChecker(60);
    }

    public void createAccount(User user) {

        users.add(user);

        user.register();
    }

    public void registerSubscription(
            User user,
            Subscription subscription
    ) {

        user.manageSubscription(subscription);
    }

    public void runChecks() {

        for (User user : users) {

            for (
                    Subscription subscription
                    : user.getSubscriptions()
            ) {

                boolean updated =
                        checker.checkUpdate(
                                subscription.getWebsite()
                        );

                if (updated) {

                    Notification notification =
                            new Notification(
                                    "Website "
                                            + subscription
                                            .getWebsite()
                                            .getURL()
                                            + " has been updated."
                            );

                    CommunicationChannel channel =
                            new Mail(
                                    "Sara@test.com"
                            );

                    notification.generate();

                    notification.deliver(channel);
                }
            }
        }
    }
}