package com.amazon.flex.scheduling.map.models;

import a.B$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.muxer.ByteBufferAllocator$$ExternalSyntheticLambda0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.honeywell.aidc.BarcodeReader;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SchedulingMapReachRing.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\nHÆ\u0003JA\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0014\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020 HÖ\u0081\u0004J\n\u0010!\u001a\u00020\nHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/amazon/flex/scheduling/map/models/SchedulingMapReachRing;", "", BarcodeReader.IMAGER_SAMPLE_METHOD_CENTER, "Lcom/amazon/flex/scheduling/map/models/SchedulingMapPoint;", "radiusMeters", "", "outline", "", "labelPoint", "labelText", "", "<init>", "(Lcom/amazon/flex/scheduling/map/models/SchedulingMapPoint;DLjava/util/List;Lcom/amazon/flex/scheduling/map/models/SchedulingMapPoint;Ljava/lang/String;)V", "getCenter", "()Lcom/amazon/flex/scheduling/map/models/SchedulingMapPoint;", "getRadiusMeters", "()D", "getOutline", "()Ljava/util/List;", "getLabelPoint", "getLabelText", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SchedulingMapReachRing {
    public static final int $stable = 8;
    private final SchedulingMapPoint center;
    private final SchedulingMapPoint labelPoint;
    private final String labelText;
    private final List<SchedulingMapPoint> outline;
    private final double radiusMeters;

    public SchedulingMapReachRing(SchedulingMapPoint center, double d2, List<SchedulingMapPoint> outline, SchedulingMapPoint labelPoint, String labelText) {
        Intrinsics.checkNotNullParameter(center, "center");
        Intrinsics.checkNotNullParameter(outline, "outline");
        Intrinsics.checkNotNullParameter(labelPoint, "labelPoint");
        Intrinsics.checkNotNullParameter(labelText, "labelText");
        this.center = center;
        this.radiusMeters = d2;
        this.outline = outline;
        this.labelPoint = labelPoint;
        this.labelText = labelText;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SchedulingMapReachRing copy$default(SchedulingMapReachRing schedulingMapReachRing, SchedulingMapPoint schedulingMapPoint, double d2, List list, SchedulingMapPoint schedulingMapPoint2, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            schedulingMapPoint = schedulingMapReachRing.center;
        }
        if ((i2 & 2) != 0) {
            d2 = schedulingMapReachRing.radiusMeters;
        }
        if ((i2 & 4) != 0) {
            list = schedulingMapReachRing.outline;
        }
        if ((i2 & 8) != 0) {
            schedulingMapPoint2 = schedulingMapReachRing.labelPoint;
        }
        if ((i2 & 16) != 0) {
            str = schedulingMapReachRing.labelText;
        }
        String str2 = str;
        List list2 = list;
        return schedulingMapReachRing.copy(schedulingMapPoint, d2, list2, schedulingMapPoint2, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SchedulingMapPoint getCenter() {
        return this.center;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getRadiusMeters() {
        return this.radiusMeters;
    }

    public final List<SchedulingMapPoint> component3() {
        return this.outline;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final SchedulingMapPoint getLabelPoint() {
        return this.labelPoint;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLabelText() {
        return this.labelText;
    }

    public final SchedulingMapReachRing copy(SchedulingMapPoint center, double radiusMeters, List<SchedulingMapPoint> outline, SchedulingMapPoint labelPoint, String labelText) {
        Intrinsics.checkNotNullParameter(center, "center");
        Intrinsics.checkNotNullParameter(outline, "outline");
        Intrinsics.checkNotNullParameter(labelPoint, "labelPoint");
        Intrinsics.checkNotNullParameter(labelText, "labelText");
        return new SchedulingMapReachRing(center, radiusMeters, outline, labelPoint, labelText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SchedulingMapReachRing)) {
            return false;
        }
        SchedulingMapReachRing schedulingMapReachRing = (SchedulingMapReachRing) other;
        return Intrinsics.areEqual(this.center, schedulingMapReachRing.center) && Double.compare(this.radiusMeters, schedulingMapReachRing.radiusMeters) == 0 && Intrinsics.areEqual(this.outline, schedulingMapReachRing.outline) && Intrinsics.areEqual(this.labelPoint, schedulingMapReachRing.labelPoint) && Intrinsics.areEqual(this.labelText, schedulingMapReachRing.labelText);
    }

    public final SchedulingMapPoint getCenter() {
        return this.center;
    }

    public final SchedulingMapPoint getLabelPoint() {
        return this.labelPoint;
    }

    public final String getLabelText() {
        return this.labelText;
    }

    public final List<SchedulingMapPoint> getOutline() {
        return this.outline;
    }

    public final double getRadiusMeters() {
        return this.radiusMeters;
    }

    public int hashCode() {
        return this.labelText.hashCode() + ((this.labelPoint.hashCode() + B$$ExternalSyntheticOutline0.m(ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.radiusMeters, this.center.hashCode() * 31, 31), 31, this.outline)) * 31);
    }

    public String toString() {
        SchedulingMapPoint schedulingMapPoint = this.center;
        double d2 = this.radiusMeters;
        List<SchedulingMapPoint> list = this.outline;
        SchedulingMapPoint schedulingMapPoint2 = this.labelPoint;
        String str = this.labelText;
        StringBuilder sb = new StringBuilder("SchedulingMapReachRing(center=");
        sb.append(schedulingMapPoint);
        sb.append(", radiusMeters=");
        sb.append(d2);
        sb.append(", outline=");
        sb.append(list);
        sb.append(", labelPoint=");
        sb.append(schedulingMapPoint2);
        return MetricSchema$$ExternalSyntheticOutline1.m(sb, ", labelText=", str, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
