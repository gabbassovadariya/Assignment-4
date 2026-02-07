package model;

public class Jacket extends ClothingItem {
    private boolean isWinter;

    public Jacket(int id, String brand, String color, double price, int stock, boolean isWinter) {
        super(id, brand, color, price, stock);
        this.isWinter = isWinter;
    }

    public Jacket(String brand, String color, double price, int stock, boolean isWinter) {
        super(0, brand, color, price, stock);
        this.isWinter = isWinter;
    }


    public boolean isWinter() {
        return isWinter;
    }

    public void setWinter(boolean winter) {
        isWinter = winter;
    }

    @Override
    public void clean() {
        System.out.println("Куртка " + brand + " отправлена в химчистку. Использование воды запрещено!");
    }

    @Override
    public String getCareInstructions() {
        return isWinter ? "Хранить в чехле, беречь от моли." : "Легкая чистка влажной губкой.";
    }

    @Override
    public void repair() {
        this.condition = 100;
        System.out.println("Замок и пуговицы на куртке " + brand + " проверены и починены.");
    }

    @Override
    public boolean needsReplacement() {
        return this.condition < 20;
    }

    @Override
    public String toString() {
        String season = isWinter ? "Зимняя" : "Демисезонная";
        return String.format("ID: %d | [Куртка: %s] Бренд: %-10s | Цвет: %-8s | Цена: %8.2f | Склад: %d | Сост: %d%%",
                id, season, brand, color, price, stock, condition);
    }
}