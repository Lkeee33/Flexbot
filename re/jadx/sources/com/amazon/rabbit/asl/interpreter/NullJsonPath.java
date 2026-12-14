package com.amazon.rabbit.asl.interpreter;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.math.BigDecimal;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JsonPath.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0002\u0010\tJ\u0018\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005H\u0016¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/asl/interpreter/NullJsonPath;", "Lcom/amazon/rabbit/asl/interpreter/JsonPath;", "<init>", "()V", "get", "Lcom/google/gson/JsonElement;", "document", "relaxed", "", "(Lcom/google/gson/JsonElement;Ljava/lang/Boolean;)Lcom/google/gson/JsonElement;", "set", "value", "RabbitAndroidStatesLanguage_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NullJsonPath implements JsonPath {
    public static final NullJsonPath INSTANCE = new NullJsonPath();

    private NullJsonPath() {
    }

    @Override // com.amazon.rabbit.asl.interpreter.JsonPath
    public JsonElement get(JsonElement document, Boolean relaxed) {
        Intrinsics.checkNotNullParameter(document, "document");
        return new JsonObject();
    }

    @Override // com.amazon.rabbit.asl.interpreter.JsonPath
    public /* bridge */ BigDecimal getAsBigDecimal(JsonElement jsonElement) {
        return super.getAsBigDecimal(jsonElement);
    }

    @Override // com.amazon.rabbit.asl.interpreter.JsonPath
    public /* bridge */ Boolean getAsBoolean(JsonElement jsonElement) {
        return super.getAsBoolean(jsonElement);
    }

    @Override // com.amazon.rabbit.asl.interpreter.JsonPath
    public /* bridge */ Date getAsDate(JsonElement jsonElement) {
        return super.getAsDate(jsonElement);
    }

    @Override // com.amazon.rabbit.asl.interpreter.JsonPath
    public /* bridge */ Integer getAsInt(JsonElement jsonElement) {
        return super.getAsInt(jsonElement);
    }

    @Override // com.amazon.rabbit.asl.interpreter.JsonPath
    public /* bridge */ Number getAsNumber(JsonElement jsonElement) {
        return super.getAsNumber(jsonElement);
    }

    @Override // com.amazon.rabbit.asl.interpreter.JsonPath
    public /* bridge */ String getAsString(JsonElement jsonElement) {
        return super.getAsString(jsonElement);
    }

    @Override // com.amazon.rabbit.asl.interpreter.JsonPath
    public JsonElement set(JsonElement document, JsonElement value) {
        Intrinsics.checkNotNullParameter(document, "document");
        Intrinsics.checkNotNullParameter(value, "value");
        return document;
    }
}
