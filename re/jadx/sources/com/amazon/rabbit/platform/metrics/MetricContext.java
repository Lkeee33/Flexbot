package com.amazon.rabbit.platform.metrics;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.platform.scope.Scope;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EventScope.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/platform/metrics/MetricContext;", "", "launchId", "", "stateName", "scope", "Lcom/amazon/rabbit/platform/scope/Scope;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/platform/scope/Scope;)V", "getLaunchId", "()Ljava/lang/String;", "getStateName", "getScope", "()Lcom/amazon/rabbit/platform/scope/Scope;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitPlatformIntegration-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MetricContext {
    private final String launchId;
    private final Scope scope;
    private final String stateName;

    public MetricContext(String launchId, String str, Scope scope) {
        Intrinsics.checkNotNullParameter(launchId, "launchId");
        this.launchId = launchId;
        this.stateName = str;
        this.scope = scope;
    }

    public /* synthetic */ MetricContext(String str, String str2, Scope scope, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : scope);
    }

    public static /* synthetic */ MetricContext copy$default(MetricContext metricContext, String str, String str2, Scope scope, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = metricContext.launchId;
        }
        if ((i2 & 2) != 0) {
            str2 = metricContext.stateName;
        }
        if ((i2 & 4) != 0) {
            scope = metricContext.scope;
        }
        return metricContext.copy(str, str2, scope);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLaunchId() {
        return this.launchId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStateName() {
        return this.stateName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Scope getScope() {
        return this.scope;
    }

    public final MetricContext copy(String launchId, String stateName, Scope scope) {
        Intrinsics.checkNotNullParameter(launchId, "launchId");
        return new MetricContext(launchId, stateName, scope);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MetricContext)) {
            return false;
        }
        MetricContext metricContext = (MetricContext) other;
        return Intrinsics.areEqual(this.launchId, metricContext.launchId) && Intrinsics.areEqual(this.stateName, metricContext.stateName) && Intrinsics.areEqual(this.scope, metricContext.scope);
    }

    public final String getLaunchId() {
        return this.launchId;
    }

    public final Scope getScope() {
        return this.scope;
    }

    public final String getStateName() {
        return this.stateName;
    }

    public int hashCode() {
        int iHashCode = this.launchId.hashCode() * 31;
        String str = this.stateName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Scope scope = this.scope;
        return iHashCode2 + (scope != null ? scope.hashCode() : 0);
    }

    public String toString() {
        String str = this.launchId;
        String str2 = this.stateName;
        Scope scope = this.scope;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("MetricContext(launchId=", str, ", stateName=", str2, ", scope=");
        sbM.append(scope);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
