package com.nimbusds.jose.util;

import com.nimbusds.jose.shaded.gson.Gson;
import com.nimbusds.jose.shaded.gson.GsonBuilder;
import com.nimbusds.jose.shaded.gson.Strictness;
import com.nimbusds.jose.shaded.gson.ToNumberPolicy;
import com.nimbusds.jose.shaded.gson.reflect.TypeToken;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes17.dex */
public class JSONArrayUtils {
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

    private JSONArrayUtils() {
    }

    public static List<Object> newJSONArray() {
        return new ArrayList();
    }

    public static List<Object> parse(String str) throws ParseException {
        if (str == null) {
            throw new ParseException("The JSON array string must not be null", 0);
        }
        if (str.trim().isEmpty()) {
            throw new ParseException("Invalid JSON array", 0);
        }
        try {
            return (List) GSON.fromJson(str, TypeToken.getParameterized(List.class, Object.class).type);
        } catch (Exception unused) {
            throw new ParseException("Invalid JSON array", 0);
        } catch (StackOverflowError unused2) {
            throw new ParseException("Excessive JSON object and / or array nesting", 0);
        }
    }

    public static String toJSONString(List<?> list) {
        Gson gson = GSON;
        Objects.requireNonNull(list);
        return gson.toJson(list);
    }
}
