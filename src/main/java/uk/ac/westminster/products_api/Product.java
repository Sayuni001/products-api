package uk.ac.westminster.products_api;

public  abstract class Product {
    private Long id;
    private String name;
    private double price;

    public Product() {}

    public Product(Long id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {return id; }

    public void setName(String name) {
        this.name = name;
    }

    //get method turned to comment then removed.
    public String getName() {return name; }

    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }
        this.price = price;
    }
    public double getPrice() {
        return price;
    }
    public abstract String getSummary();

}
