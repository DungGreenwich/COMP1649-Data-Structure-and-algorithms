import java.util.LinkedList;
import java.util.Queue;

public class OrderQueue {
    Queue<Order> orders;

    public OrderQueue() {
        orders = new LinkedList<>();
    }

    public void addOrder(Order order) {
        orders.add(order); // enqueue
    }

    public Order get(int index) {
        return ((LinkedList<Order>) orders).get(index);
    }

    public Order processOrder() {
        return orders.poll(); // dequeue
    }

    public void printOrders() {
        for (Order order : orders) {
            System.out.println(order);
        }
    }

    public Order peek() {
        if (orders.isEmpty()) {
            System.out.println("Order queue is empty!");
            return null;
        }
        return orders.peek(); // Use the peek() method from the LinkedList class
    }

    public void addAllOrders() {
        for (Order order : OrderData.orders) {
            addOrder(order);
        }
    }

    public int[] getOrderIds() {
        int[] orderIds = new int[orders.size()];
        int i = 0;
        for (Order order : orders) {
            orderIds[i] = order.getOrderId();
            i++;
        }
        return orderIds;
    }

    public Queue<Order> getOrders() {
        return orders;
    }
}
