package net.minidev.json.reader;

import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import net.minidev.json.JSONStyle;
import net.minidev.json.JSONUtil;

/* JADX INFO: loaded from: classes20.dex */
public class BeansWriter implements JsonWriterI<Object> {
    @Override // net.minidev.json.reader.JsonWriterI
    public final <E> void writeJSONString(E e2, Appendable appendable, JSONStyle jSONStyle) throws IOException {
        Method declaredMethod;
        Object objInvoke;
        Class<?> type;
        try {
            jSONStyle.getClass();
            appendable.append(AbstractJsonLexerKt.BEGIN_OBJ);
            boolean z2 = false;
            for (Class<?> superclass = e2.getClass(); superclass != Object.class; superclass = superclass.getSuperclass()) {
                for (Field field : superclass.getDeclaredFields()) {
                    int modifiers = field.getModifiers();
                    if ((modifiers & 152) <= 0) {
                        if ((modifiers & 1) > 0) {
                            objInvoke = field.get(e2);
                        } else {
                            try {
                                declaredMethod = superclass.getDeclaredMethod(JSONUtil.getGetterName(field.getName()), null);
                            } catch (Exception unused) {
                                declaredMethod = null;
                            }
                            if (declaredMethod == null && ((type = field.getType()) == Boolean.TYPE || type == Boolean.class)) {
                                declaredMethod = superclass.getDeclaredMethod(JSONUtil.getIsName(field.getName()), null);
                            }
                            if (declaredMethod != null) {
                                objInvoke = declaredMethod.invoke(e2, null);
                            }
                        }
                        if (objInvoke != null || !jSONStyle._ignore_null) {
                            if (z2) {
                                appendable.append(AbstractJsonLexerKt.COMMA);
                            } else {
                                z2 = true;
                            }
                            JsonWriter.writeJSONKV(field.getName(), objInvoke, appendable, jSONStyle);
                        }
                    }
                }
            }
            appendable.append(AbstractJsonLexerKt.END_OBJ);
        } catch (Exception e3) {
            throw new RuntimeException(e3);
        }
    }
}
