//модель заказа
public class Order {
    //айдишник
    private final int id;
    //блюдо
    private final String dish;
    //время выполнения в мс
    private final int cookingTimeMs;

    public Order(int id, String dish, int cookingTimeMs) {
        this.id = id;
        this.dish = dish;
        this.cookingTimeMs = cookingTimeMs;
    }

    public int getId() {
        return id;
    }
    public String getDish() {
        return dish;
    }
    public int getCookingTimeMs() {
        return cookingTimeMs;
    }
}
