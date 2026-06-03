package core;

public class UpdateChecker {

    private int interval;

    public UpdateChecker(int interval) {

        this.interval = interval;
    }

    public void monitor() {

        System.out.println(
                "Monitoring websites..."
        );
    }

    public boolean checkUpdate(
            Website website
    ) {

        return website.detectUpdate();
    }

    public void handleUpdate() {

        System.out.println(
                "Update detected."
        );
    }
}