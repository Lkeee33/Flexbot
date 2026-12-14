package com.amazon.geo.routingv2;

import androidx.media3.muxer.ByteBufferAllocator$$ExternalSyntheticLambda0;
import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline0;
import com.amazon.geo.mapsv2.util.PlatformExtensionsKt;
import com.amazon.geo.routingv2.ui.utils.GtExtensionsKt;
import com.amazon.geo.routingv2.ui.utils.UnitUtil;
import com.amazon.majixplatform.log.MLog;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.unsigned.UArraysKt___UArraysJvmKt$$ExternalSyntheticOutline2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: NavigationBannerState.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b!\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\u0010\u0010'\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0019JB\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010)J\u0014\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010-\u001a\u00020\tHÖ\u0081\u0004J\n\u0010.\u001a\u00020\u0003HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013R\u001e\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001d\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\rR\u0011\u0010\u001f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\rR\u0011\u0010!\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\r¨\u0006/"}, d2 = {"Lcom/amazon/geo/routingv2/NavigationBannerState;", "", "instructionText", "", "distanceRemaining", "", "tripRemainingTime", "currentManeuverDistanceRemaining", "currentManeuverImageId", "", "<init>", "(Ljava/lang/String;DDDLjava/lang/Integer;)V", "getInstructionText", "()Ljava/lang/String;", "setInstructionText", "(Ljava/lang/String;)V", "getDistanceRemaining", "()D", "setDistanceRemaining", "(D)V", "getTripRemainingTime", "setTripRemainingTime", "getCurrentManeuverDistanceRemaining", "setCurrentManeuverDistanceRemaining", "getCurrentManeuverImageId", "()Ljava/lang/Integer;", "setCurrentManeuverImageId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "localizedDistanceRemaining", "getLocalizedDistanceRemaining", "localizedManeuverDistanceRemaining", "getLocalizedManeuverDistanceRemaining", "timeString", "getTimeString", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;DDDLjava/lang/Integer;)Lcom/amazon/geo/routingv2/NavigationBannerState;", "equals", "", "other", "hashCode", "toString", "GranTorino_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class NavigationBannerState {
    private double currentManeuverDistanceRemaining;
    private Integer currentManeuverImageId;
    private double distanceRemaining;
    private String instructionText;
    private final String localizedDistanceRemaining;
    private final String localizedManeuverDistanceRemaining;
    private final String timeString;
    private double tripRemainingTime;

    public NavigationBannerState(String instructionText, double d2, double d3, double d4, Integer num) {
        String localizedDistanceString;
        Intrinsics.checkNotNullParameter(instructionText, "instructionText");
        this.instructionText = instructionText;
        this.distanceRemaining = d2;
        this.tripRemainingTime = d3;
        this.currentManeuverDistanceRemaining = d4;
        this.currentManeuverImageId = num;
        boolean zIsNaN = Double.isNaN(d2);
        String localizedDistanceString2 = "";
        if (zIsNaN) {
            MLog.e$default(MLog.INSTANCE, PlatformExtensionsKt.getLOG_TAG(this), "distanceRemaining is not a number", null, null, 12, null);
            localizedDistanceString = "";
        } else {
            localizedDistanceString = UnitUtil.INSTANCE.getLocalizedDistanceString(this.distanceRemaining);
        }
        this.localizedDistanceRemaining = localizedDistanceString;
        if (Double.isNaN(this.currentManeuverDistanceRemaining)) {
            MLog.e$default(MLog.INSTANCE, PlatformExtensionsKt.getLOG_TAG(this), "currentManeuverDistanceRemaining is not a number", null, null, 12, null);
        } else {
            localizedDistanceString2 = UnitUtil.INSTANCE.getLocalizedDistanceString(this.currentManeuverDistanceRemaining);
        }
        this.localizedManeuverDistanceRemaining = localizedDistanceString2;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        this.timeString = UArraysKt___UArraysJvmKt$$ExternalSyntheticOutline2.m(new Object[]{GtExtensionsKt.secondsToTimeString(this.tripRemainingTime)}, 1, Locale.getDefault(), "%s ETA", "format(...)");
    }

    public /* synthetic */ NavigationBannerState(String str, double d2, double d3, double d4, Integer num, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, d2, d3, d4, (i2 & 16) != 0 ? null : num);
    }

    public static /* synthetic */ NavigationBannerState copy$default(NavigationBannerState navigationBannerState, String str, double d2, double d3, double d4, Integer num, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = navigationBannerState.instructionText;
        }
        if ((i2 & 2) != 0) {
            d2 = navigationBannerState.distanceRemaining;
        }
        if ((i2 & 4) != 0) {
            d3 = navigationBannerState.tripRemainingTime;
        }
        if ((i2 & 8) != 0) {
            d4 = navigationBannerState.currentManeuverDistanceRemaining;
        }
        if ((i2 & 16) != 0) {
            num = navigationBannerState.currentManeuverImageId;
        }
        Integer num2 = num;
        double d5 = d4;
        return navigationBannerState.copy(str, d2, d3, d5, num2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getInstructionText() {
        return this.instructionText;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getDistanceRemaining() {
        return this.distanceRemaining;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getTripRemainingTime() {
        return this.tripRemainingTime;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getCurrentManeuverDistanceRemaining() {
        return this.currentManeuverDistanceRemaining;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getCurrentManeuverImageId() {
        return this.currentManeuverImageId;
    }

    public final NavigationBannerState copy(String instructionText, double distanceRemaining, double tripRemainingTime, double currentManeuverDistanceRemaining, Integer currentManeuverImageId) {
        Intrinsics.checkNotNullParameter(instructionText, "instructionText");
        return new NavigationBannerState(instructionText, distanceRemaining, tripRemainingTime, currentManeuverDistanceRemaining, currentManeuverImageId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NavigationBannerState)) {
            return false;
        }
        NavigationBannerState navigationBannerState = (NavigationBannerState) other;
        return Intrinsics.areEqual(this.instructionText, navigationBannerState.instructionText) && Double.compare(this.distanceRemaining, navigationBannerState.distanceRemaining) == 0 && Double.compare(this.tripRemainingTime, navigationBannerState.tripRemainingTime) == 0 && Double.compare(this.currentManeuverDistanceRemaining, navigationBannerState.currentManeuverDistanceRemaining) == 0 && Intrinsics.areEqual(this.currentManeuverImageId, navigationBannerState.currentManeuverImageId);
    }

    public final double getCurrentManeuverDistanceRemaining() {
        return this.currentManeuverDistanceRemaining;
    }

    public final Integer getCurrentManeuverImageId() {
        return this.currentManeuverImageId;
    }

    public final double getDistanceRemaining() {
        return this.distanceRemaining;
    }

    public final String getInstructionText() {
        return this.instructionText;
    }

    public final String getLocalizedDistanceRemaining() {
        return this.localizedDistanceRemaining;
    }

    public final String getLocalizedManeuverDistanceRemaining() {
        return this.localizedManeuverDistanceRemaining;
    }

    public final String getTimeString() {
        return this.timeString;
    }

    public final double getTripRemainingTime() {
        return this.tripRemainingTime;
    }

    public int hashCode() {
        int iM = ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.currentManeuverDistanceRemaining, ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.tripRemainingTime, ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.distanceRemaining, this.instructionText.hashCode() * 31, 31), 31), 31);
        Integer num = this.currentManeuverImageId;
        return iM + (num == null ? 0 : num.hashCode());
    }

    public final void setCurrentManeuverDistanceRemaining(double d2) {
        this.currentManeuverDistanceRemaining = d2;
    }

    public final void setCurrentManeuverImageId(Integer num) {
        this.currentManeuverImageId = num;
    }

    public final void setDistanceRemaining(double d2) {
        this.distanceRemaining = d2;
    }

    public final void setInstructionText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.instructionText = str;
    }

    public final void setTripRemainingTime(double d2) {
        this.tripRemainingTime = d2;
    }

    public String toString() {
        String str = this.instructionText;
        double d2 = this.distanceRemaining;
        double d3 = this.tripRemainingTime;
        double d4 = this.currentManeuverDistanceRemaining;
        Integer num = this.currentManeuverImageId;
        StringBuilder sb = new StringBuilder("NavigationBannerState(instructionText=");
        sb.append(str);
        sb.append(", distanceRemaining=");
        sb.append(d2);
        FtsTableInfo$$ExternalSyntheticOutline0.m(d3, ", tripRemainingTime=", ", currentManeuverDistanceRemaining=", sb);
        sb.append(d4);
        sb.append(", currentManeuverImageId=");
        sb.append(num);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
