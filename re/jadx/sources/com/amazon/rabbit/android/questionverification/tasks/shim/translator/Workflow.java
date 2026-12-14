package com.amazon.rabbit.android.questionverification.tasks.shim.translator;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ItemVerificationShimTranslationModels.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0017\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J+\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001f\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/questionverification/tasks/shim/translator/Workflow;", "", "rootNodeId", "", "decisionToEdgeMap", "", "Lcom/amazon/rabbit/android/questionverification/tasks/shim/translator/Edge;", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "getRootNodeId", "()Ljava/lang/String;", "getDecisionToEdgeMap", "()Ljava/util/Map;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidQuestionVerification_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Workflow {
    private final Map<String, Edge> decisionToEdgeMap;
    private final String rootNodeId;

    public Workflow(String rootNodeId, Map<String, Edge> map) {
        Intrinsics.checkNotNullParameter(rootNodeId, "rootNodeId");
        this.rootNodeId = rootNodeId;
        this.decisionToEdgeMap = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Workflow copy$default(Workflow workflow, String str, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = workflow.rootNodeId;
        }
        if ((i2 & 2) != 0) {
            map = workflow.decisionToEdgeMap;
        }
        return workflow.copy(str, map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRootNodeId() {
        return this.rootNodeId;
    }

    public final Map<String, Edge> component2() {
        return this.decisionToEdgeMap;
    }

    public final Workflow copy(String rootNodeId, Map<String, Edge> decisionToEdgeMap) {
        Intrinsics.checkNotNullParameter(rootNodeId, "rootNodeId");
        return new Workflow(rootNodeId, decisionToEdgeMap);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Workflow)) {
            return false;
        }
        Workflow workflow = (Workflow) other;
        return Intrinsics.areEqual(this.rootNodeId, workflow.rootNodeId) && Intrinsics.areEqual(this.decisionToEdgeMap, workflow.decisionToEdgeMap);
    }

    public final Map<String, Edge> getDecisionToEdgeMap() {
        return this.decisionToEdgeMap;
    }

    public final String getRootNodeId() {
        return this.rootNodeId;
    }

    public int hashCode() {
        int iHashCode = this.rootNodeId.hashCode() * 31;
        Map<String, Edge> map = this.decisionToEdgeMap;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    public String toString() {
        return "Workflow(rootNodeId=" + this.rootNodeId + ", decisionToEdgeMap=" + this.decisionToEdgeMap + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
