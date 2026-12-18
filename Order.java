public class Order {
    private int number;
    private MenuItem item;
    private int quantity;

    public Order(int number, MenuItem item, int quantity) {
        this.number = number;
        this.item = item;
        this.quantity = quantity;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public MenuItem getItem() {
        return item;
    }

    public void setItem(MenuItem item) {
        this.item = item;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getTotal() {
        return item.getPrice() * quantity;
    }

    public void printInfo() {
        System.out.println("Order #" + number + ": " + item.getName() + " x " + quantity + " = " + getTotal() + " KZT");
    }
}
