package net.minidev.json.reader;

import java.io.IOException;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import net.minidev.json.JSONStyle;
import net.minidev.json.JSONValue;

/* JADX INFO: loaded from: classes20.dex */
public class ArrayWriter implements JsonWriterI<Object> {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // net.minidev.json.reader.JsonWriterI
    public final <E> void writeJSONString(E e2, Appendable appendable, JSONStyle jSONStyle) throws IOException {
        jSONStyle.getClass();
        JSONStyle.arrayStart(appendable);
        boolean z2 = false;
        for (Object obj : (Object[]) e2) {
            if (z2) {
                appendable.append(AbstractJsonLexerKt.COMMA);
            } else {
                z2 = true;
            }
            JSONValue.writeJSONString(obj, appendable, jSONStyle);
        }
        appendable.append(AbstractJsonLexerKt.END_LIST);
    }
}
