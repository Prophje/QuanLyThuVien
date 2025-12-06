package model;

public class Book {
    private int id;
    private String title;
    private String author;
    private String publisher;
    private int publishYear;
    private Integer categoryId;
    private int quantity;
    private String description;

    public Book() {}

    public Book(int id, String title, String author, String publisher, int publishYear,
                Integer categoryId, int quantity, String description) {
        this.id = id; this.title = title; this.author = author; this.publisher = publisher;
        this.publishYear = publishYear; this.categoryId = categoryId; this.quantity = quantity;
        this.description = description;
    }

    // getters & setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    public String getPublisher() { return publisher; }
    public void setPublisher(String publisher) { this.publisher = publisher; }
    public int getPublishYear() { return publishYear; }
    public void setPublishYear(int publishYear) { this.publishYear = publishYear; }
    public Integer getCategoryId() { return categoryId; }
    public void setCategoryId(Integer categoryId) { this.categoryId = categoryId; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
