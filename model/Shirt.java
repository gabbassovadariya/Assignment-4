package model;

public class Shirt extends ClothingItem {
    private String size;

    public Shirt(int id, String brand, String color, double price, int stock, String size) {
        super(id, brand, color, price, stock);
        this.size = size;
    }

    public Shirt(String brand, String color, double price, int stock, String size) {
        super(0, brand, color, price, stock);
        this.size = size;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    @Override
    public void clean() {
        System.out.println("Рубашка " + brand + " постирана при 40 градусах. Рекомендуется деликатный отжим.");
    }

    @Override
    public String getCareInstructions() {
        return "Гладить влажной при средней температуре. Не использовать отбеливатель.";
    }

    @Override
    public void repair() {
        this.condition = 100;
        System.out.println("На рубашке " + brand + " заменены пуговицы. Теперь она как новая!");
    }

    @Override
    public boolean needsReplacement() {
        return this.condition < 15;
    }

    @Override
    public String toString() {
        return String.format("ID: %d | [Shirt] Brand: %-10s | Color: %-8s | Price: %8.2f | Stock: %d | Size: %s | Cond: %d%%",
                id, brand, color, price, stock, size, condition);
    }
}