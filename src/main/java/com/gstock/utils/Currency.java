package com.gstock.utils;

import java.text.NumberFormat;
import java.util.Locale;

public class Currency {
    @SuppressWarnings("deprecation")
    private static final Locale INDONESIA = new Locale("id", "ID");
    private static final NumberFormat IDR_FORMATTER = NumberFormat.getCurrencyInstance(INDONESIA);

    public static String formatRupiah(double value) {
        String formattedString = IDR_FORMATTER.format(value);
        return formattedString.replace("Rp", "Rp ");
    }
}
