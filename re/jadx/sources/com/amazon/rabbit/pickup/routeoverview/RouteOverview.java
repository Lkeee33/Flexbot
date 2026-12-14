package com.amazon.rabbit.pickup.routeoverview;

import a.B$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline1;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.material.icons.automirrored.filled.ExitToAppKt$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.parser.CLElement$$ExternalSyntheticOutline0;
import androidx.media3.muxer.ByteBufferAllocator$$ExternalSyntheticLambda0;
import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.data.stops.MagicStopsDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.pickup.data.Stop;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.cms.CCMParameters$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: RouteOverviewContract.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b)\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u008f\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u0006\u0012\u0006\u0010\u0010\u001a\u00020\u0006\u0012\u0006\u0010\u0011\u001a\u00020\f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0013\u001a\u00020\f\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0006HÆ\u0003J\t\u00101\u001a\u00020\u0006HÆ\u0003J\u000f\u00102\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\t\u00103\u001a\u00020\fHÆ\u0003J\t\u00104\u001a\u00020\fHÆ\u0003J\t\u00105\u001a\u00020\fHÆ\u0003J\t\u00106\u001a\u00020\u0006HÆ\u0003J\t\u00107\u001a\u00020\u0006HÆ\u0003J\t\u00108\u001a\u00020\fHÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010:\u001a\u00020\fHÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\t\u0010<\u001a\u00020\u0017HÆ\u0003J©\u0001\u0010=\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u00062\b\b\u0002\u0010\u0010\u001a\u00020\u00062\b\b\u0002\u0010\u0011\u001a\u00020\f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0013\u001a\u00020\f2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u0017HÆ\u0001J\u0014\u0010>\u001a\u00020\u00172\b\u0010?\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010@\u001a\u00020AHÖ\u0081\u0004J\n\u0010B\u001a\u00020\u0006HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b$\u0010#R\u0011\u0010\u000e\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b%\u0010#R\u0011\u0010\u000f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001eR\u0011\u0010\u0010\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001eR\u0011\u0010\u0011\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b(\u0010#R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001eR\u0011\u0010\u0013\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b*\u0010#R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010-¨\u0006C"}, d2 = {"Lcom/amazon/rabbit/pickup/routeoverview/RouteOverview;", "", "blockStart", "", "blockEnd", "stagingArea", "", "routeId", MagicStopsDaoConstants.TABLE_STOPS, "", "Lcom/amazon/rabbit/pickup/data/Stop;", "payAmount", "", "knownTips", "totalDistance", "currency", "distanceUnit", "totalWeight", "weightUnit", "estimatedTips", "accessibilityInfo", "Lcom/amazon/rabbit/pickup/routeoverview/StationAccessibilityInfo;", "isDeliveryAreaMatch", "", "<init>", "(JJLjava/lang/String;Ljava/lang/String;Ljava/util/List;DDDLjava/lang/String;Ljava/lang/String;DLjava/lang/String;DLcom/amazon/rabbit/pickup/routeoverview/StationAccessibilityInfo;Z)V", "getBlockStart", "()J", "getBlockEnd", "getStagingArea", "()Ljava/lang/String;", "getRouteId", "getStops", "()Ljava/util/List;", "getPayAmount", "()D", "getKnownTips", "getTotalDistance", "getCurrency", "getDistanceUnit", "getTotalWeight", "getWeightUnit", "getEstimatedTips", "getAccessibilityInfo", "()Lcom/amazon/rabbit/pickup/routeoverview/StationAccessibilityInfo;", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "equals", "other", "hashCode", "", "toString", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RouteOverview {
    private final StationAccessibilityInfo accessibilityInfo;
    private final long blockEnd;
    private final long blockStart;
    private final String currency;
    private final String distanceUnit;
    private final double estimatedTips;
    private final boolean isDeliveryAreaMatch;
    private final double knownTips;
    private final double payAmount;
    private final String routeId;
    private final String stagingArea;
    private final List<Stop> stops;
    private final double totalDistance;
    private final double totalWeight;
    private final String weightUnit;

    public RouteOverview(long j2, long j3, String stagingArea, String routeId, List<Stop> stops, double d2, double d3, double d4, String currency, String distanceUnit, double d5, String str, double d6, StationAccessibilityInfo stationAccessibilityInfo, boolean z2) {
        Intrinsics.checkNotNullParameter(stagingArea, "stagingArea");
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(stops, "stops");
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(distanceUnit, "distanceUnit");
        this.blockStart = j2;
        this.blockEnd = j3;
        this.stagingArea = stagingArea;
        this.routeId = routeId;
        this.stops = stops;
        this.payAmount = d2;
        this.knownTips = d3;
        this.totalDistance = d4;
        this.currency = currency;
        this.distanceUnit = distanceUnit;
        this.totalWeight = d5;
        this.weightUnit = str;
        this.estimatedTips = d6;
        this.accessibilityInfo = stationAccessibilityInfo;
        this.isDeliveryAreaMatch = z2;
    }

    public /* synthetic */ RouteOverview(long j2, long j3, String str, String str2, List list, double d2, double d3, double d4, String str3, String str4, double d5, String str5, double d6, StationAccessibilityInfo stationAccessibilityInfo, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j2, j3, str, str2, list, d2, d3, d4, str3, str4, d5, str5, (i2 & 4096) != 0 ? 0.0d : d6, (i2 & 8192) != 0 ? null : stationAccessibilityInfo, (i2 & 16384) != 0 ? false : z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getBlockStart() {
        return this.blockStart;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getDistanceUnit() {
        return this.distanceUnit;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final double getTotalWeight() {
        return this.totalWeight;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getWeightUnit() {
        return this.weightUnit;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final double getEstimatedTips() {
        return this.estimatedTips;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final StationAccessibilityInfo getAccessibilityInfo() {
        return this.accessibilityInfo;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getIsDeliveryAreaMatch() {
        return this.isDeliveryAreaMatch;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getBlockEnd() {
        return this.blockEnd;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStagingArea() {
        return this.stagingArea;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRouteId() {
        return this.routeId;
    }

    public final List<Stop> component5() {
        return this.stops;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final double getPayAmount() {
        return this.payAmount;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final double getKnownTips() {
        return this.knownTips;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final double getTotalDistance() {
        return this.totalDistance;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getCurrency() {
        return this.currency;
    }

    public final RouteOverview copy(long blockStart, long blockEnd, String stagingArea, String routeId, List<Stop> stops, double payAmount, double knownTips, double totalDistance, String currency, String distanceUnit, double totalWeight, String weightUnit, double estimatedTips, StationAccessibilityInfo accessibilityInfo, boolean isDeliveryAreaMatch) {
        Intrinsics.checkNotNullParameter(stagingArea, "stagingArea");
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(stops, "stops");
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(distanceUnit, "distanceUnit");
        return new RouteOverview(blockStart, blockEnd, stagingArea, routeId, stops, payAmount, knownTips, totalDistance, currency, distanceUnit, totalWeight, weightUnit, estimatedTips, accessibilityInfo, isDeliveryAreaMatch);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RouteOverview)) {
            return false;
        }
        RouteOverview routeOverview = (RouteOverview) other;
        return this.blockStart == routeOverview.blockStart && this.blockEnd == routeOverview.blockEnd && Intrinsics.areEqual(this.stagingArea, routeOverview.stagingArea) && Intrinsics.areEqual(this.routeId, routeOverview.routeId) && Intrinsics.areEqual(this.stops, routeOverview.stops) && Double.compare(this.payAmount, routeOverview.payAmount) == 0 && Double.compare(this.knownTips, routeOverview.knownTips) == 0 && Double.compare(this.totalDistance, routeOverview.totalDistance) == 0 && Intrinsics.areEqual(this.currency, routeOverview.currency) && Intrinsics.areEqual(this.distanceUnit, routeOverview.distanceUnit) && Double.compare(this.totalWeight, routeOverview.totalWeight) == 0 && Intrinsics.areEqual(this.weightUnit, routeOverview.weightUnit) && Double.compare(this.estimatedTips, routeOverview.estimatedTips) == 0 && Intrinsics.areEqual(this.accessibilityInfo, routeOverview.accessibilityInfo) && this.isDeliveryAreaMatch == routeOverview.isDeliveryAreaMatch;
    }

    public final StationAccessibilityInfo getAccessibilityInfo() {
        return this.accessibilityInfo;
    }

    public final long getBlockEnd() {
        return this.blockEnd;
    }

    public final long getBlockStart() {
        return this.blockStart;
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final String getDistanceUnit() {
        return this.distanceUnit;
    }

    public final double getEstimatedTips() {
        return this.estimatedTips;
    }

    public final double getKnownTips() {
        return this.knownTips;
    }

    public final double getPayAmount() {
        return this.payAmount;
    }

    public final String getRouteId() {
        return this.routeId;
    }

    public final String getStagingArea() {
        return this.stagingArea;
    }

    public final List<Stop> getStops() {
        return this.stops;
    }

    public final double getTotalDistance() {
        return this.totalDistance;
    }

    public final double getTotalWeight() {
        return this.totalWeight;
    }

    public final String getWeightUnit() {
        return this.weightUnit;
    }

    public int hashCode() {
        int iM = ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.totalWeight, c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.totalDistance, ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.knownTips, ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.payAmount, B$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(F$$ExternalSyntheticOutline1.m(Long.hashCode(this.blockStart) * 31, 31, this.blockEnd), 31, this.stagingArea), 31, this.routeId), 31, this.stops), 31), 31), 31), 31, this.currency), 31, this.distanceUnit), 31);
        String str = this.weightUnit;
        int iM2 = ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.estimatedTips, (iM + (str == null ? 0 : str.hashCode())) * 31, 31);
        StationAccessibilityInfo stationAccessibilityInfo = this.accessibilityInfo;
        return Boolean.hashCode(this.isDeliveryAreaMatch) + ((iM2 + (stationAccessibilityInfo != null ? stationAccessibilityInfo.hashCode() : 0)) * 31);
    }

    public final boolean isDeliveryAreaMatch() {
        return this.isDeliveryAreaMatch;
    }

    public String toString() {
        long j2 = this.blockStart;
        long j3 = this.blockEnd;
        String str = this.stagingArea;
        String str2 = this.routeId;
        List<Stop> list = this.stops;
        double d2 = this.payAmount;
        double d3 = this.knownTips;
        double d4 = this.totalDistance;
        String str3 = this.currency;
        String str4 = this.distanceUnit;
        double d5 = this.totalWeight;
        String str5 = this.weightUnit;
        double d6 = this.estimatedTips;
        StationAccessibilityInfo stationAccessibilityInfo = this.accessibilityInfo;
        boolean z2 = this.isDeliveryAreaMatch;
        StringBuilder sbM = CCMParameters$$ExternalSyntheticOutline0.m(j2, "RouteOverview(blockStart=", ", blockEnd=");
        CLElement$$ExternalSyntheticOutline0.m(j3, ", stagingArea=", str, sbM);
        sbM.append(", routeId=");
        sbM.append(str2);
        sbM.append(", stops=");
        sbM.append(list);
        FtsTableInfo$$ExternalSyntheticOutline0.m(d2, ", payAmount=", ", knownTips=", sbM);
        sbM.append(d3);
        FtsTableInfo$$ExternalSyntheticOutline0.m(d4, ", totalDistance=", ", currency=", sbM);
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", distanceUnit=", str4, ", totalWeight=");
        ExitToAppKt$$ExternalSyntheticOutline0.m(d5, ", weightUnit=", str5, sbM);
        FtsTableInfo$$ExternalSyntheticOutline0.m(d6, ", estimatedTips=", ", accessibilityInfo=", sbM);
        sbM.append(stationAccessibilityInfo);
        sbM.append(", isDeliveryAreaMatch=");
        sbM.append(z2);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
