package Lab6;

import java.time.LocalDateTime;

public class News {
    private final String id;
    private final String title;
    private final String content;
    private final String category;
    private final String severity;
    private final LocalDateTime timestamp;
    private final String source;

    public News(String id, String title, String content, String category,
                String severity, LocalDateTime timestamp, String source) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.category = category;
        this.severity = severity;
        this.timestamp = timestamp;
        this.source = source;
    }

    public String getTitle() { return title; }
    public String getCategory() { return category; }
    public String getSeverity() { return severity; }
    public LocalDateTime getTimestamp() { return timestamp; }
}

