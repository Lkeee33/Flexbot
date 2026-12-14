package org.locationtech.jts.io;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Locale;

/* JADX INFO: loaded from: classes21.dex */
public class OrdinateFormat {
    private static final String DECIMAL_PATTERN = "0";
    public static OrdinateFormat DEFAULT = new OrdinateFormat();
    public static final int MAX_FRACTION_DIGITS = 325;
    public static final String REP_NAN = "NaN";
    public static final String REP_NEG_INF = "-Inf";
    public static final String REP_POS_INF = "Inf";
    public DecimalFormat format = createFormat(MAX_FRACTION_DIGITS);

    public static OrdinateFormat create(int i2) {
        OrdinateFormat ordinateFormat = new OrdinateFormat();
        ordinateFormat.format = createFormat(i2);
        return ordinateFormat;
    }

    private static DecimalFormat createFormat(int i2) {
        try {
            DecimalFormat decimalFormat = (DecimalFormat) NumberFormat.getInstance(Locale.US);
            decimalFormat.applyPattern("0");
            decimalFormat.setMaximumFractionDigits(i2);
            return decimalFormat;
        } catch (ClassCastException unused) {
            throw new RuntimeException("Unable to create DecimalFormat for Locale.US");
        }
    }

    public final synchronized String format(double d2) {
        if (Double.isNaN(d2)) {
            return REP_NAN;
        }
        if (Double.isInfinite(d2)) {
            return d2 > 0.0d ? REP_POS_INF : REP_NEG_INF;
        }
        return this.format.format(d2);
    }
}
