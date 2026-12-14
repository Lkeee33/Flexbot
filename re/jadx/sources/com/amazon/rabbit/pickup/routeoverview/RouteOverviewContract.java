package com.amazon.rabbit.pickup.routeoverview;

import a.J$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RouteOverviewContract.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003J1\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020 HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006!"}, d2 = {"Lcom/amazon/rabbit/pickup/routeoverview/RouteOverviewContract;", "", "routeOverview", "Lcom/amazon/rabbit/pickup/routeoverview/RouteOverview;", "routeOverviewStyle", "Lcom/amazon/rabbit/pickup/routeoverview/RouteOverviewStyle;", "routeIsCancellable", "", "tipsDisplayStyle", "Lcom/amazon/rabbit/pickup/routeoverview/RouteOverviewTipsDisplayStyle;", "<init>", "(Lcom/amazon/rabbit/pickup/routeoverview/RouteOverview;Lcom/amazon/rabbit/pickup/routeoverview/RouteOverviewStyle;ZLcom/amazon/rabbit/pickup/routeoverview/RouteOverviewTipsDisplayStyle;)V", "getRouteOverview", "()Lcom/amazon/rabbit/pickup/routeoverview/RouteOverview;", "getRouteOverviewStyle", "()Lcom/amazon/rabbit/pickup/routeoverview/RouteOverviewStyle;", "getRouteIsCancellable", "()Z", "getTipsDisplayStyle", "()Lcom/amazon/rabbit/pickup/routeoverview/RouteOverviewTipsDisplayStyle;", "setTipsDisplayStyle", "(Lcom/amazon/rabbit/pickup/routeoverview/RouteOverviewTipsDisplayStyle;)V", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RouteOverviewContract {
    private final boolean routeIsCancellable;
    private final RouteOverview routeOverview;
    private final RouteOverviewStyle routeOverviewStyle;
    private RouteOverviewTipsDisplayStyle tipsDisplayStyle;

    public RouteOverviewContract(RouteOverview routeOverview, RouteOverviewStyle routeOverviewStyle, boolean z2, RouteOverviewTipsDisplayStyle tipsDisplayStyle) {
        Intrinsics.checkNotNullParameter(routeOverview, "routeOverview");
        Intrinsics.checkNotNullParameter(routeOverviewStyle, "routeOverviewStyle");
        Intrinsics.checkNotNullParameter(tipsDisplayStyle, "tipsDisplayStyle");
        this.routeOverview = routeOverview;
        this.routeOverviewStyle = routeOverviewStyle;
        this.routeIsCancellable = z2;
        this.tipsDisplayStyle = tipsDisplayStyle;
    }

    public /* synthetic */ RouteOverviewContract(RouteOverview routeOverview, RouteOverviewStyle routeOverviewStyle, boolean z2, RouteOverviewTipsDisplayStyle routeOverviewTipsDisplayStyle, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(routeOverview, routeOverviewStyle, z2, (i2 & 8) != 0 ? RouteOverviewTipsDisplayStyle.FALLBACK_TO_ESTIMATES : routeOverviewTipsDisplayStyle);
    }

    public static /* synthetic */ RouteOverviewContract copy$default(RouteOverviewContract routeOverviewContract, RouteOverview routeOverview, RouteOverviewStyle routeOverviewStyle, boolean z2, RouteOverviewTipsDisplayStyle routeOverviewTipsDisplayStyle, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            routeOverview = routeOverviewContract.routeOverview;
        }
        if ((i2 & 2) != 0) {
            routeOverviewStyle = routeOverviewContract.routeOverviewStyle;
        }
        if ((i2 & 4) != 0) {
            z2 = routeOverviewContract.routeIsCancellable;
        }
        if ((i2 & 8) != 0) {
            routeOverviewTipsDisplayStyle = routeOverviewContract.tipsDisplayStyle;
        }
        return routeOverviewContract.copy(routeOverview, routeOverviewStyle, z2, routeOverviewTipsDisplayStyle);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RouteOverview getRouteOverview() {
        return this.routeOverview;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final RouteOverviewStyle getRouteOverviewStyle() {
        return this.routeOverviewStyle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getRouteIsCancellable() {
        return this.routeIsCancellable;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final RouteOverviewTipsDisplayStyle getTipsDisplayStyle() {
        return this.tipsDisplayStyle;
    }

    public final RouteOverviewContract copy(RouteOverview routeOverview, RouteOverviewStyle routeOverviewStyle, boolean routeIsCancellable, RouteOverviewTipsDisplayStyle tipsDisplayStyle) {
        Intrinsics.checkNotNullParameter(routeOverview, "routeOverview");
        Intrinsics.checkNotNullParameter(routeOverviewStyle, "routeOverviewStyle");
        Intrinsics.checkNotNullParameter(tipsDisplayStyle, "tipsDisplayStyle");
        return new RouteOverviewContract(routeOverview, routeOverviewStyle, routeIsCancellable, tipsDisplayStyle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RouteOverviewContract)) {
            return false;
        }
        RouteOverviewContract routeOverviewContract = (RouteOverviewContract) other;
        return Intrinsics.areEqual(this.routeOverview, routeOverviewContract.routeOverview) && this.routeOverviewStyle == routeOverviewContract.routeOverviewStyle && this.routeIsCancellable == routeOverviewContract.routeIsCancellable && this.tipsDisplayStyle == routeOverviewContract.tipsDisplayStyle;
    }

    public final boolean getRouteIsCancellable() {
        return this.routeIsCancellable;
    }

    public final RouteOverview getRouteOverview() {
        return this.routeOverview;
    }

    public final RouteOverviewStyle getRouteOverviewStyle() {
        return this.routeOverviewStyle;
    }

    public final RouteOverviewTipsDisplayStyle getTipsDisplayStyle() {
        return this.tipsDisplayStyle;
    }

    public int hashCode() {
        return this.tipsDisplayStyle.hashCode() + J$$ExternalSyntheticOutline0.m((this.routeOverviewStyle.hashCode() + (this.routeOverview.hashCode() * 31)) * 31, 31, this.routeIsCancellable);
    }

    public final void setTipsDisplayStyle(RouteOverviewTipsDisplayStyle routeOverviewTipsDisplayStyle) {
        Intrinsics.checkNotNullParameter(routeOverviewTipsDisplayStyle, "<set-?>");
        this.tipsDisplayStyle = routeOverviewTipsDisplayStyle;
    }

    public String toString() {
        return "RouteOverviewContract(routeOverview=" + this.routeOverview + ", routeOverviewStyle=" + this.routeOverviewStyle + ", routeIsCancellable=" + this.routeIsCancellable + ", tipsDisplayStyle=" + this.tipsDisplayStyle + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
