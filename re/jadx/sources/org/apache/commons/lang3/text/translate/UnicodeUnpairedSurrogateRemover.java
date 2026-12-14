package org.apache.commons.lang3.text.translate;

import java.io.IOException;
import java.io.StringWriter;

/* JADX INFO: loaded from: classes20.dex */
@Deprecated
public class UnicodeUnpairedSurrogateRemover extends CodePointTranslator {
    @Override // org.apache.commons.lang3.text.translate.CodePointTranslator
    public final boolean translate(int i2, StringWriter stringWriter) throws IOException {
        return i2 >= 55296 && i2 <= 57343;
    }
}
