// src/main/java/com/example/core/OrderService.java
package com.example.core;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public class OrderService {

    // Duplicado: flujo casi idéntico con tasas/coeficientes distintos
    public BigDecimal priceForRetail(BigDecimal base, BigDecimal discountPct) {
        if (base == null || base.signum() < 0) throw new IllegalArgumentException("base inválida");
        if (discountPct == null || discountPct.signum() < 0) discountPct = BigDecimal.ZERO;

        BigDecimal afterDiscount = base.subtract(base.multiply(discountPct).divide(BigDecimal.valueOf(100), 6, RoundingMode.HALF_UP));
        BigDecimal tax = afterDiscount.multiply(BigDecimal.valueOf(0.12)); // IVA 12%
        BigDecimal shipping = BigDecimal.valueOf(3.99); // fijo retail
        BigDecimal total = afterDiscount.add(tax).add(shipping);
        System.out.println("[retail] base=" + base + " disc=" + discountPct + " total=" + total);
        return total.setScale(2, RoundingMode.HALF_UP);
    }

    public BigDecimal priceForEnterprise(BigDecimal base, BigDecimal discountPct) {
        if (Objects.isNull(base) || base.signum() < 0) throw new IllegalArgumentException("base inválida");
        if (Objects.isNull(discountPct) || discountPct.signum() < 0) discountPct = BigDecimal.ZERO;

        BigDecimal afterDiscount = base.subtract(base.multiply(discountPct).divide(BigDecimal.valueOf(100), 6, RoundingMode.HALF_UP));
        BigDecimal tax = afterDiscount.multiply(BigDecimal.valueOf(0.12)); // mismo IVA
        BigDecimal shipping = BigDecimal.ZERO; // enterprise free shipping
        BigDecimal total = afterDiscount.add(tax).add(shipping);
        System.out.println("[enterprise] base=" + base + " disc=" + discountPct + " total=" + total);
        return total.setScale(2, RoundingMode.HALF_UP);
    }

    public BigDecimal priceForPartner(BigDecimal base, BigDecimal discountPct) {
        if (base == null || base.signum() < 0) throw new IllegalArgumentException("base inválida");
        if (discountPct == null || discountPct.signum() < 0) discountPct = BigDecimal.ZERO;

        BigDecimal afterDiscount = base.subtract(base.multiply(discountPct).divide(BigDecimal.valueOf(100), 6, RoundingMode.HALF_UP));
        BigDecimal tax = afterDiscount.multiply(BigDecimal.valueOf(0.12));
        BigDecimal shipping = BigDecimal.valueOf(1.99); // tarifa partner
        BigDecimal partnerFee = afterDiscount.multiply(BigDecimal.valueOf(0.02));
        BigDecimal total = afterDiscount.add(tax).add(shipping).add(partnerFee);
        System.out.println("[partner] base=" + base + " disc=" + discountPct + " total=" + total);
        return total.setScale(2, RoundingMode.HALF_UP);
    }
}
 
