package model.service;
import model.Food;

public class ShoppingCart {
    private Food[] items;

    public ShoppingCart(Food[] items) {
        this.items = items;
    }

    public double getTotalPrice() {
        double result = 0;

        for (Food item : items) {
            double itemPrice = item.getPrice();
            int itemAmount = item.getAmount();

            result = result + itemAmount * itemPrice;
        }

        return result;
    }

    public double getDiscountedTotalPrice() {
        double result = 0;

        for (Food item : items) {
            double itemPrice = item.getPrice();
            int itemAmount = item.getAmount();
            float discountPercent = item.getDiscount();

            double totalPrice = itemAmount * itemPrice;

            result = result + (totalPrice - (totalPrice / 100 * discountPercent));
        }

        return result;
    }

    public double getVegetarianTotalPrice() {
        double result = 0;

        for (Food item : items) {
            if (!item.getIsVegetarian()) continue;

            double itemPrice = item.getPrice();
            int itemAmount = item.getAmount();

            result = result + itemAmount * itemPrice;
        }

        return result;
    }
}
