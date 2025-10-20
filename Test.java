public class Test {
    public static void main(String[] args) {

        Product laptop = new Product("ca230608", "Laptop", 500.0, 10.0);
        Product phone = new Product("ca230607", "Phone", 300.0, 5.0);


        System.out.println("xalinta xisaabta:");


        double laptopDiscounted = laptop.priceAfterDiscount();
        double laptopFinal = laptop.finalPrice();
        System.out.println("Laptop original: " + laptop.getPrice()
                + ", after discount: " + laptopDiscounted
                + ", final with VAT: " + laptopFinal);


        double phoneDiscounted = phone.priceAfterDiscount();
        double phoneFinal = phone.finalPrice();
        System.out.println("Phone original: " + phone.getPrice()
                + ", after discount: " + phoneDiscounted
                + ", final with VAT: " + phoneFinal);
    }
}
