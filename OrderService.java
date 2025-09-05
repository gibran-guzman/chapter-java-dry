// src/main/java/com/example/core/OrderService.java
package com.example.core;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class OrderService {

    public BigDecimal priceForRetail(BigDecimal base, BigDecimal discountPct) {
        return calculatePrice(base, discountPct, BigDecimal.valueOf(3.99), BigDecimal.ZERO, "retail");
    }

    public BigDecimal priceForEnterprise(BigDecimal base, BigDecimal discountPct) {
        return calculatePrice(base, discountPct, BigDecimal.ZERO, BigDecimal.ZERO, "enterprise");
    }

    public BigDecimal priceForPartner(BigDecimal base, BigDecimal discountPct) {
        return calculatePrice(base, discountPct, BigDecimal.valueOf(1.99), BigDecimal.valueOf(0.02), "partner");
    }

    // Sobrecarga con taxPct por defecto 0.12
    private BigDecimal calculatePrice(BigDecimal base, BigDecimal discountPct, BigDecimal shipping, BigDecimal partnerFeePct, String tipo) {
        return calculatePrice(base, discountPct, shipping, partnerFeePct, BigDecimal.valueOf(0.12), tipo);
    }

    // Método principal con taxPct parametrizable
    private BigDecimal calculatePrice(BigDecimal base, BigDecimal discountPct, BigDecimal shipping, BigDecimal partnerFeePct, BigDecimal taxPct, String tipo) {
        if (base == null || base.signum() < 0) throw new IllegalArgumentException("base inválida");
        if (discountPct == null || discountPct.signum() < 0) discountPct = BigDecimal.ZERO;

        BigDecimal afterDiscount = base.subtract(base.multiply(discountPct).divide(BigDecimal.valueOf(100), 6, RoundingMode.HALF_UP));
        BigDecimal tax = afterDiscount.multiply(taxPct);
        BigDecimal partnerFee = afterDiscount.multiply(partnerFeePct);
        BigDecimal total = afterDiscount.add(tax).add(shipping).add(partnerFee);
        System.out.println("[" + tipo + "] base=" + base + " disc=" + discountPct + " total=" + total);
        return total.setScale(2, RoundingMode.HALF_UP);
    }
}
 
