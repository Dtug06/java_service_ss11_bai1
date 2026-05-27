package org.example.bai1;


import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class ShippingFeeCalculatorTest {

    private final ShippingFeeCalculator calculator =
            new ShippingFeeCalculator();

    // 1. <=1kg và <10km
    @Test
    void shouldCalculateBasicFee() {

        double fee = calculator.calculateFee(1, 5);

        assertThat(fee).isEqualTo(50000);
    }

    // 2. >1kg số nguyên và 10-50km
    @Test
    void shouldCalculateFeeForIntegerWeight() {

        double fee = calculator.calculateFee(3, 20);

        // weight:
        // 50k + 2*10k = 70k
        // distance:
        // 20km => 10km tính phí
        // 10 * 5000 = 50k

        assertThat(fee).isEqualTo(120000);
    }

    // 3. số lẻ + >50km
    @Test
    void shouldCalculateFeeForDecimalWeight() {

        double fee = calculator.calculateFee(2.3, 60);

        // weight:
        // ceil(1.3)=2
        // 50k + 20k = 70k
        //
        // distance:
        // 40km * 5000 = 200k
        // 10km * 4000 = 40k
        // total = 240k

        assertThat(fee).isEqualTo(310000);
    }

    // 4. đúng 10km
    @Test
    void shouldCalculateFeeAt10KmBoundary() {

        double fee = calculator.calculateFee(1, 10);

        // 10km bắt đầu tính phí
        // (10 - 10) * 5000 = 0

        assertThat(fee).isEqualTo(50000);
    }

    // 5. đúng 50km
    @Test
    void shouldCalculateFeeAt50KmBoundary() {

        double fee = calculator.calculateFee(1, 50);

        // 40km * 5000 = 200k

        assertThat(fee).isEqualTo(250000);
    }

    // 6. invalid weight
    @Test
    void shouldThrowExceptionWhenWeightInvalid() {

        assertThatThrownBy(() ->
                calculator.calculateFee(0, 10))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Weight and distance must be positive");
    }

    // 7. invalid distance
    @Test
    void shouldThrowExceptionWhenDistanceInvalid() {

        assertThatThrownBy(() ->
                calculator.calculateFee(1, -5))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Weight and distance must be positive");
    }
}
