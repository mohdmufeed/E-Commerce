public class Product {
    private int id;
    private String name;
    private double price;
    private int stock;


    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getStock() {
        return stock;
    }

    public Product(int id, String name, double price, int stock) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    @Override
    public String toString() {
        return "Product {"+
                "id-> "+id+
                " | name-> "+name+
                " | price-> "+price+
                " | stock-> "+stock+
                '}';
    }

    public void increaseStock(int quantity) {
        stock += quantity;
    }
    public boolean reduceStock(int quantity) {
        if (stock >= quantity) {
            stock -= quantity;
            return true;
        } else  {
            return false;
        }
    }
}
