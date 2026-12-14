package com.amazon.rabbit.instruction.client.kotlin.infrastructure;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.instruction.client.kotlin.EventContent;
import com.google.gson.JsonObject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Serializer.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/infrastructure/JsonEventContent;", "Lcom/amazon/rabbit/instruction/client/kotlin/EventContent;", "content", "Lcom/google/gson/JsonObject;", "type", "", "<init>", "(Lcom/google/gson/JsonObject;Ljava/lang/String;)V", "getContent", "()Lcom/google/gson/JsonObject;", "getType", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class JsonEventContent extends EventContent {
    private final JsonObject content;
    private final String type;

    public JsonEventContent(JsonObject content, String type) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(type, "type");
        this.content = content;
        this.type = type;
    }

    public /* synthetic */ JsonEventContent(JsonObject jsonObject, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(jsonObject, (i2 & 2) != 0 ? "JsonEventContent" : str);
    }

    public static /* synthetic */ JsonEventContent copy$default(JsonEventContent jsonEventContent, JsonObject jsonObject, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            jsonObject = jsonEventContent.content;
        }
        if ((i2 & 2) != 0) {
            str = jsonEventContent.type;
        }
        return jsonEventContent.copy(jsonObject, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final JsonObject getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public final JsonEventContent copy(JsonObject content, String type) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(type, "type");
        return new JsonEventContent(content, type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JsonEventContent)) {
            return false;
        }
        JsonEventContent jsonEventContent = (JsonEventContent) other;
        return Intrinsics.areEqual(this.content, jsonEventContent.content) && Intrinsics.areEqual(this.type, jsonEventContent.type);
    }

    public final JsonObject getContent() {
        return this.content;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return this.type.hashCode() + (this.content.hashCode() * 31);
    }

    public String toString() {
        return "JsonEventContent(content=" + this.content + ", type=" + this.type + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
