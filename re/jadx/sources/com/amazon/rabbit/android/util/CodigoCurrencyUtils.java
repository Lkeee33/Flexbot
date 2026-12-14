package com.amazon.rabbit.android.util;

import com.amazon.Codigo.currency;
import java.util.StringTokenizer;

/* JADX INFO: loaded from: classes12.dex */
public final class CodigoCurrencyUtils {
    private CodigoCurrencyUtils() {
    }

    public static currency getCodigoCurrencyFromString(String str) {
        currency currencyVar = new currency();
        StringTokenizer stringTokenizer = new StringTokenizer(str, " ");
        if (stringTokenizer.countTokens() == 2) {
            currencyVar.setValue(Double.valueOf(stringTokenizer.nextToken()).doubleValue());
            currencyVar.setUnit(stringTokenizer.nextToken());
        }
        return currencyVar;
    }

    public static String getStringFromCodigoCurrency(currency currencyVar) {
        return currencyVar.getValue() + " " + currencyVar.getUnit();
    }
}
