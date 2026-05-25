package core;

public class Subscription {

    private int id;

    private String status;

    private Website website;

    public Subscription(
            int id,
            Website website
    ) {

        this.id = id;

        this.website = website;

        this.status = "active";
    }

    public void modify(
            String newStatus
    ) {

        this.status = newStatus;
    }

    public void cancel() {

        this.status = "cancelled";
    }

    public Website getWebsite() {

        return website;
    }

    public String getStatus() {

        return status;
    }
}