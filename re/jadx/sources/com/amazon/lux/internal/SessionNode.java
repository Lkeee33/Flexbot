package com.amazon.lux.internal;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GateEngine.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0003J)\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0006HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0018"}, d2 = {"Lcom/amazon/lux/internal/SessionNode;", "", "enabled", "", "events", "", "", "Lcom/amazon/lux/internal/EventNode;", "<init>", "(ZLjava/util/Map;)V", "getEnabled", "()Z", "setEnabled", "(Z)V", "getEvents", "()Ljava/util/Map;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "LuxAndroidMobileAnalytics_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SessionNode {
    private boolean enabled;
    private final Map<String, EventNode> events;

    /* JADX WARN: Multi-variable type inference failed */
    public SessionNode() {
        this(false, null, 3, 0 == true ? 1 : 0);
    }

    public SessionNode(boolean z2, Map<String, EventNode> events) {
        Intrinsics.checkNotNullParameter(events, "events");
        this.enabled = z2;
        this.events = events;
    }

    public /* synthetic */ SessionNode(boolean z2, Map map, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? true : z2, (i2 & 2) != 0 ? new LinkedHashMap() : map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SessionNode copy$default(SessionNode sessionNode, boolean z2, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = sessionNode.enabled;
        }
        if ((i2 & 2) != 0) {
            map = sessionNode.events;
        }
        return sessionNode.copy(z2, map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    public final Map<String, EventNode> component2() {
        return this.events;
    }

    public final SessionNode copy(boolean enabled, Map<String, EventNode> events) {
        Intrinsics.checkNotNullParameter(events, "events");
        return new SessionNode(enabled, events);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SessionNode)) {
            return false;
        }
        SessionNode sessionNode = (SessionNode) other;
        return this.enabled == sessionNode.enabled && Intrinsics.areEqual(this.events, sessionNode.events);
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final Map<String, EventNode> getEvents() {
        return this.events;
    }

    public int hashCode() {
        return this.events.hashCode() + (Boolean.hashCode(this.enabled) * 31);
    }

    public final void setEnabled(boolean z2) {
        this.enabled = z2;
    }

    public String toString() {
        return "SessionNode(enabled=" + this.enabled + ", events=" + this.events + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
