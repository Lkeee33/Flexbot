package org.apache.commons.lang3.text.translate;

import java.io.IOException;
import java.io.StringWriter;

/* JADX INFO: loaded from: classes20.dex */
@Deprecated
public abstract class CodePointTranslator extends CharSequenceTranslator {
    @Override // org.apache.commons.lang3.text.translate.CharSequenceTranslator
    public final int translate(CharSequence charSequence, int i2, StringWriter stringWriter) throws IOException {
        return translate(Character.codePointAt(charSequence, i2), stringWriter) ? 1 : 0;
    }

    public abstract boolean translate(int i2, StringWriter stringWriter) throws IOException;
}
