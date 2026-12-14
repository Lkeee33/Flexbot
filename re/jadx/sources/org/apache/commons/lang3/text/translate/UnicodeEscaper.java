package org.apache.commons.lang3.text.translate;

import java.io.IOException;
import java.io.StringWriter;

/* JADX INFO: loaded from: classes20.dex */
@Deprecated
public class UnicodeEscaper extends CodePointTranslator {
    public final int above;
    public final int below;
    public final boolean between;

    public UnicodeEscaper() {
        this(0, Integer.MAX_VALUE, true);
    }

    public UnicodeEscaper(int i2, int i3, boolean z2) {
        this.below = i2;
        this.above = i3;
        this.between = z2;
    }

    public static UnicodeEscaper above(int i2) {
        return outsideOf(0, i2);
    }

    public static UnicodeEscaper below(int i2) {
        return outsideOf(i2, Integer.MAX_VALUE);
    }

    public static UnicodeEscaper between(int i2, int i3) {
        return new UnicodeEscaper(i2, i3, true);
    }

    public static UnicodeEscaper outsideOf(int i2, int i3) {
        return new UnicodeEscaper(i2, i3, false);
    }

    public String toUtf16Escape(int i2) {
        return "\\u" + CharSequenceTranslator.hex(i2);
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
        if (i2 > 65535) {
            stringWriter.write(toUtf16Escape(i2));
            return true;
        }
        stringWriter.write("\\u");
        char[] cArr = CharSequenceTranslator.HEX_DIGITS;
        stringWriter.write(cArr[(i2 >> 12) & 15]);
        stringWriter.write(cArr[(i2 >> 8) & 15]);
        stringWriter.write(cArr[(i2 >> 4) & 15]);
        stringWriter.write(cArr[i2 & 15]);
        return true;
    }
}
