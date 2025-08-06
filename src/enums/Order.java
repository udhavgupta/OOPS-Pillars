package enums;

public class Order {
    int orderId;
    OrderStatus status;

    public Order(int orderId, OrderStatus status){
        this.orderId=orderId;
        this.status=status;
    }
    public void printStatus(){
        System.out.println("Order ID :"+ orderId+ " is " + status );
    }
}
