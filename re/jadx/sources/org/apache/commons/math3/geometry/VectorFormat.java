package org.apache.commons.math3.geometry;

import java.text.FieldPosition;
import java.text.NumberFormat;
import java.util.Locale;
import org.apache.commons.math3.util.CompositeFormat;

/* JADX INFO: loaded from: classes20.dex */
public abstract class VectorFormat<S> {
    public static final String DEFAULT_PREFIX = "{";
    public static final String DEFAULT_SEPARATOR = "; ";
    public static final String DEFAULT_SUFFIX = "}";
    public final NumberFormat format;
    public final String prefix;
    public final String separator;
    public final String suffix;

    public VectorFormat() {
        this(CompositeFormat.getDefaultNumberFormat());
    }

    public VectorFormat(NumberFormat numberFormat) {
        this.prefix = DEFAULT_PREFIX;
        this.suffix = DEFAULT_SUFFIX;
        this.separator = DEFAULT_SEPARATOR;
        this.format = numberFormat;
    }

    public static Locale[] getAvailableLocales() {
        return NumberFormat.getAvailableLocales();
    }

    public final void format(StringBuffer stringBuffer, FieldPosition fieldPosition, double... dArr) {
        fieldPosition.setBeginIndex(0);
        fieldPosition.setEndIndex(0);
        stringBuffer.append(this.prefix);
        for (int i2 = 0; i2 < dArr.length; i2++) {
            if (i2 > 0) {
                stringBuffer.append(this.separator);
            }
            CompositeFormat.formatDouble(dArr[i2], this.format, stringBuffer, fieldPosition);
        }
        stringBuffer.append(this.suffix);
    }
}
