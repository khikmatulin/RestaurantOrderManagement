import java.util.ArrayList;

public class Restaurant {
    private String name;
    private String address;
    private ArrayList<Order> orders;

    public Restaurant(String name, String address) {
        this.name = name;
        this.address = address;
        orders = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public ArrayList<Order> getOrders() {
        return orders;
    }

    public void setOrders(ArrayList<Order> orders) {
        this.orders = orders;
    }

    public void addOrder(Order order) {
        orders.add(order);
    }

    public void printInfo() {
        System.out.println("Restaurant: " + name);
        System.out.println("Address: " + address);
    }

    public void printOrders() {
        for (Order order : orders) {
            order.printInfo();
        }
    }
}
