package core;

import java.util.ArrayList;
import java.util.List;

public class User {

    private int id;

    private String name;

    private String email;

    private List<Subscription> subscriptions;

    public User(
            int id,
            String name,
            String email
    ) {

        this.id = id;

        this.name = name;

        this.email = email;

        subscriptions = new ArrayList<>();
    }

    public void register() {

        System.out.println(
                name + " has registered."
        );
    }

    public boolean login() {

        return true;
    }

    public void manageSubscription(
            Subscription subscription
    ) {

        subscriptions.add(subscription);
    }

    public List<Subscription> getSubscriptions() {

        return subscriptions;
    }
}