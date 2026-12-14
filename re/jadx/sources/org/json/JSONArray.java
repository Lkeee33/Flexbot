package org.json;

import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import com.facebook.react.ReactNativeHost$$ExternalSyntheticLambda0;
import com.facebook.react.runtime.ReactInstance$$ExternalSyntheticLambda1;
import com.withpersona.sdk2.inquiry.network.dto.InquiryField;
import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Array;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes21.dex */
public class JSONArray implements Iterable<Object> {
    private final ArrayList<Object> myArrayList;

    public JSONArray() {
        this.myArrayList = new ArrayList<>();
    }

    public JSONArray(int i2) throws JSONException {
        if (i2 < 0) {
            throw new JSONException("JSONArray initial capacity cannot be negative.");
        }
        this.myArrayList = new ArrayList<>(i2);
    }

    public JSONArray(Iterable<?> iterable) {
        this();
        if (iterable == null) {
            return;
        }
        addAll(iterable, true);
    }

    public JSONArray(Object obj) throws JSONException {
        this();
        if (!obj.getClass().isArray()) {
            throw new JSONException("JSONArray initial value should be a string or collection or array.");
        }
        addAll(obj, true, 0);
    }

    public JSONArray(String str) throws JSONException {
        this(new JSONTokener(str));
    }

    public JSONArray(Collection<?> collection) {
        this(collection, 0, new JSONParserConfiguration());
    }

    public JSONArray(Collection<?> collection, int i2, JSONParserConfiguration jSONParserConfiguration) {
        if (i2 > jSONParserConfiguration.getMaxNestingDepth()) {
            throw new JSONException("JSONArray has reached recursion depth limit of " + jSONParserConfiguration.getMaxNestingDepth());
        }
        if (collection == null) {
            this.myArrayList = new ArrayList<>();
        } else {
            this.myArrayList = new ArrayList<>(collection.size());
            addAll(collection, true, i2, jSONParserConfiguration);
        }
    }

    public JSONArray(Collection<?> collection, JSONParserConfiguration jSONParserConfiguration) {
        this(collection, 0, jSONParserConfiguration);
    }

    public JSONArray(JSONArray jSONArray) {
        if (jSONArray == null) {
            this.myArrayList = new ArrayList<>();
        } else {
            this.myArrayList = new ArrayList<>(jSONArray.myArrayList);
        }
    }

    public JSONArray(JSONTokener jSONTokener) throws JSONException {
        this();
        if (jSONTokener.nextClean() != '[') {
            throw jSONTokener.syntaxError("A JSONArray text must start with '['");
        }
        char cNextClean = jSONTokener.nextClean();
        if (cNextClean == 0) {
            throw jSONTokener.syntaxError("Expected a ',' or ']'");
        }
        if (cNextClean == ']') {
            return;
        }
        jSONTokener.back();
        while (true) {
            if (jSONTokener.nextClean() == ',') {
                jSONTokener.back();
                this.myArrayList.add(JSONObject.NULL);
            } else {
                jSONTokener.back();
                this.myArrayList.add(jSONTokener.nextValue());
            }
            char cNextClean2 = jSONTokener.nextClean();
            if (cNextClean2 == 0) {
                throw jSONTokener.syntaxError("Expected a ',' or ']'");
            }
            if (cNextClean2 != ',') {
                if (cNextClean2 != ']') {
                    throw jSONTokener.syntaxError("Expected a ',' or ']'");
                }
                return;
            }
            char cNextClean3 = jSONTokener.nextClean();
            if (cNextClean3 == 0) {
                throw jSONTokener.syntaxError("Expected a ',' or ']'");
            }
            if (cNextClean3 == ']') {
                return;
            } else {
                jSONTokener.back();
            }
        }
    }

    private void addAll(Iterable<?> iterable, boolean z2) {
        if (z2) {
            Iterator<?> it = iterable.iterator();
            while (it.hasNext()) {
                put(JSONObject.wrap(it.next()));
            }
        } else {
            Iterator<?> it2 = iterable.iterator();
            while (it2.hasNext()) {
                put(it2.next());
            }
        }
    }

    private void addAll(Object obj, boolean z2) throws JSONException {
        addAll(obj, z2, 0);
    }

    private void addAll(Object obj, boolean z2, int i2) {
        addAll(obj, z2, i2, new JSONParserConfiguration());
    }

    private void addAll(Object obj, boolean z2, int i2, JSONParserConfiguration jSONParserConfiguration) throws JSONException {
        if (!obj.getClass().isArray()) {
            if (obj instanceof JSONArray) {
                this.myArrayList.addAll(((JSONArray) obj).myArrayList);
                return;
            } else if (obj instanceof Collection) {
                addAll((Collection) obj, z2, i2);
                return;
            } else {
                if (!(obj instanceof Iterable)) {
                    throw new JSONException("JSONArray initial value should be a string or collection or array.");
                }
                addAll((Iterable<?>) obj, z2);
                return;
            }
        }
        int length = Array.getLength(obj);
        ArrayList<Object> arrayList = this.myArrayList;
        arrayList.ensureCapacity(arrayList.size() + length);
        int i3 = 0;
        if (z2) {
            while (i3 < length) {
                put(JSONObject.wrap(Array.get(obj, i3), i2 + 1, jSONParserConfiguration));
                i3++;
            }
        } else {
            while (i3 < length) {
                put(Array.get(obj, i3));
                i3++;
            }
        }
    }

    private void addAll(Collection<?> collection, boolean z2, int i2, JSONParserConfiguration jSONParserConfiguration) {
        ArrayList<Object> arrayList = this.myArrayList;
        arrayList.ensureCapacity(collection.size() + arrayList.size());
        if (z2) {
            Iterator<?> it = collection.iterator();
            while (it.hasNext()) {
                put(JSONObject.wrap(it.next(), i2 + 1, jSONParserConfiguration));
            }
        } else {
            Iterator<?> it2 = collection.iterator();
            while (it2.hasNext()) {
                put(it2.next());
            }
        }
    }

    private static JSONException wrongValueFormatException(int i2, String str, Object obj, Throwable th) {
        if (obj == null) {
            return new JSONException(ReactNativeHost$$ExternalSyntheticLambda0.m(i2, "JSONArray[", "] is not a ", str, " (null)."), th);
        }
        if ((obj instanceof Map) || (obj instanceof Iterable) || (obj instanceof JSONObject)) {
            StringBuilder sbM = ReactInstance$$ExternalSyntheticLambda1.m(i2, "JSONArray[", "] is not a ", str, " (");
            sbM.append(obj.getClass());
            sbM.append(").");
            return new JSONException(sbM.toString(), th);
        }
        StringBuilder sbM2 = ReactInstance$$ExternalSyntheticLambda1.m(i2, "JSONArray[", "] is not a ", str, " (");
        sbM2.append(obj.getClass());
        sbM2.append(" : ");
        sbM2.append(obj);
        sbM2.append(").");
        return new JSONException(sbM2.toString(), th);
    }

    public void clear() {
        this.myArrayList.clear();
    }

    public Object get(int i2) throws JSONException {
        Object objOpt = opt(i2);
        if (objOpt != null) {
            return objOpt;
        }
        throw new JSONException(Transition$$ExternalSyntheticLambda2.m(i2, "JSONArray[", "] not found."));
    }

    public BigDecimal getBigDecimal(int i2) throws JSONException {
        Object obj = get(i2);
        BigDecimal bigDecimalObjectToBigDecimal = JSONObject.objectToBigDecimal(obj, null);
        if (bigDecimalObjectToBigDecimal != null) {
            return bigDecimalObjectToBigDecimal;
        }
        throw wrongValueFormatException(i2, "BigDecimal", obj, null);
    }

    public BigInteger getBigInteger(int i2) throws JSONException {
        Object obj = get(i2);
        BigInteger bigIntegerObjectToBigInteger = JSONObject.objectToBigInteger(obj, null);
        if (bigIntegerObjectToBigInteger != null) {
            return bigIntegerObjectToBigInteger;
        }
        throw wrongValueFormatException(i2, "BigInteger", obj, null);
    }

    public boolean getBoolean(int i2) throws JSONException {
        Object obj = get(i2);
        if (obj.equals(Boolean.FALSE)) {
            return false;
        }
        boolean z2 = obj instanceof String;
        if (z2 && ((String) obj).equalsIgnoreCase("false")) {
            return false;
        }
        if (obj.equals(Boolean.TRUE)) {
            return true;
        }
        if (z2 && ((String) obj).equalsIgnoreCase("true")) {
            return true;
        }
        throw wrongValueFormatException(i2, "boolean", obj, null);
    }

    public double getDouble(int i2) throws JSONException {
        Object obj = get(i2);
        if (obj instanceof Number) {
            return ((Number) obj).doubleValue();
        }
        try {
            return Double.parseDouble(obj.toString());
        } catch (Exception e2) {
            throw wrongValueFormatException(i2, "double", obj, e2);
        }
    }

    public <E extends Enum<E>> E getEnum(Class<E> cls, int i2) throws JSONException {
        E e2 = (E) optEnum(cls, i2);
        if (e2 != null) {
            return e2;
        }
        throw wrongValueFormatException(i2, "enum of type " + JSONObject.quote(cls.getSimpleName()), opt(i2), null);
    }

    public float getFloat(int i2) throws JSONException {
        Object obj = get(i2);
        if (obj instanceof Number) {
            return ((Number) obj).floatValue();
        }
        try {
            return Float.parseFloat(obj.toString());
        } catch (Exception e2) {
            throw wrongValueFormatException(i2, "float", obj, e2);
        }
    }

    public int getInt(int i2) throws JSONException {
        Object obj = get(i2);
        if (obj instanceof Number) {
            return ((Number) obj).intValue();
        }
        try {
            return Integer.parseInt(obj.toString());
        } catch (Exception e2) {
            throw wrongValueFormatException(i2, "int", obj, e2);
        }
    }

    public JSONArray getJSONArray(int i2) throws JSONException {
        Object obj = get(i2);
        if (obj instanceof JSONArray) {
            return (JSONArray) obj;
        }
        throw wrongValueFormatException(i2, "JSONArray", obj, null);
    }

    public JSONObject getJSONObject(int i2) throws JSONException {
        Object obj = get(i2);
        if (obj instanceof JSONObject) {
            return (JSONObject) obj;
        }
        throw wrongValueFormatException(i2, "JSONObject", obj, null);
    }

    public long getLong(int i2) throws JSONException {
        Object obj = get(i2);
        if (obj instanceof Number) {
            return ((Number) obj).longValue();
        }
        try {
            return Long.parseLong(obj.toString());
        } catch (Exception e2) {
            throw wrongValueFormatException(i2, "long", obj, e2);
        }
    }

    public Number getNumber(int i2) throws JSONException {
        Object obj = get(i2);
        try {
            return obj instanceof Number ? (Number) obj : JSONObject.stringToNumber(obj.toString());
        } catch (Exception e2) {
            throw wrongValueFormatException(i2, InquiryField.FloatField.TYPE2, obj, e2);
        }
    }

    public String getString(int i2) throws JSONException {
        Object obj = get(i2);
        if (obj instanceof String) {
            return (String) obj;
        }
        throw wrongValueFormatException(i2, "String", obj, null);
    }

    public boolean isEmpty() {
        return this.myArrayList.isEmpty();
    }

    public boolean isNull(int i2) {
        return JSONObject.NULL.equals(opt(i2));
    }

    @Override // java.lang.Iterable
    public Iterator<Object> iterator() {
        return this.myArrayList.iterator();
    }

    public String join(String str) throws JSONException {
        int length = length();
        if (length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder(JSONObject.valueToString(this.myArrayList.get(0)));
        for (int i2 = 1; i2 < length; i2++) {
            sb.append(str);
            sb.append(JSONObject.valueToString(this.myArrayList.get(i2)));
        }
        return sb.toString();
    }

    public int length() {
        return this.myArrayList.size();
    }

    public Object opt(int i2) {
        if (i2 < 0 || i2 >= length()) {
            return null;
        }
        return this.myArrayList.get(i2);
    }

    public BigDecimal optBigDecimal(int i2, BigDecimal bigDecimal) {
        return JSONObject.objectToBigDecimal(opt(i2), bigDecimal);
    }

    public BigInteger optBigInteger(int i2, BigInteger bigInteger) {
        return JSONObject.objectToBigInteger(opt(i2), bigInteger);
    }

    public boolean optBoolean(int i2) {
        return optBoolean(i2, false);
    }

    public boolean optBoolean(int i2, boolean z2) {
        try {
            return getBoolean(i2);
        } catch (Exception unused) {
            return z2;
        }
    }

    public Boolean optBooleanObject(int i2) {
        return optBooleanObject(i2, Boolean.FALSE);
    }

    public Boolean optBooleanObject(int i2, Boolean bool) {
        try {
            return Boolean.valueOf(getBoolean(i2));
        } catch (Exception unused) {
            return bool;
        }
    }

    public double optDouble(int i2) {
        return optDouble(i2, Double.NaN);
    }

    public double optDouble(int i2, double d2) {
        Number numberOptNumber = optNumber(i2, null);
        return numberOptNumber == null ? d2 : numberOptNumber.doubleValue();
    }

    public Double optDoubleObject(int i2) {
        return optDoubleObject(i2, Double.valueOf(Double.NaN));
    }

    public Double optDoubleObject(int i2, Double d2) {
        Number numberOptNumber = optNumber(i2, null);
        return numberOptNumber == null ? d2 : Double.valueOf(numberOptNumber.doubleValue());
    }

    public <E extends Enum<E>> E optEnum(Class<E> cls, int i2) {
        return (E) optEnum(cls, i2, null);
    }

    public <E extends Enum<E>> E optEnum(Class<E> cls, int i2, E e2) {
        try {
            Object objOpt = opt(i2);
            if (JSONObject.NULL.equals(objOpt)) {
                return e2;
            }
            return cls.isAssignableFrom(objOpt.getClass()) ? (E) objOpt : (E) Enum.valueOf(cls, objOpt.toString());
        } catch (IllegalArgumentException | NullPointerException unused) {
        }
    }

    public float optFloat(int i2) {
        return optFloat(i2, Float.NaN);
    }

    public float optFloat(int i2, float f2) {
        Number numberOptNumber = optNumber(i2, null);
        return numberOptNumber == null ? f2 : numberOptNumber.floatValue();
    }

    public Float optFloatObject(int i2) {
        return optFloatObject(i2, Float.valueOf(Float.NaN));
    }

    public Float optFloatObject(int i2, Float f2) {
        Number numberOptNumber = optNumber(i2, null);
        return numberOptNumber == null ? f2 : Float.valueOf(numberOptNumber.floatValue());
    }

    public int optInt(int i2) {
        return optInt(i2, 0);
    }

    public int optInt(int i2, int i3) {
        Number numberOptNumber = optNumber(i2, null);
        return numberOptNumber == null ? i3 : numberOptNumber.intValue();
    }

    public Integer optIntegerObject(int i2) {
        return optIntegerObject(i2, 0);
    }

    public Integer optIntegerObject(int i2, Integer num) {
        Number numberOptNumber = optNumber(i2, null);
        return numberOptNumber == null ? num : Integer.valueOf(numberOptNumber.intValue());
    }

    public JSONArray optJSONArray(int i2) {
        return optJSONArray(i2, null);
    }

    public JSONArray optJSONArray(int i2, JSONArray jSONArray) {
        Object objOpt = opt(i2);
        return objOpt instanceof JSONArray ? (JSONArray) objOpt : jSONArray;
    }

    public JSONObject optJSONObject(int i2) {
        return optJSONObject(i2, null);
    }

    public JSONObject optJSONObject(int i2, JSONObject jSONObject) {
        Object objOpt = opt(i2);
        return objOpt instanceof JSONObject ? (JSONObject) objOpt : jSONObject;
    }

    public long optLong(int i2) {
        return optLong(i2, 0L);
    }

    public long optLong(int i2, long j2) {
        Number numberOptNumber = optNumber(i2, null);
        return numberOptNumber == null ? j2 : numberOptNumber.longValue();
    }

    public Long optLongObject(int i2) {
        return optLongObject(i2, 0L);
    }

    public Long optLongObject(int i2, Long l2) {
        Number numberOptNumber = optNumber(i2, null);
        return numberOptNumber == null ? l2 : Long.valueOf(numberOptNumber.longValue());
    }

    public Number optNumber(int i2) {
        return optNumber(i2, null);
    }

    public Number optNumber(int i2, Number number) {
        Object objOpt = opt(i2);
        if (!JSONObject.NULL.equals(objOpt)) {
            if (objOpt instanceof Number) {
                return (Number) objOpt;
            }
            if (objOpt instanceof String) {
                try {
                    return JSONObject.stringToNumber((String) objOpt);
                } catch (Exception unused) {
                }
            }
        }
        return number;
    }

    public Object optQuery(String str) {
        return optQuery(new JSONPointer(str));
    }

    public Object optQuery(JSONPointer jSONPointer) {
        try {
            return jSONPointer.queryFrom(this);
        } catch (JSONPointerException unused) {
            return null;
        }
    }

    public String optString(int i2) {
        return optString(i2, "");
    }

    public String optString(int i2, String str) {
        Object objOpt = opt(i2);
        return JSONObject.NULL.equals(objOpt) ? str : objOpt.toString();
    }

    public JSONArray put(double d2) throws JSONException {
        return put(Double.valueOf(d2));
    }

    public JSONArray put(float f2) throws JSONException {
        return put(Float.valueOf(f2));
    }

    public JSONArray put(int i2) {
        return put(Integer.valueOf(i2));
    }

    public JSONArray put(int i2, double d2) throws JSONException {
        return put(i2, Double.valueOf(d2));
    }

    public JSONArray put(int i2, float f2) throws JSONException {
        return put(i2, Float.valueOf(f2));
    }

    public JSONArray put(int i2, int i3) throws JSONException {
        return put(i2, Integer.valueOf(i3));
    }

    public JSONArray put(int i2, long j2) throws JSONException {
        return put(i2, Long.valueOf(j2));
    }

    public JSONArray put(int i2, Object obj) throws JSONException {
        if (i2 < 0) {
            throw new JSONException(Transition$$ExternalSyntheticLambda2.m(i2, "JSONArray[", "] not found."));
        }
        if (i2 < length()) {
            JSONObject.testValidity(obj);
            this.myArrayList.set(i2, obj);
            return this;
        }
        if (i2 == length()) {
            return put(obj);
        }
        this.myArrayList.ensureCapacity(i2 + 1);
        while (i2 != length()) {
            this.myArrayList.add(JSONObject.NULL);
        }
        return put(obj);
    }

    public JSONArray put(int i2, Collection<?> collection) throws JSONException {
        return put(i2, new JSONArray(collection));
    }

    public JSONArray put(int i2, Map<?, ?> map) throws JSONException {
        put(i2, new JSONObject(map, new JSONParserConfiguration()));
        return this;
    }

    public JSONArray put(int i2, Map<?, ?> map, JSONParserConfiguration jSONParserConfiguration) throws JSONException {
        put(i2, new JSONObject(map, jSONParserConfiguration));
        return this;
    }

    public JSONArray put(int i2, boolean z2) throws JSONException {
        return put(i2, z2 ? Boolean.TRUE : Boolean.FALSE);
    }

    public JSONArray put(long j2) {
        return put(Long.valueOf(j2));
    }

    public JSONArray put(Object obj) {
        JSONObject.testValidity(obj);
        this.myArrayList.add(obj);
        return this;
    }

    public JSONArray put(Collection<?> collection) {
        return put(new JSONArray(collection));
    }

    public JSONArray put(Map<?, ?> map) {
        return put(new JSONObject(map));
    }

    public JSONArray put(boolean z2) {
        return put(z2 ? Boolean.TRUE : Boolean.FALSE);
    }

    public JSONArray putAll(Iterable<?> iterable) {
        addAll(iterable, false);
        return this;
    }

    public JSONArray putAll(Object obj) throws JSONException {
        addAll(obj, false);
        return this;
    }

    public JSONArray putAll(Collection<?> collection) {
        addAll((Iterable<?>) collection, false);
        return this;
    }

    public JSONArray putAll(JSONArray jSONArray) {
        this.myArrayList.addAll(jSONArray.myArrayList);
        return this;
    }

    public Object query(String str) {
        return query(new JSONPointer(str));
    }

    public Object query(JSONPointer jSONPointer) {
        return jSONPointer.queryFrom(this);
    }

    public Object remove(int i2) {
        if (i2 < 0 || i2 >= length()) {
            return null;
        }
        return this.myArrayList.remove(i2);
    }

    public boolean similar(Object obj) {
        if (!(obj instanceof JSONArray)) {
            return false;
        }
        int length = length();
        JSONArray jSONArray = (JSONArray) obj;
        if (length != jSONArray.length()) {
            return false;
        }
        for (int i2 = 0; i2 < length; i2++) {
            Object obj2 = this.myArrayList.get(i2);
            Object obj3 = jSONArray.myArrayList.get(i2);
            if (obj2 != obj3) {
                if (obj2 == null) {
                    return false;
                }
                if (obj2 instanceof JSONObject) {
                    if (!((JSONObject) obj2).similar(obj3)) {
                        return false;
                    }
                } else if (obj2 instanceof JSONArray) {
                    if (!((JSONArray) obj2).similar(obj3)) {
                        return false;
                    }
                } else if ((obj2 instanceof Number) && (obj3 instanceof Number)) {
                    if (!JSONObject.isNumberSimilar((Number) obj2, (Number) obj3)) {
                        return false;
                    }
                } else if ((obj2 instanceof JSONString) && (obj3 instanceof JSONString)) {
                    if (!((JSONString) obj2).toJSONString().equals(((JSONString) obj3).toJSONString())) {
                        return false;
                    }
                } else if (!obj2.equals(obj3)) {
                    return false;
                }
            }
        }
        return true;
    }

    public JSONObject toJSONObject(JSONArray jSONArray) throws JSONException {
        if (jSONArray == null || jSONArray.isEmpty() || isEmpty()) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(jSONArray.length());
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            jSONObject.put(jSONArray.getString(i2), opt(i2));
        }
        return jSONObject;
    }

    public List<Object> toList() {
        ArrayList arrayList = new ArrayList(this.myArrayList.size());
        for (Object obj : this.myArrayList) {
            if (obj == null || JSONObject.NULL.equals(obj)) {
                arrayList.add(null);
            } else if (obj instanceof JSONArray) {
                arrayList.add(((JSONArray) obj).toList());
            } else if (obj instanceof JSONObject) {
                arrayList.add(((JSONObject) obj).toMap());
            } else {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public String toString() {
        try {
            return toString(0);
        } catch (Exception unused) {
            return null;
        }
    }

    public String toString(int i2) throws JSONException {
        return write(new StringWriter(), i2, 0).toString();
    }

    public Writer write(Writer writer) throws JSONException {
        return write(writer, 0, 0);
    }

    public Writer write(Writer writer, int i2, int i3) throws JSONException {
        try {
            int length = length();
            writer.write(91);
            int i4 = 0;
            if (length == 1) {
                try {
                    JSONObject.writeValue(writer, this.myArrayList.get(0), i2, i3);
                } catch (Exception e2) {
                    throw new JSONException("Unable to write JSONArray value at index: 0", e2);
                }
            } else if (length != 0) {
                int i5 = i3 + i2;
                boolean z2 = false;
                while (i4 < length) {
                    if (z2) {
                        writer.write(44);
                    }
                    if (i2 > 0) {
                        writer.write(10);
                    }
                    JSONObject.indent(writer, i5);
                    try {
                        JSONObject.writeValue(writer, this.myArrayList.get(i4), i2, i5);
                        i4++;
                        z2 = true;
                    } catch (Exception e3) {
                        throw new JSONException("Unable to write JSONArray value at index: " + i4, e3);
                    }
                }
                if (i2 > 0) {
                    writer.write(10);
                }
                JSONObject.indent(writer, i3);
            }
            writer.write(93);
            return writer;
        } catch (IOException e4) {
            throw new JSONException(e4);
        }
    }
}
