package org.apache.commons.lang3.text.translate;

import java.io.IOException;
import java.io.StringWriter;

/* JADX INFO: loaded from: classes20.dex */
@Deprecated
public class OctalUnescaper extends CharSequenceTranslator {
    @Override // org.apache.commons.lang3.text.translate.CharSequenceTranslator
    public final int translate(CharSequence charSequence, int i2, StringWriter stringWriter) throws IOException {
        int i3;
        char cCharAt;
        char cCharAt2;
        char cCharAt3;
        char cCharAt4;
        int length = (charSequence.length() - i2) - 1;
        StringBuilder sb = new StringBuilder();
        if (charSequence.charAt(i2) != '\\' || length <= 0 || (cCharAt = charSequence.charAt((i3 = i2 + 1))) < '0' || cCharAt > '7') {
            return 0;
        }
        int i4 = i2 + 2;
        int i5 = i2 + 3;
        sb.append(charSequence.charAt(i3));
        if (length > 1 && (cCharAt2 = charSequence.charAt(i4)) >= '0' && cCharAt2 <= '7') {
            sb.append(charSequence.charAt(i4));
            if (length > 2 && (cCharAt3 = charSequence.charAt(i3)) >= '0' && cCharAt3 <= '3' && (cCharAt4 = charSequence.charAt(i5)) >= '0' && cCharAt4 <= '7') {
                sb.append(charSequence.charAt(i5));
            }
        }
        stringWriter.write(Integer.parseInt(sb.toString(), 8));
        return sb.length() + 1;
    }
}
