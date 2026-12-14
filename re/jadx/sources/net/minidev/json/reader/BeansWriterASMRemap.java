package net.minidev.json.reader;

import java.io.IOException;
import java.util.HashMap;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import net.minidev.asm.Accessor;
import net.minidev.asm.BeansAccess;
import net.minidev.json.JSONObject;
import net.minidev.json.JSONStyle;
import net.minidev.json.JSONUtil;

/* JADX INFO: loaded from: classes20.dex */
public class BeansWriterASMRemap implements JsonWriterI<Object> {
    public final HashMap rename = new HashMap();

    @Override // net.minidev.json.reader.JsonWriterI
    public final <E> void writeJSONString(E e2, Appendable appendable, JSONStyle jSONStyle) throws IOException {
        BeansAccess beansAccess = BeansAccess.get(e2.getClass(), JSONUtil.JSON_SMART_FIELD_FILTER);
        appendable.append(AbstractJsonLexerKt.BEGIN_OBJ);
        boolean z2 = false;
        for (Accessor accessor : beansAccess.accs) {
            int i2 = accessor.index;
            Object obj = beansAccess.get();
            if (obj != null || !jSONStyle._ignore_null) {
                if (z2) {
                    appendable.append(AbstractJsonLexerKt.COMMA);
                } else {
                    z2 = true;
                }
                String str = accessor.fieldName;
                String str2 = (String) this.rename.get(str);
                if (str2 != null) {
                    str = str2;
                }
                JSONObject.writeJSONKV(str, obj, appendable, jSONStyle);
            }
        }
        appendable.append(AbstractJsonLexerKt.END_OBJ);
    }
}
