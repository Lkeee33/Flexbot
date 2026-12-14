package org.apache.commons.lang3.text.translate;

/* JADX INFO: loaded from: classes20.dex */
@Deprecated
public final class JavaUnicodeEscaper extends UnicodeEscaper {
    public static JavaUnicodeEscaper above(int i2) {
        return outsideOf(0, i2);
    }

    public static JavaUnicodeEscaper below(int i2) {
        return outsideOf(i2, Integer.MAX_VALUE);
    }

    public static JavaUnicodeEscaper between(int i2, int i3) {
        return new JavaUnicodeEscaper(i2, i3, true);
    }

    public static JavaUnicodeEscaper outsideOf(int i2, int i3) {
        return new JavaUnicodeEscaper(i2, i3, false);
    }

    @Override // org.apache.commons.lang3.text.translate.UnicodeEscaper
    public final String toUtf16Escape(int i2) {
        char[] chars = Character.toChars(i2);
        return "\\u" + CharSequenceTranslator.hex(chars[0]) + "\\u" + CharSequenceTranslator.hex(chars[1]);
    }
}
