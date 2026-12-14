package com.amazon.rabbit.asl.interpreter.internal;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JsonElementExtensions.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a \u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0000\u001a \u0010\u0006\u001a\u00020\u0002*\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0000\u001a \u0010\u0006\u001a\u00020\b*\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0002\u001a \u0010\u0000\u001a\u00020\u0001*\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0002\u001a \u0010\u0006\u001a\u00020\t*\u00020\t2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0002\u001a \u0010\u0000\u001a\u00020\u0001*\u00020\t2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0002¨\u0006\n"}, d2 = {"set", "", "Lcom/google/gson/JsonElement;", "keu", "", "value", "replace", "key", "Lcom/google/gson/JsonObject;", "Lcom/google/gson/JsonArray;", "RabbitAndroidStatesLanguage_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class JsonElementExtensionsKt {
    private static final JsonArray replace(JsonArray jsonArray, Object obj, JsonElement jsonElement) {
        JsonArray jsonArray2 = new JsonArray();
        Iterator<JsonElement> it = jsonArray.iterator();
        while (it.hasNext()) {
            jsonArray2.add(it.next());
        }
        set(jsonArray2, obj, jsonElement);
        return jsonArray2;
    }

    public static final JsonElement replace(JsonElement jsonElement, Object obj, JsonElement jsonElement2) {
        Intrinsics.checkNotNullParameter(jsonElement, "<this>");
        if (jsonElement instanceof JsonObject) {
            return replace((JsonObject) jsonElement, obj, jsonElement2);
        }
        if (jsonElement instanceof JsonArray) {
            return replace((JsonArray) jsonElement, obj, jsonElement2);
        }
        throw new IllegalStateException(("Unsupported type: " + jsonElement).toString());
    }

    private static final JsonObject replace(JsonObject jsonObject, Object obj, JsonElement jsonElement) {
        JsonObject jsonObject2 = new JsonObject();
        Set<Map.Entry<String, JsonElement>> setEntrySet = jsonObject.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "entrySet(...)");
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            jsonObject2.add((String) entry.getKey(), (JsonElement) entry.getValue());
        }
        set(jsonObject2, obj, jsonElement);
        return jsonObject2;
    }

    private static final void set(JsonArray jsonArray, Object obj, JsonElement jsonElement) {
        int iIntValue;
        if (obj == null) {
            iIntValue = jsonArray.size();
        } else {
            iIntValue = obj instanceof Integer ? ((Number) obj).intValue() : Integer.parseInt(obj.toString());
        }
        if (jsonElement == null) {
            jsonArray.remove(iIntValue);
        } else if (iIntValue != jsonArray.size()) {
            jsonArray.set(iIntValue, jsonElement);
        } else {
            jsonArray.add(jsonElement);
            Unit unit = Unit.INSTANCE;
        }
    }

    public static final void set(JsonElement jsonElement, Object obj, JsonElement jsonElement2) {
        Intrinsics.checkNotNullParameter(jsonElement, "<this>");
        if (jsonElement instanceof JsonObject) {
            set((JsonObject) jsonElement, obj, jsonElement2);
        } else if (jsonElement instanceof JsonArray) {
            set((JsonArray) jsonElement, obj, jsonElement2);
        } else {
            throw new IllegalStateException(("Unsupported type: " + jsonElement).toString());
        }
    }

    private static final void set(JsonObject jsonObject, Object obj, JsonElement jsonElement) {
        if (jsonElement == null) {
            jsonObject.remove(String.valueOf(obj));
        } else {
            jsonObject.add(String.valueOf(obj), jsonElement);
        }
    }
}
