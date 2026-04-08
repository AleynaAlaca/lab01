package tr.edu.mu.se3006.presentation;
import tr.edu.mu.se3006.business.OrderService;

public class OrderController {
    // TODO: Def
    private OrderService orderService ;

    public OrderController (OrderService orderService){
        this.orderService = orderService;
    }

    public void handleUserRequest(Long productId, int quantity) {
        System.out.println(">>> New Request: Product ID=" + productId + ", Quantity=" + quantity);
        // TODO: Call placeOrder inside a try-catch block.
           try {
               orderService.placeOrder(productId , quantity);
               System.out.println("order Confirmed");
           }

           catch (Exception e){
               System.out.println("❌ ERROR: [message]");

           }
        // Print "✅ Or{der Confirmed" on success, or "❌ ERROR: [message]" on failure.
    }
}
