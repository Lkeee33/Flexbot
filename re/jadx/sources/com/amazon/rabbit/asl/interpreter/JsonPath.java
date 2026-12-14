package com.amazon.rabbit.asl.interpreter;

import com.google.gson.JsonElement;
import com.google.gson.internal.bind.util.ISO8601Utils;
import java.math.BigDecimal;
import java.text.ParsePosition;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JsonPath.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0004\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0017\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¢\u0006\u0002\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0017\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¢\u0006\u0002\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J!\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u000eH&¢\u0006\u0002\u0010\u0014J\u0018\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0005H&¨\u0006\u0017À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/asl/interpreter/JsonPath;", "", "getAsString", "", "document", "Lcom/google/gson/JsonElement;", "getAsNumber", "", "getAsInt", "", "(Lcom/google/gson/JsonElement;)Ljava/lang/Integer;", "getAsBigDecimal", "Ljava/math/BigDecimal;", "getAsBoolean", "", "(Lcom/google/gson/JsonElement;)Ljava/lang/Boolean;", "getAsDate", "Ljava/util/Date;", "get", "relaxed", "(Lcom/google/gson/JsonElement;Ljava/lang/Boolean;)Lcom/google/gson/JsonElement;", "set", "value", "RabbitAndroidStatesLanguage_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface JsonPath {

    /* JADX INFO: compiled from: JsonPath.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static BigDecimal getAsBigDecimal(JsonPath jsonPath, JsonElement document) {
            Intrinsics.checkNotNullParameter(document, "document");
            return JsonPath.super.getAsBigDecimal(document);
        }

        @Deprecated
        public static Boolean getAsBoolean(JsonPath jsonPath, JsonElement document) {
            Intrinsics.checkNotNullParameter(document, "document");
            return JsonPath.super.getAsBoolean(document);
        }

        @Deprecated
        public static Date getAsDate(JsonPath jsonPath, JsonElement document) {
            Intrinsics.checkNotNullParameter(document, "document");
            return JsonPath.super.getAsDate(document);
        }

        @Deprecated
        public static Integer getAsInt(JsonPath jsonPath, JsonElement document) {
            Intrinsics.checkNotNullParameter(document, "document");
            return JsonPath.super.getAsInt(document);
        }

        @Deprecated
        public static Number getAsNumber(JsonPath jsonPath, JsonElement document) {
            Intrinsics.checkNotNullParameter(document, "document");
            return JsonPath.super.getAsNumber(document);
        }

        @Deprecated
        public static String getAsString(JsonPath jsonPath, JsonElement document) {
            Intrinsics.checkNotNullParameter(document, "document");
            return JsonPath.super.getAsString(document);
        }
    }

    static /* synthetic */ JsonElement get$default(JsonPath jsonPath, JsonElement jsonElement, Boolean bool, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: get");
        }
        if ((i2 & 2) != 0) {
            bool = Boolean.TRUE;
        }
        return jsonPath.get(jsonElement, bool);
    }

    JsonElement get(JsonElement document, Boolean relaxed);

    default BigDecimal getAsBigDecimal(JsonElement document) {
        Intrinsics.checkNotNullParameter(document, "document");
        JsonElement jsonElement = get$default(this, document, null, 2, null);
        if (jsonElement.isJsonPrimitive() && jsonElement.getAsJsonPrimitive().isNumber()) {
            return jsonElement.getAsBigDecimal();
        }
        return null;
    }

    default Boolean getAsBoolean(JsonElement document) {
        Intrinsics.checkNotNullParameter(document, "document");
        JsonElement jsonElement = get$default(this, document, null, 2, null);
        if (jsonElement.isJsonPrimitive() && jsonElement.getAsJsonPrimitive().isBoolean()) {
            return Boolean.valueOf(jsonElement.getAsBoolean());
        }
        return null;
    }

    default Date getAsDate(JsonElement document) {
        Intrinsics.checkNotNullParameter(document, "document");
        String asString = getAsString(document);
        if (asString != null) {
            return ISO8601Utils.parse(asString, new ParsePosition(0));
        }
        return null;
    }

    default Integer getAsInt(JsonElement document) {
        Intrinsics.checkNotNullParameter(document, "document");
        JsonElement jsonElement = get$default(this, document, null, 2, null);
        if (jsonElement.isJsonPrimitive() && jsonElement.getAsJsonPrimitive().isNumber()) {
            return Integer.valueOf(jsonElement.getAsInt());
        }
        return null;
    }

    default Number getAsNumber(JsonElement document) {
        Intrinsics.checkNotNullParameter(document, "document");
        JsonElement jsonElement = get$default(this, document, null, 2, null);
        if (jsonElement.isJsonPrimitive() && jsonElement.getAsJsonPrimitive().isNumber()) {
            return jsonElement.getAsNumber();
        }
        return null;
    }

    default String getAsString(JsonElement document) {
        Intrinsics.checkNotNullParameter(document, "document");
        JsonElement jsonElement = get$default(this, document, null, 2, null);
        if (jsonElement.isJsonPrimitive() && jsonElement.getAsJsonPrimitive().isString()) {
            return jsonElement.getAsString();
        }
        return null;
    }

    JsonElement set(JsonElement document, JsonElement value);
}
