package org.json;

import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import com.amplifyframework.core.model.ModelIdentifier;
import io.ktor.util.date.GMTDateParser;
import java.io.IOException;
import java.util.Collection;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes21.dex */
public class JSONWriter {
    private static final int maxdepth = 200;
    private boolean comma = false;
    protected char mode = 'i';
    private final JSONObject[] stack = new JSONObject[200];
    private int top = 0;
    protected Appendable writer;

    public JSONWriter(Appendable appendable) {
        this.writer = appendable;
    }

    private JSONWriter append(String str) throws JSONException {
        if (str == null) {
            throw new JSONException("Null pointer");
        }
        char c2 = this.mode;
        if (c2 != 'o' && c2 != 'a') {
            throw new JSONException("Value out of sequence.");
        }
        try {
            if (this.comma && c2 == 'a') {
                this.writer.append(AbstractJsonLexerKt.COMMA);
            }
            this.writer.append(str);
            if (this.mode == 'o') {
                this.mode = 'k';
            }
            this.comma = true;
            return this;
        } catch (IOException e2) {
            throw new JSONException(e2);
        }
    }

    private JSONWriter end(char c2, char c3) throws JSONException {
        if (this.mode != c2) {
            throw new JSONException(c2 == 'a' ? "Misplaced endArray." : "Misplaced endObject.");
        }
        pop(c2);
        try {
            this.writer.append(c3);
            this.comma = true;
            return this;
        } catch (IOException e2) {
            throw new JSONException(e2);
        }
    }

    private void pop(char c2) throws JSONException {
        int i2 = this.top;
        if (i2 <= 0) {
            throw new JSONException("Nesting error.");
        }
        JSONObject[] jSONObjectArr = this.stack;
        char c3 = 'k';
        if ((jSONObjectArr[i2 + (-1)] == null ? 'a' : 'k') != c2) {
            throw new JSONException("Nesting error.");
        }
        int i3 = i2 - 1;
        this.top = i3;
        if (i3 == 0) {
            c3 = GMTDateParser.DAY_OF_MONTH;
        } else if (jSONObjectArr[i2 - 2] == null) {
            c3 = 'a';
        }
        this.mode = c3;
    }

    private void push(JSONObject jSONObject) throws JSONException {
        int i2 = this.top;
        if (i2 >= 200) {
            throw new JSONException("Nesting too deep.");
        }
        this.stack[i2] = jSONObject;
        this.mode = jSONObject == null ? 'a' : 'k';
        this.top = i2 + 1;
    }

    public static String valueToString(Object obj) throws JSONException {
        if (obj == null || obj.equals(null)) {
            return "null";
        }
        if (obj instanceof JSONString) {
            try {
                String jSONString = ((JSONString) obj).toJSONString();
                if (jSONString != null) {
                    return jSONString;
                }
                throw new JSONException(TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Bad value from toJSONString: ", jSONString));
            } catch (Exception e2) {
                throw new JSONException(e2);
            }
        }
        if (obj instanceof Number) {
            String strNumberToString = JSONObject.numberToString((Number) obj);
            return JSONObject.NUMBER_PATTERN.matcher(strNumberToString).matches() ? strNumberToString : JSONObject.quote(strNumberToString);
        }
        if ((obj instanceof Boolean) || (obj instanceof JSONObject) || (obj instanceof JSONArray)) {
            return obj.toString();
        }
        if (obj instanceof Map) {
            return new JSONObject((Map<?, ?>) obj).toString();
        }
        if (obj instanceof Collection) {
            return new JSONArray((Collection<?>) obj).toString();
        }
        if (obj.getClass().isArray()) {
            return new JSONArray(obj).toString();
        }
        return obj instanceof Enum ? JSONObject.quote(((Enum) obj).name()) : JSONObject.quote(obj.toString());
    }

    public JSONWriter array() throws JSONException {
        char c2 = this.mode;
        if (c2 != 'i' && c2 != 'o' && c2 != 'a') {
            throw new JSONException("Misplaced array.");
        }
        push(null);
        append("[");
        this.comma = false;
        return this;
    }

    public JSONWriter endArray() throws JSONException {
        return end('a', AbstractJsonLexerKt.END_LIST);
    }

    public JSONWriter endObject() throws JSONException {
        return end('k', AbstractJsonLexerKt.END_OBJ);
    }

    public JSONWriter key(String str) throws JSONException {
        if (str == null) {
            throw new JSONException("Null key.");
        }
        if (this.mode != 'k') {
            throw new JSONException("Misplaced key.");
        }
        try {
            JSONObject jSONObject = this.stack[this.top - 1];
            if (jSONObject.has(str)) {
                throw new JSONException("Duplicate key \"" + str + ModelIdentifier.Helper.PRIMARY_KEY_ENCAPSULATE_CHAR);
            }
            jSONObject.put(str, true);
            if (this.comma) {
                this.writer.append(AbstractJsonLexerKt.COMMA);
            }
            this.writer.append(JSONObject.quote(str));
            this.writer.append(AbstractJsonLexerKt.COLON);
            this.comma = false;
            this.mode = 'o';
            return this;
        } catch (IOException e2) {
            throw new JSONException(e2);
        }
    }

    public JSONWriter object() throws JSONException {
        if (this.mode == 'i') {
            this.mode = 'o';
        }
        char c2 = this.mode;
        if (c2 != 'o' && c2 != 'a') {
            throw new JSONException("Misplaced object.");
        }
        append(VectorFormat.DEFAULT_PREFIX);
        push(new JSONObject());
        this.comma = false;
        return this;
    }

    public JSONWriter value(double d2) throws JSONException {
        return value(Double.valueOf(d2));
    }

    public JSONWriter value(long j2) throws JSONException {
        return append(Long.toString(j2));
    }

    public JSONWriter value(Object obj) throws JSONException {
        return append(valueToString(obj));
    }

    public JSONWriter value(boolean z2) throws JSONException {
        return append(z2 ? "true" : "false");
    }
}
