import database.ClothingItemDAO;
import model.ClothingItem;
import model.Shirt;
import model.Jacket;

public class TestInsert {
    public static void main(String[] args) {
        ClothingItemDAO dao = new ClothingItemDAO();

        System.out.println("=== Тестирование вставки в базу данных ===");


        ClothingItem myShirt = new Shirt("Nike", "White", 120.0, 15, "M");


        ClothingItem myJacket = new Jacket("Columbia", "Black", 450.0, 5, true);


        System.out.println("Попытка вставить рубашку...");
        dao.insertClothingItem(myShirt);

        System.out.println("Попытка вставить куртку...");
        dao.insertClothingItem(myJacket);

        System.out.println("=== Тест завершен. Проверьте таблицу в pgAdmin! ===");

    }
}