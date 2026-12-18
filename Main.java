public class Main {
    public static void main(String[] args) {
        Restaurant restaurant = new Restaurant("Astana Food", "12 Abay Street");
        MenuItem burger = new MenuItem("Burger", 2500);
        MenuItem pizza = new MenuItem("Pizza", 4000);

        Order order1 = new Order(1, burger, 1);
        Order order2 = new Order(2, pizza, 1);
        order1.setQuantity(2);

        restaurant.addOrder(order1);
        restaurant.addOrder(order2);

        restaurant.printInfo();
        System.out.println("Menu:");
        burger.printInfo();
        pizza.printInfo();

        System.out.println("Orders:");
        restaurant.printOrders();

        if (order1.getTotal() > order2.getTotal()) {
            System.out.println("Order #1 is more expensive.");
        } else if (order1.getTotal() < order2.getTotal()) {
            System.out.println("Order #2 is more expensive.");
        } else {
            System.out.println("Both orders cost the same.");
        }
    }
}
