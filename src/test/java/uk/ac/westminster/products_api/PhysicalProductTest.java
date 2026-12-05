package uk.ac.westminster.products_api;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PhysicalProductTest {

    @Test
    void shouldApplyMaximumDiscount() {
        PhysicalProduct monitor =
                new PhysicalProduct(1L, "Monitor", 100.0, 5.4, "60x40");

        monitor.applyDiscount(0.20);

        assertEquals(80.0, monitor.getDiscountedPrice(), 0.001);
    }

    @Test
    void shouldRejectDiscountAboveMaximumWithoutChangingPrice() {
        PhysicalProduct monitor =
                new PhysicalProduct(1L, "Monitor", 100.0, 5.4, "60x40");

        assertThrows(IllegalArgumentException.class, () -> monitor.applyDiscount(0.21));

        assertEquals(100.0, monitor.getDiscountedPrice(), 0.001);
    }
}
