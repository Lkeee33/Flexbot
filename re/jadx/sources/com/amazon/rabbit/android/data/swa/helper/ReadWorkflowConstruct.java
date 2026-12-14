package com.amazon.rabbit.android.data.swa.helper;

import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.deg.EnrichmentsDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.itinerarycontract.TargetType;
import com.amazon.rabbit.itinerarycontract.WorkflowConstructType;
import com.google.gson.JsonObject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReadWorkflowStateMachineHelper.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\nHÆ\u0003J;\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0014\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020 HÖ\u0081\u0004J\n\u0010!\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/amazon/rabbit/android/data/swa/helper/ReadWorkflowConstruct;", "", "data", "Lcom/google/gson/JsonObject;", "id", "", EnrichmentsDaoConstants.COL_EXPECTED_EXECUTOR_TARGET_ID, "targetType", "Lcom/amazon/rabbit/itinerarycontract/TargetType;", "type", "Lcom/amazon/rabbit/itinerarycontract/WorkflowConstructType;", "<init>", "(Lcom/google/gson/JsonObject;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/itinerarycontract/TargetType;Lcom/amazon/rabbit/itinerarycontract/WorkflowConstructType;)V", "getData", "()Lcom/google/gson/JsonObject;", "getId", "()Ljava/lang/String;", "getTargetId", "getTargetType", "()Lcom/amazon/rabbit/itinerarycontract/TargetType;", "getType", "()Lcom/amazon/rabbit/itinerarycontract/WorkflowConstructType;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ReadWorkflowConstruct {
    public static final int $stable = 8;
    private final JsonObject data;
    private final String id;
    private final String targetId;
    private final TargetType targetType;
    private final WorkflowConstructType type;

    public ReadWorkflowConstruct(JsonObject data, String id, String targetId, TargetType targetType, WorkflowConstructType type) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(targetId, "targetId");
        Intrinsics.checkNotNullParameter(targetType, "targetType");
        Intrinsics.checkNotNullParameter(type, "type");
        this.data = data;
        this.id = id;
        this.targetId = targetId;
        this.targetType = targetType;
        this.type = type;
    }

    public static /* synthetic */ ReadWorkflowConstruct copy$default(ReadWorkflowConstruct readWorkflowConstruct, JsonObject jsonObject, String str, String str2, TargetType targetType, WorkflowConstructType workflowConstructType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            jsonObject = readWorkflowConstruct.data;
        }
        if ((i2 & 2) != 0) {
            str = readWorkflowConstruct.id;
        }
        if ((i2 & 4) != 0) {
            str2 = readWorkflowConstruct.targetId;
        }
        if ((i2 & 8) != 0) {
            targetType = readWorkflowConstruct.targetType;
        }
        if ((i2 & 16) != 0) {
            workflowConstructType = readWorkflowConstruct.type;
        }
        WorkflowConstructType workflowConstructType2 = workflowConstructType;
        String str3 = str2;
        return readWorkflowConstruct.copy(jsonObject, str, str3, targetType, workflowConstructType2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final JsonObject getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTargetId() {
        return this.targetId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TargetType getTargetType() {
        return this.targetType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final WorkflowConstructType getType() {
        return this.type;
    }

    public final ReadWorkflowConstruct copy(JsonObject data, String id, String targetId, TargetType targetType, WorkflowConstructType type) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(targetId, "targetId");
        Intrinsics.checkNotNullParameter(targetType, "targetType");
        Intrinsics.checkNotNullParameter(type, "type");
        return new ReadWorkflowConstruct(data, id, targetId, targetType, type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReadWorkflowConstruct)) {
            return false;
        }
        ReadWorkflowConstruct readWorkflowConstruct = (ReadWorkflowConstruct) other;
        return Intrinsics.areEqual(this.data, readWorkflowConstruct.data) && Intrinsics.areEqual(this.id, readWorkflowConstruct.id) && Intrinsics.areEqual(this.targetId, readWorkflowConstruct.targetId) && this.targetType == readWorkflowConstruct.targetType && this.type == readWorkflowConstruct.type;
    }

    public final JsonObject getData() {
        return this.data;
    }

    public final String getId() {
        return this.id;
    }

    public final String getTargetId() {
        return this.targetId;
    }

    public final TargetType getTargetType() {
        return this.targetType;
    }

    public final WorkflowConstructType getType() {
        return this.type;
    }

    public int hashCode() {
        return this.type.hashCode() + ((this.targetType.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.data.hashCode() * 31, 31, this.id), 31, this.targetId)) * 31);
    }

    public String toString() {
        return "ReadWorkflowConstruct(data=" + this.data + ", id=" + this.id + ", targetId=" + this.targetId + ", targetType=" + this.targetType + ", type=" + this.type + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
