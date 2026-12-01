package com.yurif.projeto.util;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;

public class Util {
    private static final Locale locale = Locale.of("pt", "BR");
    private static final NumberFormat formatador = NumberFormat.getNumberInstance(locale);
    private static final NumberFormat formatadorMoeda = NumberFormat.getCurrencyInstance(locale);

    static {
        formatador.setMaximumFractionDigits(2);
        formatador.setMinimumFractionDigits(2);
        formatadorMoeda.setMaximumFractionDigits(2);
        formatadorMoeda.setMinimumFractionDigits(2);
    }

    public static String formatarNumero(double valor) {
        return formatador.format(valor);
    }
    public static String formatarMoeda(BigDecimal valor) {
        return formatadorMoeda.format(valor);
    }
}