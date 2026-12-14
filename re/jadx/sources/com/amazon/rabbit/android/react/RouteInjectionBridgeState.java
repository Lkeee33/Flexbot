package com.amazon.rabbit.android.react;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt$$ExternalSyntheticOutline1;

/* JADX INFO: compiled from: RouteInjectionBridgeState.kt */
/* JADX INFO: loaded from: classes10.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0001(BM\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0011J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u0018Jb\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010\"J\u0014\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010&\u001a\u00020\u000bHÖ\u0081\u0004J\n\u0010'\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0013\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018¨\u0006)"}, d2 = {"Lcom/amazon/rabbit/android/react/RouteInjectionBridgeState;", "", "injectionStatus", "", "windowStartMillis", "", "windowEndMillis", "injectStateToken", "windowText", "durationText", "newStopsCount", "", "<init>", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getInjectionStatus", "()Ljava/lang/String;", "getWindowStartMillis", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getWindowEndMillis", "getInjectStateToken", "getWindowText", "getDurationText", "getNewStopsCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/amazon/rabbit/android/react/RouteInjectionBridgeState;", "equals", "", "other", "hashCode", "toString", "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RouteInjectionBridgeState {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final RouteInjectionBridgeState NONE = new RouteInjectionBridgeState(null, null, null, null, null, null, null);
    private final String durationText;
    private final String injectStateToken;
    private final String injectionStatus;
    private final Integer newStopsCount;
    private final Long windowEndMillis;
    private final Long windowStartMillis;
    private final String windowText;

    /* JADX INFO: compiled from: RouteInjectionBridgeState.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/react/RouteInjectionBridgeState$Companion;", "", "<init>", "()V", "NONE", "Lcom/amazon/rabbit/android/react/RouteInjectionBridgeState;", "getNONE", "()Lcom/amazon/rabbit/android/react/RouteInjectionBridgeState;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final RouteInjectionBridgeState getNONE() {
            return RouteInjectionBridgeState.NONE;
        }
    }

    public RouteInjectionBridgeState(String str, Long l2, Long l3, String str2, String str3, String str4, Integer num) {
        this.injectionStatus = str;
        this.windowStartMillis = l2;
        this.windowEndMillis = l3;
        this.injectStateToken = str2;
        this.windowText = str3;
        this.durationText = str4;
        this.newStopsCount = num;
    }

    public static /* synthetic */ RouteInjectionBridgeState copy$default(RouteInjectionBridgeState routeInjectionBridgeState, String str, Long l2, Long l3, String str2, String str3, String str4, Integer num, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = routeInjectionBridgeState.injectionStatus;
        }
        if ((i2 & 2) != 0) {
            l2 = routeInjectionBridgeState.windowStartMillis;
        }
        if ((i2 & 4) != 0) {
            l3 = routeInjectionBridgeState.windowEndMillis;
        }
        if ((i2 & 8) != 0) {
            str2 = routeInjectionBridgeState.injectStateToken;
        }
        if ((i2 & 16) != 0) {
            str3 = routeInjectionBridgeState.windowText;
        }
        if ((i2 & 32) != 0) {
            str4 = routeInjectionBridgeState.durationText;
        }
        if ((i2 & 64) != 0) {
            num = routeInjectionBridgeState.newStopsCount;
        }
        String str5 = str4;
        Integer num2 = num;
        String str6 = str3;
        Long l4 = l3;
        return routeInjectionBridgeState.copy(str, l2, l4, str2, str6, str5, num2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getInjectionStatus() {
        return this.injectionStatus;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getWindowStartMillis() {
        return this.windowStartMillis;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getWindowEndMillis() {
        return this.windowEndMillis;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getInjectStateToken() {
        return this.injectStateToken;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getWindowText() {
        return this.windowText;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDurationText() {
        return this.durationText;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getNewStopsCount() {
        return this.newStopsCount;
    }

    public final RouteInjectionBridgeState copy(String injectionStatus, Long windowStartMillis, Long windowEndMillis, String injectStateToken, String windowText, String durationText, Integer newStopsCount) {
        return new RouteInjectionBridgeState(injectionStatus, windowStartMillis, windowEndMillis, injectStateToken, windowText, durationText, newStopsCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RouteInjectionBridgeState)) {
            return false;
        }
        RouteInjectionBridgeState routeInjectionBridgeState = (RouteInjectionBridgeState) other;
        return Intrinsics.areEqual(this.injectionStatus, routeInjectionBridgeState.injectionStatus) && Intrinsics.areEqual(this.windowStartMillis, routeInjectionBridgeState.windowStartMillis) && Intrinsics.areEqual(this.windowEndMillis, routeInjectionBridgeState.windowEndMillis) && Intrinsics.areEqual(this.injectStateToken, routeInjectionBridgeState.injectStateToken) && Intrinsics.areEqual(this.windowText, routeInjectionBridgeState.windowText) && Intrinsics.areEqual(this.durationText, routeInjectionBridgeState.durationText) && Intrinsics.areEqual(this.newStopsCount, routeInjectionBridgeState.newStopsCount);
    }

    public final String getDurationText() {
        return this.durationText;
    }

    public final String getInjectStateToken() {
        return this.injectStateToken;
    }

    public final String getInjectionStatus() {
        return this.injectionStatus;
    }

    public final Integer getNewStopsCount() {
        return this.newStopsCount;
    }

    public final Long getWindowEndMillis() {
        return this.windowEndMillis;
    }

    public final Long getWindowStartMillis() {
        return this.windowStartMillis;
    }

    public final String getWindowText() {
        return this.windowText;
    }

    public int hashCode() {
        String str = this.injectionStatus;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l2 = this.windowStartMillis;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.windowEndMillis;
        int iHashCode3 = (iHashCode2 + (l3 == null ? 0 : l3.hashCode())) * 31;
        String str2 = this.injectStateToken;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.windowText;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.durationText;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.newStopsCount;
        return iHashCode6 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        String str = this.injectionStatus;
        Long l2 = this.windowStartMillis;
        Long l3 = this.windowEndMillis;
        String str2 = this.injectStateToken;
        String str3 = this.windowText;
        String str4 = this.durationText;
        Integer num = this.newStopsCount;
        StringBuilder sb = new StringBuilder("RouteInjectionBridgeState(injectionStatus=");
        sb.append(str);
        sb.append(", windowStartMillis=");
        sb.append(l2);
        sb.append(", windowEndMillis=");
        StringsKt__StringsKt$$ExternalSyntheticOutline1.m(sb, l3, ", injectStateToken=", str2, ", windowText=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str3, ", durationText=", str4, ", newStopsCount=");
        return Transition$$ExternalSyntheticLambda2.m(sb, num, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
