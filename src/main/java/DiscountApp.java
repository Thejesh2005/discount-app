public class DiscountApp {

    // Dynamic discount logic
    public static double calculateDiscount(double price, int userVisits, String season, int stock) {

        double discount = 0;

        // User behavior
        if (userVisits > 10) {
            discount += 10; // loyal user
        }

        // Seasonal discount
        if (season.equalsIgnoreCase("festival")) {
            discount += 20;
        }

        // Inventory-based discount
        if (stock > 100) {
            discount += 15;
        }

        return price - (price * discount / 100);
    }

    public static void main(String[] args) throws Exception {
        System.out.println("Discount Service Running...");

        while (true) {
            double finalPrice = calculateDiscount(1000, 15, "festival", 120);
            System.out.println("Final Price: " + finalPrice);
            Thread.sleep(5000);
        }
    }
}