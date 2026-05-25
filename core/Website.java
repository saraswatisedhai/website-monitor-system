package core;

import java.time.LocalDateTime;

public class Website {

    private String url;

    private LocalDateTime lastChecked;

    private String lastContent;

    public Website(String url) {

        this.url = url;

        this.lastContent = "";
    }

    public String fetchContent() {

        return "content-"
                + System.currentTimeMillis();
    }

    public String getURL() {

        return url;
    }

    public boolean detectUpdate() {

        String newContent = fetchContent();

        boolean updated =
                !newContent.equals(lastContent);

        lastContent = newContent;

        lastChecked = LocalDateTime.now();

        return updated;
    }
}