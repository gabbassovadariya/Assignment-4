package model;

public class Pants extends ClothingItem {
    private int length;


    public Pants(int id, String brand, String color, double price, int stock, int length) {
        super(id, brand, color, price, stock);
        this.length = length;
    }

    public Pants(String brand, String color, double price, int stock, int length) {
        super(0, brand, color, price, stock);
        this.length = length;
    }


    public int getLength() {
        return length;
    }

    public void setLength(int length) {
        this.length = length;
    }


    @Override
    public void clean() {
        System.out.println("Брюки " + brand + " очищены. Рекомендуется сухая чистка для сохранения стрелок.");
    }

    @Override
    public String getCareInstructions() {
        return "Использовать вешалку с зажимами. Гладить через влажную марлю.";
    }

    @Override
    public void repair() {
        this.condition = 100;
        System.out.println("Длина брюк " + brand + " скорректирована, швы укреплены.");
    }

    @Override
    public boolean needsReplacement() {
        return this.condition < 25;
    }

    @Override
    public String toString() {
        return String.format("ID: %d | [Pants] Brand: %-10s | Color: %-8s | Price: %8.2f | Stock: %d | Length: %d | Cond: %d%%",
                id, brand, color, price, stock, length, condition);
    }
}