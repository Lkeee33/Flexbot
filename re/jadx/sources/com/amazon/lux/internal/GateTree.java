package com.amazon.lux.internal;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GateEngine.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B#\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0004HÖ\u0081\u0004R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/amazon/lux/internal/GateTree;", "", "sessions", "", "", "Lcom/amazon/lux/internal/SessionNode;", "otherSession", "<init>", "(Ljava/util/Map;Lcom/amazon/lux/internal/SessionNode;)V", "getSessions", "()Ljava/util/Map;", "getOtherSession", "()Lcom/amazon/lux/internal/SessionNode;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "LuxAndroidMobileAnalytics_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GateTree {
    private final SessionNode otherSession;
    private final Map<String, SessionNode> sessions;

    public GateTree(Map<String, SessionNode> sessions, SessionNode otherSession) {
        Intrinsics.checkNotNullParameter(sessions, "sessions");
        Intrinsics.checkNotNullParameter(otherSession, "otherSession");
        this.sessions = sessions;
        this.otherSession = otherSession;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GateTree copy$default(GateTree gateTree, Map map, SessionNode sessionNode, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            map = gateTree.sessions;
        }
        if ((i2 & 2) != 0) {
            sessionNode = gateTree.otherSession;
        }
        return gateTree.copy(map, sessionNode);
    }

    public final Map<String, SessionNode> component1() {
        return this.sessions;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SessionNode getOtherSession() {
        return this.otherSession;
    }

    public final GateTree copy(Map<String, SessionNode> sessions, SessionNode otherSession) {
        Intrinsics.checkNotNullParameter(sessions, "sessions");
        Intrinsics.checkNotNullParameter(otherSession, "otherSession");
        return new GateTree(sessions, otherSession);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GateTree)) {
            return false;
        }
        GateTree gateTree = (GateTree) other;
        return Intrinsics.areEqual(this.sessions, gateTree.sessions) && Intrinsics.areEqual(this.otherSession, gateTree.otherSession);
    }

    public final SessionNode getOtherSession() {
        return this.otherSession;
    }

    public final Map<String, SessionNode> getSessions() {
        return this.sessions;
    }

    public int hashCode() {
        return this.otherSession.hashCode() + (this.sessions.hashCode() * 31);
    }

    public String toString() {
        return "GateTree(sessions=" + this.sessions + ", otherSession=" + this.otherSession + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
