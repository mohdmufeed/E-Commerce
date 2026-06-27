import HistoryData.HistoryManager;

import java.util.*;

public class Store {

    private HistoryManager history;
    public Store(HistoryManager history) {
        this.history = history;
    }
    // ----------------------------------------------------------------------------------
     private Map<Integer,Product> products=new  HashMap<>();
        private int nextId=1;

    // ----------------------------------------------------------------------------------
    void addNewProduct(String name, double price, int stock){
        if(price<=0 || stock<=0){
            System.out.println("invalid price or stock... ");
            return;
        }
        for (Product p:products.values()){
            if(p.getName().equalsIgnoreCase(name)){
                System.out.println(p.getName()+" already exists");
                return;
            }
        }
        if(price>0 && stock>0){
            products.put(nextId,new Product(nextId,name,price,stock));
            System.out.println("New product [ "+name+" ] has been added");
            history.addLog("Admin added a new product [ "+name+" | at price: "+ price+" | Stock: "+stock+" ]");
            nextId++;
        }

    }
    // ----------------------------------------------------------------------------------
    void addStock(int id, int stock){
            if(products.containsKey(id) && stock>0){
                products.get(id).increaseStock(stock);
                System.out.println(products.get(id).getName()+" has been added Successfully");
                history.addLog("Admin added [ "+stock+" ] Stock of [ "+products.get(id).getName()+" ]");
            } else {
                System.out.println("Something went wrong, id not exists or stock is 0");
            }
    }
    // ----------------------------------------------------------------------------------
    void removeProduct(int id){
        if(products.containsKey(id)){
            String p=products.get(id).getName();
            products.remove(id);
            history.addLog("Admin removed [ "+products.get(id).getName()+" ]");
            System.out.println("Product "+p+" has been removed");

        }
        else {
            System.out.println("invalid id, product not found ");
        }
    }
    // ----------------------------------------------------------------------------------
    void displayAllProducts(){
        if(products.isEmpty()){
            System.out.println("No products available ");
            return;
        }
        for(Map.Entry<Integer,Product> p:products.entrySet()){
            System.out.println(p.getValue());
        }
    }
    // ----------------------------------------------------------------------------------
    void updateProductPrice(int id,double newPrice){
        if(products.containsKey(id) && newPrice>0){
            products.get(id).setPrice(newPrice);
            System.out.println("Product "+products.get(id).getName()+"'s price has been updated");
            System.out.println("New price-> "+products.get(id).getPrice());
            history.addLog("Admin updated "+products.get(id).getName()+"'s price to [ "+newPrice+" ]");
        } else {
            System.out.println("Something went wrong, id not found. or price is 0");
        }
    }
    // ----------------------------------------------------------------------------------
    void searchProductByName(String name){
        for (int key:products.keySet()){
            if(products.get(key).getName().equalsIgnoreCase(name)){
                System.out.println(products.get(key));
                return;
            }
        }
        System.out.println("Invalid Name, Product not found");
    }
    // ----------------------------------------------------------------------------------
    void searchProductById(int id){
        if(products.containsKey(id)){
            System.out.println(products.get(id));
        } else {
            System.out.println("Invalid id, Product  not found");
        }
    }
    // --------------------------------- HELPERS -----------------------------------------
    boolean hasProduct(int id ){
        if(products.containsKey(id) && products.get(id).getStock()>0){
            return true;
        }
        return false;
    }
    // ----------------------------------------------------------------------------------
    String getProductName(int id){
            return products.get(id).getName();
    }
    // ----------------------------------------------------------------------------------
    int getStock(int id){
        if(products.containsKey(id) && products.get(id).getStock()>0){
            return products.get(id).getStock();
        }
        return 0;
    }
    // ----------------------------------------------------------------------------------
    double getPrice (int id){
        return products.get(id).getPrice();
    }
    // ----------------------------------------------------------------------------------
    boolean reduceStock(int id, int quantity){
        if(products.containsKey(id) && quantity>0){
            return products.get(id).reduceStock(quantity);
        }
        return false;
    }
    // ----------------------------------------------------------------------------------
}
