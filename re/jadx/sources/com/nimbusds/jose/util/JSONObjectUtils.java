package com.nimbusds.jose.util;

import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import com.nimbusds.jose.shaded.gson.Gson;
import com.nimbusds.jose.shaded.gson.GsonBuilder;
import com.nimbusds.jose.shaded.gson.Strictness;
import com.nimbusds.jose.shaded.gson.ToNumberPolicy;
import com.nimbusds.jose.shaded.gson.reflect.TypeToken;
import com.nimbusds.jwt.util.DateUtils;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.net.URI;
import java.net.URISyntaxException;
import java.text.ParseException;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes17.dex */
public class JSONObjectUtils {
    private static final Gson GSON;

    static {
        GsonBuilder gsonBuilder = new GsonBuilder();
        Strictness strictness = Strictness.STRICT;
        Objects.requireNonNull(strictness);
        gsonBuilder.strictness = strictness;
        gsonBuilder.serializeNulls = true;
        ToNumberPolicy toNumberPolicy = ToNumberPolicy.LONG_OR_DOUBLE;
        Objects.requireNonNull(toNumberPolicy);
        gsonBuilder.objectToNumberStrategy = toNumberPolicy;
        gsonBuilder.escapeHtmlChars = false;
        GSON = gsonBuilder.create();
    }

    private JSONObjectUtils() {
    }

    public static Base64URL getBase64URL(Map<String, Object> map, String str) throws ParseException {
        String string = getString(map, str);
        if (string == null) {
            return null;
        }
        return new Base64URL(string);
    }

    public static boolean getBoolean(Map<String, Object> map, String str) throws ParseException {
        Boolean bool = (Boolean) getGeneric(map, str, Boolean.class);
        if (bool != null) {
            return bool.booleanValue();
        }
        throw new ParseException(GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("JSON object member ", str, " is missing or null"), 0);
    }

    public static double getDouble(Map<String, Object> map, String str) throws ParseException {
        Number number = (Number) getGeneric(map, str, Number.class);
        if (number != null) {
            return number.doubleValue();
        }
        throw new ParseException(GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("JSON object member ", str, " is missing or null"), 0);
    }

    public static Date getEpochSecondAsDate(Map<String, Object> map, String str) throws ParseException {
        Number number = (Number) getGeneric(map, str, Number.class);
        if (number == null) {
            return null;
        }
        return DateUtils.fromSecondsSinceEpoch(number.longValue());
    }

    public static float getFloat(Map<String, Object> map, String str) throws ParseException {
        Number number = (Number) getGeneric(map, str, Number.class);
        if (number != null) {
            return number.floatValue();
        }
        throw new ParseException(GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("JSON object member ", str, " is missing or null"), 0);
    }

    private static <T> T getGeneric(Map<String, Object> map, String str, Class<T> cls) throws ParseException {
        if (map.get(str) == null) {
            return null;
        }
        T t2 = (T) map.get(str);
        if (cls.isAssignableFrom(t2.getClass())) {
            return t2;
        }
        throw new ParseException(GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Unexpected type of JSON object member ", str, ""), 0);
    }

    public static int getInt(Map<String, Object> map, String str) throws ParseException {
        Number number = (Number) getGeneric(map, str, Number.class);
        if (number != null) {
            return number.intValue();
        }
        throw new ParseException(GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("JSON object member ", str, " is missing or null"), 0);
    }

    public static List<Object> getJSONArray(Map<String, Object> map, String str) throws ParseException {
        return (List) getGeneric(map, str, List.class);
    }

    public static Map<String, Object> getJSONObject(Map<String, Object> map, String str) throws ParseException {
        Map<String, Object> map2 = (Map) getGeneric(map, str, Map.class);
        if (map2 == null) {
            return null;
        }
        Iterator<String> it = map2.keySet().iterator();
        while (it.hasNext()) {
            if (!(it.next() instanceof String)) {
                throw new ParseException(GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("JSON object member ", str, " not a JSON object"), 0);
            }
        }
        return map2;
    }

    public static Map<String, Object>[] getJSONObjectArray(Map<String, Object> map, String str) throws ParseException {
        List<Object> jSONArray = getJSONArray(map, str);
        if (jSONArray == null) {
            return null;
        }
        if (jSONArray.isEmpty()) {
            return new HashMap[0];
        }
        for (Object obj : jSONArray) {
            if (obj != null && (obj instanceof Map)) {
                try {
                    return (Map[]) jSONArray.toArray(new Map[0]);
                } catch (ArrayStoreException unused) {
                }
            }
        }
        throw new ParseException(GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("JSON object member ", str, " is not an array of JSON objects"), 0);
    }

    public static long getLong(Map<String, Object> map, String str) throws ParseException {
        Number number = (Number) getGeneric(map, str, Number.class);
        if (number != null) {
            return number.longValue();
        }
        throw new ParseException(GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("JSON object member ", str, " is missing or null"), 0);
    }

    public static String getString(Map<String, Object> map, String str) throws ParseException {
        return (String) getGeneric(map, str, String.class);
    }

    public static String[] getStringArray(Map<String, Object> map, String str) throws ParseException {
        List<Object> jSONArray = getJSONArray(map, str);
        if (jSONArray == null) {
            return null;
        }
        try {
            return (String[]) jSONArray.toArray(new String[0]);
        } catch (ArrayStoreException unused) {
            throw new ParseException(GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("JSON object member ", str, " is not an array of strings"), 0);
        }
    }

    public static List<String> getStringList(Map<String, Object> map, String str) throws ParseException {
        String[] stringArray = getStringArray(map, str);
        if (stringArray == null) {
            return null;
        }
        return Arrays.asList(stringArray);
    }

    public static URI getURI(Map<String, Object> map, String str) throws ParseException {
        String string = getString(map, str);
        if (string == null) {
            return null;
        }
        try {
            return new URI(string);
        } catch (URISyntaxException e2) {
            throw new ParseException(e2.getMessage(), 0);
        }
    }

    public static Map<String, Object> newJSONObject() {
        return new HashMap();
    }

    public static Map<String, Object> parse(String str) throws ParseException {
        return parse(str, -1);
    }

    public static Map<String, Object> parse(String str, int i2) throws ParseException {
        if (str == null) {
            throw new ParseException("The JSON object string must not be null", 0);
        }
        if (str.trim().isEmpty()) {
            throw new ParseException("Invalid JSON object", 0);
        }
        if (i2 >= 0 && str.length() > i2) {
            throw new ParseException(Transition$$ExternalSyntheticLambda2.m(i2, "The parsed string is longer than the max accepted size of ", " characters"), 0);
        }
        try {
            return (Map) GSON.fromJson(str, TypeToken.getParameterized(Map.class, String.class, Object.class).type);
        } catch (Exception unused) {
            throw new ParseException("Invalid JSON object", 0);
        } catch (StackOverflowError unused2) {
            throw new ParseException("Excessive JSON object and / or array nesting", 0);
        }
    }

    @Deprecated
    public static Map<String, Object> parseJSONObject(String str) throws ParseException {
        return parse(str);
    }

    public static String toJSONString(Map<String, ?> map) {
        Gson gson = GSON;
        Objects.requireNonNull(map);
        return gson.toJson(map);
    }
}
