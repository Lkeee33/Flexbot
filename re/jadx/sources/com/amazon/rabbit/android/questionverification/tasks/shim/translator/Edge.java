package com.amazon.rabbit.android.questionverification.tasks.shim.translator;

import androidx.camera.core.impl.AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ItemVerificationShimTranslationModels.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0006HÆ\u0003J7\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u001f\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/questionverification/tasks/shim/translator/Edge;", "", "nextNodeId", "", "previousNodeId", "decisionToEdgeMap", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getNextNodeId", "()Ljava/lang/String;", "getPreviousNodeId", "getDecisionToEdgeMap", "()Ljava/util/Map;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidQuestionVerification_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Edge {
    private final Map<String, Edge> decisionToEdgeMap;
    private final String nextNodeId;
    private final String previousNodeId;

    public Edge(String nextNodeId, String str, Map<String, Edge> map) {
        Intrinsics.checkNotNullParameter(nextNodeId, "nextNodeId");
        this.nextNodeId = nextNodeId;
        this.previousNodeId = str;
        this.decisionToEdgeMap = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Edge copy$default(Edge edge, String str, String str2, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = edge.nextNodeId;
        }
        if ((i2 & 2) != 0) {
            str2 = edge.previousNodeId;
        }
        if ((i2 & 4) != 0) {
            map = edge.decisionToEdgeMap;
        }
        return edge.copy(str, str2, map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNextNodeId() {
        return this.nextNodeId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPreviousNodeId() {
        return this.previousNodeId;
    }

    public final Map<String, Edge> component3() {
        return this.decisionToEdgeMap;
    }

    public final Edge copy(String nextNodeId, String previousNodeId, Map<String, Edge> decisionToEdgeMap) {
        Intrinsics.checkNotNullParameter(nextNodeId, "nextNodeId");
        return new Edge(nextNodeId, previousNodeId, decisionToEdgeMap);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Edge)) {
            return false;
        }
        Edge edge = (Edge) other;
        return Intrinsics.areEqual(this.nextNodeId, edge.nextNodeId) && Intrinsics.areEqual(this.previousNodeId, edge.previousNodeId) && Intrinsics.areEqual(this.decisionToEdgeMap, edge.decisionToEdgeMap);
    }

    public final Map<String, Edge> getDecisionToEdgeMap() {
        return this.decisionToEdgeMap;
    }

    public final String getNextNodeId() {
        return this.nextNodeId;
    }

    public final String getPreviousNodeId() {
        return this.previousNodeId;
    }

    public int hashCode() {
        int iHashCode = this.nextNodeId.hashCode() * 31;
        String str = this.previousNodeId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Map<String, Edge> map = this.decisionToEdgeMap;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, this.decisionToEdgeMap, MetricSchema$$ExternalSyntheticOutline2.m("Edge(nextNodeId=", this.nextNodeId, ", previousNodeId=", this.previousNodeId, ", decisionToEdgeMap="));
    }
}
