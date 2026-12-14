package com.amazon.rabbit.pickup.workflow.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.asl.interpreter.JsonPath;
import com.amazon.rabbit.asl.interpreter.PathNotFoundException;
import com.google.gson.JsonElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExtensionPredicate.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0011\u001a\u00020\u0005J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/amazon/rabbit/pickup/workflow/model/ExtensionPredicateOperand;", "", "type", "Lcom/amazon/rabbit/pickup/workflow/model/ExtensionPredicateOperandType;", "value", "Lcom/google/gson/JsonElement;", "valuePath", "Lcom/amazon/rabbit/asl/interpreter/JsonPath;", "<init>", "(Lcom/amazon/rabbit/pickup/workflow/model/ExtensionPredicateOperandType;Lcom/google/gson/JsonElement;Lcom/amazon/rabbit/asl/interpreter/JsonPath;)V", "getType", "()Lcom/amazon/rabbit/pickup/workflow/model/ExtensionPredicateOperandType;", "getValue", "()Lcom/google/gson/JsonElement;", "getValuePath", "()Lcom/amazon/rabbit/asl/interpreter/JsonPath;", "determinedValue", "context", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ExtensionPredicateOperand {
    private final ExtensionPredicateOperandType type;
    private final JsonElement value;
    private final JsonPath valuePath;

    public ExtensionPredicateOperand(ExtensionPredicateOperandType type, JsonElement jsonElement, JsonPath jsonPath) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.value = jsonElement;
        this.valuePath = jsonPath;
    }

    public static /* synthetic */ ExtensionPredicateOperand copy$default(ExtensionPredicateOperand extensionPredicateOperand, ExtensionPredicateOperandType extensionPredicateOperandType, JsonElement jsonElement, JsonPath jsonPath, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            extensionPredicateOperandType = extensionPredicateOperand.type;
        }
        if ((i2 & 2) != 0) {
            jsonElement = extensionPredicateOperand.value;
        }
        if ((i2 & 4) != 0) {
            jsonPath = extensionPredicateOperand.valuePath;
        }
        return extensionPredicateOperand.copy(extensionPredicateOperandType, jsonElement, jsonPath);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ExtensionPredicateOperandType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final JsonElement getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final JsonPath getValuePath() {
        return this.valuePath;
    }

    public final ExtensionPredicateOperand copy(ExtensionPredicateOperandType type, JsonElement value, JsonPath valuePath) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new ExtensionPredicateOperand(type, value, valuePath);
    }

    public final JsonElement determinedValue(JsonElement context) {
        Intrinsics.checkNotNullParameter(context, "context");
        JsonPath jsonPath = this.valuePath;
        if (jsonPath == null) {
            return this.value;
        }
        try {
            JsonElement jsonElement = JsonPath.get$default(jsonPath, context, null, 2, null);
            if (jsonElement.isJsonNull()) {
                return null;
            }
            return jsonElement;
        } catch (PathNotFoundException unused) {
            return null;
        }
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExtensionPredicateOperand)) {
            return false;
        }
        ExtensionPredicateOperand extensionPredicateOperand = (ExtensionPredicateOperand) other;
        return this.type == extensionPredicateOperand.type && Intrinsics.areEqual(this.value, extensionPredicateOperand.value) && Intrinsics.areEqual(this.valuePath, extensionPredicateOperand.valuePath);
    }

    public final ExtensionPredicateOperandType getType() {
        return this.type;
    }

    public final JsonElement getValue() {
        return this.value;
    }

    public final JsonPath getValuePath() {
        return this.valuePath;
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        JsonElement jsonElement = this.value;
        int iHashCode2 = (iHashCode + (jsonElement == null ? 0 : jsonElement.hashCode())) * 31;
        JsonPath jsonPath = this.valuePath;
        return iHashCode2 + (jsonPath != null ? jsonPath.hashCode() : 0);
    }

    public String toString() {
        return "ExtensionPredicateOperand(type=" + this.type + ", value=" + this.value + ", valuePath=" + this.valuePath + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
