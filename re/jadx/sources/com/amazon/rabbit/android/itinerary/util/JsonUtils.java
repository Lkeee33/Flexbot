package com.amazon.rabbit.android.itinerary.util;

import com.google.gson.JsonObject;

/* JADX INFO: loaded from: classes6.dex */
public final class JsonUtils {
    private JsonUtils() {
    }

    public static Double optionalDouble(JsonObject jsonObject, String str) {
        return optionalDoubleWithDefault(jsonObject, str, Double.valueOf(0.0d));
    }

    public static Double optionalDoubleWithDefault(JsonObject jsonObject, String str, Double d2) {
        return (jsonObject.get(str) == null || jsonObject.get(str).isJsonNull()) ? d2 : Double.valueOf(jsonObject.get(str).getAsDouble());
    }

    public static int optionalIntWithDefault(JsonObject jsonObject, String str, int i2) {
        return (jsonObject.get(str) == null || jsonObject.get(str).isJsonNull()) ? i2 : jsonObject.get(str).getAsInt();
    }

    public static String optionalString(JsonObject jsonObject, String str) {
        return optionalStringWithDefault(jsonObject, str, "");
    }

    public static String optionalStringWithDefault(JsonObject jsonObject, String str, String str2) {
        return (jsonObject.get(str) == null || jsonObject.get(str).isJsonNull()) ? str2 : jsonObject.get(str).getAsString();
    }
}
