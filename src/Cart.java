import HistoryData.History;
import HistoryData.HistoryManager;

import java.util.HashMap;
import java.util.Map;

public class Cart {
    private Map<Integer, Integer> cartItems = new HashMap<>(); // key is product id and value is the quantity
            private Store store;
            private  HistoryManager history;
            Cart(Store store, HistoryManager history) {
                this.store = store;
                this.history = history;
            }



    // ----------------------------------------------------------------------------------
    void addToCart(int productId, int quantity) {
        if(store.hasProduct(productId) && quantity > 0) {
            if(store.getStock(productId) >= cartItems.getOrDefault(productId,0) + quantity) {
                cartItems.put(productId, cartItems.getOrDefault(productId,0) + quantity);
                //history.addLog("Customer added [ " +quantity+" | "+store.getProductName(productId) +" ] in the cart "); // remove at last
                System.out.println("{ "+quantity+" : "+store.getProductName(productId) + " } has been added to cart.");

            }else {
                System.out.println("We are sorry, This Quantity is not available for this product.  ");
                System.out.println("Available stock-> "+store.getStock(productId));
            }
        }
        else {
            System.out.println("Product id is invalid or Quantity is 0");
        }
    }
    // ----------------------------------------------------------------------------------
    void removeFromCart(int productId) {
        if(cartItems.containsKey(productId)) {
            history.addLog("Customer removed [ "+cartItems.get(productId)+" | "+store.getProductName(productId)+" ] from the cart");
            cartItems.remove(productId);
            System.out.println("Removed from the cart");
        }
        else {
            System.out.println("Product is not in the cart already...");
        }
    }
    // ----------------------------------------------------------------------------------
    void viewCart() {
        if(cartItems.isEmpty()) {
            System.out.println("Cart is empty, add some items...");
            return;
        }
        for(int key : cartItems.keySet()) {
            System.out.println(store.getProductName(key)+" | Quantity: "+cartItems.get(key)+" | Price: "+store.getPrice(key));

        }
        System.out.println("Total bill-> "+getTotalPrice());

    }
    // ----------------------------------------------------------------------------------
    double getTotalPrice(){
        double total = 0;
        for(int key : cartItems.keySet()) {
            total += cartItems.get(key) * store.getPrice(key);
        }
        return total;
    }
    // ----------------------------------------------------------------------------------

    void checkout(){
        if(cartItems.isEmpty()) {
            System.out.println("Cart is empty, add some items first...");
            return;
        }
        for (int key:cartItems.keySet()) {
            if(store.getStock(key) < cartItems.get(key)) {
                System.out.println("Order failed");
                return;
            }
        }
        for(int key : cartItems.keySet()) {
             boolean success= store.reduceStock(key,cartItems.get(key));

             if(!success) {
                 System.out.println("order failed for->  "+store.getProductName(key));
                 return ;
             }
        }
        StringBuilder bought = new StringBuilder();
        for(int key : cartItems.keySet()) {
            int quantity=cartItems.get(key);
            String product=store.getProductName(key);
            bought.append(quantity).append(" x ").append(product).append(" | ");
        }
        double total=getTotalPrice();
        System.out.println("Total bill-> "+total);
        history.addLog("Customer Purchased :"+bought+" For: "+total);
        System.out.println("Order successful, keep visiting :) ");
        cartItems.clear();

    }
    // ----------------------------------HELPER--------------------------------------------


}