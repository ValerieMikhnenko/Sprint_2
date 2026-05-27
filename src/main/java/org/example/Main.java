package org.example;

import model.Apple;
import model.Food;
import model.Meat;
import model.constants.Colour;
import model.service.ShoppingCart;

public class Main {
    public static void main(String[] args) {
        Meat meat = new Meat(5, 100);
        Apple redApple = new Apple(10, 50, Colour.RED);
        Apple greenApple = new Apple(8, 60, Colour.GREEN);

        Food[] items = {meat, redApple, greenApple};
        ShoppingCart shoppingCart = new ShoppingCart(items);

        double totalPrice = shoppingCart.getTotalPrice();
        double discountedTotalPrice = shoppingCart.getDiscountedTotalPrice();
        double vegetarianTotalPrice = shoppingCart.getVegetarianTotalPrice();

        System.out.println("Общая сумма товаров без скидки: " + totalPrice);
        System.out.println("Общая сумма товаров со скидкой: " + discountedTotalPrice);
        System.out.println("Сумма всех вегетарианских продуктов без скидки: " + vegetarianTotalPrice);
    }
}
