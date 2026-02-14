package domain;

import java.time.LocalDateTime;

public class Comment {
    private int id;
    private String text;
    private User author;
    private LocalDateTime createdAt;

    public Comment(int id, String text, User author) {
        this.id = id;
        this.text = text;
        this.author = author;
        this.createdAt = LocalDateTime.now();
    }

    public int getId() { return id; }
    public String getText() { return text; }
    public User getAuthor() { return author; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    public void setText(String text) { this.text = text; }

    @Override
    public String toString() {
        return "Comment{author=" + author.getName() + ", text='" + text + "'}";
    }
}
