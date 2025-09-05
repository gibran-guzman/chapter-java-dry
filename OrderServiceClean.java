import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

/**
 * Servicio de cálculo de precios refactorizado aplicando principios DRY y Clean
 * Code.
 * Mantiene exactamente la misma funcionalidad del código original sin agregar
 * características extras.
 */
public class OrderServiceClean {

    // Constantes para eliminar números mágicos
    private static final BigDecimal TAX_RATE = BigDecimal.valueOf(0.12);
    private static final BigDecimal HUNDRED = BigDecimal.valueOf(100);
    private static final BigDecimal RETAIL_SHIPPING = BigDecimal.valueOf(3.99);
    private static final BigDecimal PARTNER_SHIPPING = BigDecimal.valueOf(1.99);
    private static final BigDecimal PARTNER_FEE_RATE = BigDecimal.valueOf(0.02);
    private static final int DISCOUNT_PRECISION = 6;
    private static final int FINAL_SCALE = 2;

    /**
     * Calcula precio para clientes retail.
     * Incluye envío de $3.99
     */
    public BigDecimal priceForRetail(BigDecimal base, BigDecimal discountPct) {
        return calculatePrice(base, discountPct, RETAIL_SHIPPING, BigDecimal.ZERO, "retail");
    }

    /**
     * Calcula precio para clientes enterprise.
     * Envío gratuito
     */
    public BigDecimal priceForEnterprise(BigDecimal base, BigDecimal discountPct) {
        return calculatePrice(base, discountPct, BigDecimal.ZERO, BigDecimal.ZERO, "enterprise");
    }

    /**
     * Calcula precio para partners.
     * Incluye envío de $1.99 + fee del 2%
     */
    public BigDecimal priceForPartner(BigDecimal base, BigDecimal discountPct) {
        return calculatePrice(base, discountPct, PARTNER_SHIPPING, PARTNER_FEE_RATE, "partner");
    }

    /**
     * Método DRY que encapsula toda la lógica de cálculo duplicada.
     * Elimina la duplicación manteniendo exactamente la misma funcionalidad.
     */
    private BigDecimal calculatePrice(BigDecimal base, BigDecimal discountPct,
            BigDecimal shippingCost, BigDecimal feeRate, String customerType) {

        // Validación unificada (mantiene el comportamiento original)
        validateBase(base);
        discountPct = sanitizeDiscount(discountPct);

        // Cálculo de descuento (lógica idéntica al original)
        BigDecimal discountAmount = base.multiply(discountPct)
                .divide(HUNDRED, DISCOUNT_PRECISION, RoundingMode.HALF_UP);
        BigDecimal afterDiscount = base.subtract(discountAmount);

        // Cálculo de impuestos (12% sobre precio con descuento)
        BigDecimal tax = afterDiscount.multiply(TAX_RATE);

        // Cálculo de fee adicional (solo para partners)
        BigDecimal additionalFee = feeRate.signum() > 0
                ? afterDiscount.multiply(feeRate)
                : BigDecimal.ZERO;

        // Total final
        BigDecimal total = afterDiscount.add(tax).add(shippingCost).add(additionalFee);
        BigDecimal finalTotal = total.setScale(FINAL_SCALE, RoundingMode.HALF_UP);

        // Logging (formato idéntico al original)
        System.out.println("[" + customerType + "] base=" + base + " disc=" + discountPct + " total=" + finalTotal);

        return finalTotal;
    }

    /**
     * Validación unificada del precio base.
     * Combina las validaciones inconsistentes del código original.
     */
    private void validateBase(BigDecimal base) {
        if (Objects.isNull(base) || base.signum() < 0) {
            throw new IllegalArgumentException("base inválida");
        }
    }

    /**
     * Sanitización del descuento.
     * Maneja casos null y negativos como en el código original.
     */
    private BigDecimal sanitizeDiscount(BigDecimal discountPct) {
        if (Objects.isNull(discountPct) || discountPct.signum() < 0) {
            return BigDecimal.ZERO;
        }
        return discountPct;
    }
}