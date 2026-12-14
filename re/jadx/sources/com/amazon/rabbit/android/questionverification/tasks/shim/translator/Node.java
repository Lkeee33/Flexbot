package com.amazon.rabbit.android.questionverification.tasks.shim.translator;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.JsonElement;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ItemVerificationShimTranslationModels.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/questionverification/tasks/shim/translator/Node;", "", "nodeId", "", "type", "nodeDetails", "Lcom/google/gson/JsonElement;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/JsonElement;)V", "getNodeId", "()Ljava/lang/String;", "getType", "getNodeDetails", "()Lcom/google/gson/JsonElement;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidQuestionVerification_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Node {
    private final JsonElement nodeDetails;
    private final String nodeId;
    private final String type;

    public Node(String nodeId, String type, JsonElement nodeDetails) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(nodeDetails, "nodeDetails");
        this.nodeId = nodeId;
        this.type = type;
        this.nodeDetails = nodeDetails;
    }

    public static /* synthetic */ Node copy$default(Node node, String str, String str2, JsonElement jsonElement, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = node.nodeId;
        }
        if ((i2 & 2) != 0) {
            str2 = node.type;
        }
        if ((i2 & 4) != 0) {
            jsonElement = node.nodeDetails;
        }
        return node.copy(str, str2, jsonElement);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNodeId() {
        return this.nodeId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final JsonElement getNodeDetails() {
        return this.nodeDetails;
    }

    public final Node copy(String nodeId, String type, JsonElement nodeDetails) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(nodeDetails, "nodeDetails");
        return new Node(nodeId, type, nodeDetails);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Node)) {
            return false;
        }
        Node node = (Node) other;
        return Intrinsics.areEqual(this.nodeId, node.nodeId) && Intrinsics.areEqual(this.type, node.type) && Intrinsics.areEqual(this.nodeDetails, node.nodeDetails);
    }

    public final JsonElement getNodeDetails() {
        return this.nodeDetails;
    }

    public final String getNodeId() {
        return this.nodeId;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return this.nodeDetails.hashCode() + c$$ExternalSyntheticOutline0.m(this.nodeId.hashCode() * 31, 31, this.type);
    }

    public String toString() {
        String str = this.nodeId;
        String str2 = this.type;
        JsonElement jsonElement = this.nodeDetails;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("Node(nodeId=", str, ", type=", str2, ", nodeDetails=");
        sbM.append(jsonElement);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
