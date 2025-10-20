public class Product {

    private String id;
    private String name;
    private double price;
    private double discount;


    public Product(String id, String name, double price, double discount) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.discount = discount;
    }


    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public double getDiscount() {
        return discount;
    }


    public double priceAfterDiscount() {
        return price - (price * discount / 100);
    }


    public double finalPrice() {
        double discountedPrice = priceAfterDiscount();
        return discountedPrice + (discountedPrice * 0.05);
    }
}