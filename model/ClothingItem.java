package model;

public abstract class ClothingItem implements Maintainable {
    protected int id;
    protected String brand;
    protected String color;
    protected double price;
    protected int stock;
    protected int condition = 100;

    public ClothingItem(int id, String brand, String color, double price, int stock) {
        this.id = id;
        this.brand = brand;
        this.color = color;
        this.price = price;
        this.stock = stock;
    }

    public int getId() { return id; }
    public String getBrand() { return brand; }
    public String getColor() { return color; }
    public double getPrice() { return price; }
    public int getStock() { return stock; }

    public void setStock(int stock) { this.stock = stock; }
    public void setPrice(double price) { this.price = price; }

    @Override
    public int getCondition() {
        return condition;
    }

    @Override
    public void repair() {
        this.condition = 100;
        System.out.println(brand + " был успешно отремонтирован.");
    }

    public abstract void clean();
    public abstract String getCareInstructions();

    @Override
    public String toString() {
        return String.format("ID: %d | Brand: %s | Color: %s | Price: %.2f | Stock: %d",
                id, brand, color, price, stock);
    }
}