package com.amazon.accesspointdx.lockerinteraction.util;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.internal.Excluder;

/* JADX INFO: loaded from: classes22.dex */
public final class JsonUtil {
    private static Gson gson;

    static {
        GsonBuilder gsonBuilder = new GsonBuilder();
        Excluder excluderM20692clone = gsonBuilder.excluder.m20692clone();
        excluderM20692clone.modifiers = new int[]{128}[0];
        gsonBuilder.excluder = excluderM20692clone;
        gsonBuilder.complexMapKeySerialization = true;
        gson = gsonBuilder.create();
    }

    private JsonUtil() {
    }

    public static <T> T objectify(String str, Class<T> cls) {
        if (str == null) {
            throw new NullPointerException("payload is marked non-null but is null");
        }
        if (cls != null) {
            return (T) gson.fromJson(cls, str);
        }
        throw new NullPointerException("classType is marked non-null but is null");
    }

    public static <T> String stringify(T t2) {
        if (t2 != null) {
            return gson.toJson(t2);
        }
        throw new NullPointerException("payload is marked non-null but is null");
    }
}
