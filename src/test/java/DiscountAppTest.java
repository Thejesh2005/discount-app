import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class DiscountAppTest {

    @Test
    void testRegularDiscount() {
        double result = DiscountApp.calculateDiscount(1000, 5, "none", 50);
        assertEquals(1000, result); // no discount
    }

    @Test
    void testLoyalUserDiscount() {
        double result = DiscountApp.calculateDiscount(1000, 15, "none", 50);
        assertEquals(900, result);
    }

    @Test
    void testFestivalDiscount() {
        double result = DiscountApp.calculateDiscount(1000, 5, "festival", 50);
        assertEquals(800, result);
    }

    @Test
    void testHighStockDiscount() {
        double result = DiscountApp.calculateDiscount(1000, 5, "none", 150);
        assertEquals(850, result);
    }
}