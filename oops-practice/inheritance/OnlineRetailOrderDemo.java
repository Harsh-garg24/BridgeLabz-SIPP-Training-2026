/** Demonstrates Order -> ShippedOrder -> DeliveredOrder. */
public class OnlineRetailOrderDemo {
    public static void main(String[] args) {
        DeliveredOrder order = new DeliveredOrder("ORD-500", "2026-07-20", "TRACK-999", "2026-07-22");
        System.out.println("Order " + order.orderId + ": " + order.getOrderStatus());
    }

    static class Order {
        protected final String orderId, orderDate;
        Order(String orderId, String orderDate) { this.orderId = orderId; this.orderDate = orderDate; }
        String getOrderStatus() { return "Order placed"; }
    }
    static class ShippedOrder extends Order {
        protected final String trackingNumber;
        ShippedOrder(String orderId, String orderDate, String trackingNumber) {
            super(orderId, orderDate); this.trackingNumber = trackingNumber;
        }
        @Override String getOrderStatus() { return "Shipped (tracking: " + trackingNumber + ")"; }
    }
    static class DeliveredOrder extends ShippedOrder {
        private final String deliveryDate;
        DeliveredOrder(String orderId, String orderDate, String trackingNumber, String deliveryDate) {
            super(orderId, orderDate, trackingNumber); this.deliveryDate = deliveryDate;
        }
        @Override String getOrderStatus() { return "Delivered on " + deliveryDate; }
    }
}
