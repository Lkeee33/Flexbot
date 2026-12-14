package org.apache.commons.lang3.text.translate;

import java.io.IOException;
import java.io.StringWriter;

/* JADX INFO: loaded from: classes20.dex */
@Deprecated
public class NumericEntityEscaper extends CodePointTranslator {
    public final int above;
    public final int below;
    public final boolean between;

    public NumericEntityEscaper() {
        this(0, Integer.MAX_VALUE, true);
    }

    public NumericEntityEscaper(int i2, int i3, boolean z2) {
        this.below = i2;
        this.above = i3;
        this.between = z2;
    }

    public static NumericEntityEscaper above(int i2) {
        return outsideOf(0, i2);
    }

    public static NumericEntityEscaper below(int i2) {
        return outsideOf(i2, Integer.MAX_VALUE);
    }

    public static NumericEntityEscaper between(int i2, int i3) {
        return new NumericEntityEscaper(i2, i3, true);
    }

    public static NumericEntityEscaper outsideOf(int i2, int i3) {
        return new NumericEntityEscaper(i2, i3, false);
    }

    @Override // org.apache.commons.lang3.text.translate.CodePointTranslator
    public final boolean translate(int i2, StringWriter stringWriter) throws IOException {
        boolean z2 = this.between;
        int i3 = this.above;
        int i4 = this.below;
        if (z2) {
            if (i2 < i4 || i2 > i3) {
                return false;
            }
        } else if (i2 >= i4 && i2 <= i3) {
            return false;
        }
        stringWriter.write("&#");
        stringWriter.write(Integer.toString(i2, 10));
        stringWriter.write(59);
        return true;
    }
}
