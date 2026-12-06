package EasyCart.Backend;

import EasyCart.Backend.utils.DeliveryChargeCalculator;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class DeliveryChargeCalculatorTest {
    @Test
    void chargesBelowThresholdAndWaivesChargeAtThreshold() {
        assertEquals(new BigDecimal("40.00"), DeliveryChargeCalculator.calculateDeliveryCharge(new BigDecimal("498.99")));
        assertEquals(new BigDecimal("0.00"), DeliveryChargeCalculator.calculateDeliveryCharge(new BigDecimal("499.00")));
        assertEquals(new BigDecimal("0.00"), DeliveryChargeCalculator.calculateDeliveryCharge(new BigDecimal("499.01")));
        assertEquals(new BigDecimal("40.00"), DeliveryChargeCalculator.calculateDeliveryCharge(BigDecimal.ZERO));
    }

    @Test
    void rejectsNullAndNegativeOrderAmounts() {
        assertThrows(IllegalArgumentException.class, () -> DeliveryChargeCalculator.calculateDeliveryCharge(null));
        assertThrows(IllegalArgumentException.class, () -> DeliveryChargeCalculator.calculateDeliveryCharge(new BigDecimal("-0.01")));
    }
}
