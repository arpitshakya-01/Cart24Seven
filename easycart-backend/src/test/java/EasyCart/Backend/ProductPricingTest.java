package EasyCart.Backend;

import EasyCart.Backend.entity.Product;
import EasyCart.Backend.utils.ProductPricing;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProductPricingTest {
    @Test
    void usesDefaultPlatformFeeAndMarginWhenUnset() {
        Product product = new Product();
        product.setCostPrice(100.0);
        product.setGstRate(0.0);

        ProductPricing.apply(product);

        assertEquals(8.0, product.getPlatformFeePercent());
        assertEquals(20.0, product.getProfitMarginPercent());
        assertEquals(138.99, product.getBasePrice(), 0.001);
        assertEquals(138.99, product.getPrice(), 0.001);
    }

    @Test
    void respectsCustomFeeMarginAndNullFallbacks() {
        Product custom = new Product();
        custom.setCostPrice(100.0);
        custom.setOperatingCost(10.0);
        custom.setPlatformFeePercent(10.0);
        custom.setProfitMarginPercent(30.0);
        custom.setGstRate(0.0);
        ProductPricing.apply(custom);
        assertEquals(183.99, custom.getBasePrice(), 0.001);

        Product fallback = new Product();
        fallback.setCostPrice(100.0);
        fallback.setPlatformFeePercent(null);
        fallback.setProfitMarginPercent(null);
        fallback.setGstRate(null);
        ProductPricing.apply(fallback);
        assertEquals(8.0, fallback.getPlatformFeePercent());
        assertEquals(20.0, fallback.getProfitMarginPercent());
        assertEquals(18.0, fallback.getGstRate());
    }

    @Test
    void calculatesTaxInclusiveCharmPriceAndDiscountMrp() {
        Product product = new Product();
        product.setCostPrice(100.0);
        product.setOperatingCost(10.0);
        product.setDiscount(10);
        product.setGstRate(18.0);

        ProductPricing.apply(product);

        assertEquals(152.99, product.getBasePrice(), 0.001);
        assertEquals(180.53, product.getPrice(), 0.001);
        assertEquals(200.59, product.getMrp(), 0.001);
    }

    @Test
    void rejectsInvalidCostAndMargins() {
        Product noCost = new Product();
        noCost.setCostPrice(0.0);
        assertThrows(IllegalArgumentException.class, () -> ProductPricing.apply(noCost));

        Product invalidMargin = new Product();
        invalidMargin.setCostPrice(100.0);
        invalidMargin.setPlatformFeePercent(50.0);
        invalidMargin.setProfitMarginPercent(50.0);
        assertThrows(IllegalArgumentException.class, () -> ProductPricing.apply(invalidMargin));
    }
}
