import model.Apple;
import model.Food;
import model.Meat;
import model.constants.Colour;
import model.service.ShoppingCart;

public class Main {

    public static void main(String[] args) {

        // Инициализация продуктов
        Meat meat = new Meat(5, 100.0);
        Apple redApples = new Apple(10, 50.0, Colour.RED);
        Apple greenApples = new Apple(8, 60.0, Colour.GREEN);

        // Создание массива продуктов
        Food[] cartItems = {meat, redApples, greenApples};

        // Создание корзины
        ShoppingCart cart = new ShoppingCart(cartItems);

        // Расчет и вывод результатов
        double totalPrice = cart.getTotalPrice();
        double totalPriceWithDiscount = cart.getTotalPriceWithDiscount();
        double vegetarianPrice = cart.getVegetarianTotalPrice();

        System.out.println("Общая сумма товаров без скидки: " + totalPrice + " руб.");
        System.out.println("Общая сумма товаров со скидкой: " + totalPriceWithDiscount + " руб.");
        System.out.println("Сумма вегетарианских продуктов без скидки: " + vegetarianPrice + " руб.");

    }

}