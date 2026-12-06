package EasyCart.Backend.utils;

import java.math.BigDecimal;

/** Calculates the buyer's delivery charge from the complete order value. */
public final class DeliveryChargeCalculator {
    private static final BigDecimal FREE_DELIVERY_THRESHOLD = new BigDecimal("499.00");
    private static final BigDecimal DELIVERY_CHARGE = new BigDecimal("40.00");

    private DeliveryChargeCalculator() {
    }

    public static BigDecimal calculateDeliveryCharge(BigDecimal orderAmount) {
        if (orderAmount == null) {
            throw new IllegalArgumentException("Order amount cannot be null.");
        }
        if (orderAmount.signum() < 0) {
            throw new IllegalArgumentException("Order amount cannot be negative.");
        }
        return orderAmount.compareTo(FREE_DELIVERY_THRESHOLD) < 0
                ? DELIVERY_CHARGE
                : BigDecimal.ZERO.setScale(2);
    }

}
