import com.computec.computerstore.service.discount.BaseDiscount;
import com.computec.computerstore.service.discount.Discount;
import com.computec.computerstore.service.discount.FlatDiscount;
import com.computec.computerstore.service.discount.PercentageDiscount;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

public class DiscountDecoratorTest {

    @Test
    void testBaseDiscountReturnsSamePrice() {
        Discount base = new BaseDiscount();
        BigDecimal price = BigDecimal.valueOf(100);

        assertEquals(price, base.apply(price));
    }

    @Test
    void testFlatDiscountSubtractsAmount() {
        Discount base = new BaseDiscount();
        Discount flat = new FlatDiscount(base, BigDecimal.valueOf(20));

        BigDecimal price = BigDecimal.valueOf(100);
        BigDecimal expected = BigDecimal.valueOf(80);

        assertEquals(expected, flat.apply(price));
    }

    @Test
    void testFlatDiscountCannotGoBelowZero() {
        Discount base = new BaseDiscount();
        Discount flat = new FlatDiscount(base, BigDecimal.valueOf(150));

        BigDecimal price = BigDecimal.valueOf(100);
        BigDecimal expected = BigDecimal.ZERO;

        assertEquals(expected, flat.apply(price));
    }

    @Test
    void testPercentageDiscountReducesPriceCorrectly() {
        Discount base = new BaseDiscount();
        Discount percent = new PercentageDiscount(base, BigDecimal.valueOf(25));

        BigDecimal price = BigDecimal.valueOf(200);
        BigDecimal expected = BigDecimal.valueOf(150); // 200 - 25%

        assertEquals(expected, percent.apply(price));
    }

    @Test
    void testChainedDiscounts() {
        Discount base = new BaseDiscount();
        Discount percent = new PercentageDiscount(base, BigDecimal.valueOf(10)); // 10%
        Discount flat = new FlatDiscount(percent, BigDecimal.valueOf(15)); // subtract 15

        BigDecimal price = BigDecimal.valueOf(200);
        // Step 1: 10% off → 200 - 20 = 180
        // Step 2: subtract 15 → 180 - 15 = 165
        BigDecimal expected = BigDecimal.valueOf(165);

        assertEquals(expected, flat.apply(price));
    }

    @Test
    void testMultiplePercentageDiscounts() {
        Discount base = new BaseDiscount();
        Discount first = new PercentageDiscount(base, BigDecimal.valueOf(10)); // 10%
        Discount second = new PercentageDiscount(first, BigDecimal.valueOf(20)); // 20% of discounted price

        BigDecimal price = BigDecimal.valueOf(100);
        // Step 1: 100 - 10% = 90
        // Step 2: 90 - 20% = 72
        BigDecimal expected = BigDecimal.valueOf(72);

        assertEquals(expected, second.apply(price));
    }
}