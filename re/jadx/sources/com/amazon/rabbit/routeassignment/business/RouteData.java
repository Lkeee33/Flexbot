package com.amazon.rabbit.routeassignment.business;

import a.c$$ExternalSyntheticOutline0;
import androidx.camera.view.PendingValue$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RouteData.kt */
/* JADX INFO: loaded from: classes17.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bB\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/routeassignment/business/RouteData;", "", "routeId", "", "routeCode", "routeLength", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;J)V", "(Ljava/lang/String;J)V", "getRouteId", "()Ljava/lang/String;", "getRouteCode", "getRouteLength", "()J", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RouteData {
    public static final int $stable = 0;
    private final String routeCode;
    private final String routeId;
    private final long routeLength;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RouteData(String routeId, long j2) {
        this(routeId, routeId, j2);
        Intrinsics.checkNotNullParameter(routeId, "routeId");
    }

    public RouteData(String routeId, String routeCode, long j2) {
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(routeCode, "routeCode");
        this.routeId = routeId;
        this.routeCode = routeCode;
        this.routeLength = j2;
    }

    public static /* synthetic */ RouteData copy$default(RouteData routeData, String str, String str2, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = routeData.routeId;
        }
        if ((i2 & 2) != 0) {
            str2 = routeData.routeCode;
        }
        if ((i2 & 4) != 0) {
            j2 = routeData.routeLength;
        }
        return routeData.copy(str, str2, j2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRouteId() {
        return this.routeId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRouteCode() {
        return this.routeCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getRouteLength() {
        return this.routeLength;
    }

    public final RouteData copy(String routeId, String routeCode, long routeLength) {
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(routeCode, "routeCode");
        return new RouteData(routeId, routeCode, routeLength);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RouteData)) {
            return false;
        }
        RouteData routeData = (RouteData) other;
        return Intrinsics.areEqual(this.routeId, routeData.routeId) && Intrinsics.areEqual(this.routeCode, routeData.routeCode) && this.routeLength == routeData.routeLength;
    }

    public final String getRouteCode() {
        return this.routeCode;
    }

    public final String getRouteId() {
        return this.routeId;
    }

    public final long getRouteLength() {
        return this.routeLength;
    }

    public int hashCode() {
        return Long.hashCode(this.routeLength) + c$$ExternalSyntheticOutline0.m(this.routeId.hashCode() * 31, 31, this.routeCode);
    }

    public String toString() {
        return PendingValue$$ExternalSyntheticOutline0.m(this.routeLength, CrashDetailKeys.CLOSED_PARENTHESIS, MetricSchema$$ExternalSyntheticOutline2.m("RouteData(routeId=", this.routeId, ", routeCode=", this.routeCode, ", routeLength="));
    }
}
