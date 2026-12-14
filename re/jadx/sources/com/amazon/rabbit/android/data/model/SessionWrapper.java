package com.amazon.rabbit.android.data.model;

import androidx.collection.DoubleList$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.tsms.ExternalSessionConfigurationEnum;
import com.amazon.rabbit.tsms.RouteAssignmentTask;
import com.amazon.rabbit.tsms.Session;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SessionWrapper.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\tHÆ\u0003J7\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/android/data/model/SessionWrapper;", "", "session", "Lcom/amazon/rabbit/tsms/Session;", "configuration", "", "Lcom/amazon/rabbit/tsms/ExternalSessionConfigurationEnum;", "", "routeAssignmentTask", "Lcom/amazon/rabbit/tsms/RouteAssignmentTask;", "<init>", "(Lcom/amazon/rabbit/tsms/Session;Ljava/util/Map;Lcom/amazon/rabbit/tsms/RouteAssignmentTask;)V", "getSession", "()Lcom/amazon/rabbit/tsms/Session;", "getConfiguration", "()Ljava/util/Map;", "getRouteAssignmentTask", "()Lcom/amazon/rabbit/tsms/RouteAssignmentTask;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SessionWrapper {
    public static final int $stable = 8;
    private final Map<ExternalSessionConfigurationEnum, Boolean> configuration;
    private final RouteAssignmentTask routeAssignmentTask;
    private final Session session;

    public SessionWrapper(Session session, Map<ExternalSessionConfigurationEnum, Boolean> configuration, RouteAssignmentTask routeAssignmentTask) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        this.session = session;
        this.configuration = configuration;
        this.routeAssignmentTask = routeAssignmentTask;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SessionWrapper copy$default(SessionWrapper sessionWrapper, Session session, Map map, RouteAssignmentTask routeAssignmentTask, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            session = sessionWrapper.session;
        }
        if ((i2 & 2) != 0) {
            map = sessionWrapper.configuration;
        }
        if ((i2 & 4) != 0) {
            routeAssignmentTask = sessionWrapper.routeAssignmentTask;
        }
        return sessionWrapper.copy(session, map, routeAssignmentTask);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Session getSession() {
        return this.session;
    }

    public final Map<ExternalSessionConfigurationEnum, Boolean> component2() {
        return this.configuration;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final RouteAssignmentTask getRouteAssignmentTask() {
        return this.routeAssignmentTask;
    }

    public final SessionWrapper copy(Session session, Map<ExternalSessionConfigurationEnum, Boolean> configuration, RouteAssignmentTask routeAssignmentTask) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        return new SessionWrapper(session, configuration, routeAssignmentTask);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SessionWrapper)) {
            return false;
        }
        SessionWrapper sessionWrapper = (SessionWrapper) other;
        return Intrinsics.areEqual(this.session, sessionWrapper.session) && Intrinsics.areEqual(this.configuration, sessionWrapper.configuration) && Intrinsics.areEqual(this.routeAssignmentTask, sessionWrapper.routeAssignmentTask);
    }

    public final Map<ExternalSessionConfigurationEnum, Boolean> getConfiguration() {
        return this.configuration;
    }

    public final RouteAssignmentTask getRouteAssignmentTask() {
        return this.routeAssignmentTask;
    }

    public final Session getSession() {
        return this.session;
    }

    public int hashCode() {
        Session session = this.session;
        int iM = DoubleList$$ExternalSyntheticOutline0.m(this.configuration, (session == null ? 0 : session.hashCode()) * 31, 31);
        RouteAssignmentTask routeAssignmentTask = this.routeAssignmentTask;
        return iM + (routeAssignmentTask != null ? routeAssignmentTask.hashCode() : 0);
    }

    public String toString() {
        return "SessionWrapper(session=" + this.session + ", configuration=" + this.configuration + ", routeAssignmentTask=" + this.routeAssignmentTask + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
