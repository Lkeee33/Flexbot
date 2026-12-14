package org.apache.commons.lang3.text.translate;

import java.io.IOException;
import java.io.StringWriter;
import org.apache.commons.lang3.ArrayUtils;

/* JADX INFO: loaded from: classes20.dex */
@Deprecated
public final class AggregateTranslator extends CharSequenceTranslator {
    public final CharSequenceTranslator[] translators;

    public AggregateTranslator(CharSequenceTranslator... charSequenceTranslatorArr) {
        this.translators = (CharSequenceTranslator[]) ArrayUtils.clone(charSequenceTranslatorArr);
    }

    @Override // org.apache.commons.lang3.text.translate.CharSequenceTranslator
    public final int translate(CharSequence charSequence, int i2, StringWriter stringWriter) throws IOException {
        for (CharSequenceTranslator charSequenceTranslator : this.translators) {
            int iTranslate = charSequenceTranslator.translate(charSequence, i2, stringWriter);
            if (iTranslate != 0) {
                return iTranslate;
            }
        }
        return 0;
    }
}
