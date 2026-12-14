package com.amazon.rabbit.android.guidance.itineraryoverview.bric;

import androidx.camera.core.impl.AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShowItineraryOverviewContract.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0004\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0017\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0017\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005HÆ\u0003JC\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0006HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001f\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001f\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/guidance/itineraryoverview/bric/ShowItineraryOverviewContract;", "", "itineraryOverview", "Lcom/amazon/rabbit/android/guidance/itineraryoverview/bric/ItineraryOverview;", "standardEventAttributes", "", "", "standardEventMetrics", "", "<init>", "(Lcom/amazon/rabbit/android/guidance/itineraryoverview/bric/ItineraryOverview;Ljava/util/Map;Ljava/util/Map;)V", "getItineraryOverview", "()Lcom/amazon/rabbit/android/guidance/itineraryoverview/bric/ItineraryOverview;", "getStandardEventAttributes", "()Ljava/util/Map;", "getStandardEventMetrics", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidGuidance_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ShowItineraryOverviewContract {
    private final ItineraryOverview itineraryOverview;
    private final Map<String, String> standardEventAttributes;
    private final Map<String, Number> standardEventMetrics;

    /* JADX WARN: Multi-variable type inference failed */
    public ShowItineraryOverviewContract(ItineraryOverview itineraryOverview, Map<String, String> map, Map<String, ? extends Number> map2) {
        Intrinsics.checkNotNullParameter(itineraryOverview, "itineraryOverview");
        this.itineraryOverview = itineraryOverview;
        this.standardEventAttributes = map;
        this.standardEventMetrics = map2;
    }

    public /* synthetic */ ShowItineraryOverviewContract(ItineraryOverview itineraryOverview, Map map, Map map2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(itineraryOverview, (i2 & 2) != 0 ? new HashMap() : map, (i2 & 4) != 0 ? new HashMap() : map2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ShowItineraryOverviewContract copy$default(ShowItineraryOverviewContract showItineraryOverviewContract, ItineraryOverview itineraryOverview, Map map, Map map2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            itineraryOverview = showItineraryOverviewContract.itineraryOverview;
        }
        if ((i2 & 2) != 0) {
            map = showItineraryOverviewContract.standardEventAttributes;
        }
        if ((i2 & 4) != 0) {
            map2 = showItineraryOverviewContract.standardEventMetrics;
        }
        return showItineraryOverviewContract.copy(itineraryOverview, map, map2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ItineraryOverview getItineraryOverview() {
        return this.itineraryOverview;
    }

    public final Map<String, String> component2() {
        return this.standardEventAttributes;
    }

    public final Map<String, Number> component3() {
        return this.standardEventMetrics;
    }

    public final ShowItineraryOverviewContract copy(ItineraryOverview itineraryOverview, Map<String, String> standardEventAttributes, Map<String, ? extends Number> standardEventMetrics) {
        Intrinsics.checkNotNullParameter(itineraryOverview, "itineraryOverview");
        return new ShowItineraryOverviewContract(itineraryOverview, standardEventAttributes, standardEventMetrics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShowItineraryOverviewContract)) {
            return false;
        }
        ShowItineraryOverviewContract showItineraryOverviewContract = (ShowItineraryOverviewContract) other;
        return Intrinsics.areEqual(this.itineraryOverview, showItineraryOverviewContract.itineraryOverview) && Intrinsics.areEqual(this.standardEventAttributes, showItineraryOverviewContract.standardEventAttributes) && Intrinsics.areEqual(this.standardEventMetrics, showItineraryOverviewContract.standardEventMetrics);
    }

    public final ItineraryOverview getItineraryOverview() {
        return this.itineraryOverview;
    }

    public final Map<String, String> getStandardEventAttributes() {
        return this.standardEventAttributes;
    }

    public final Map<String, Number> getStandardEventMetrics() {
        return this.standardEventMetrics;
    }

    public int hashCode() {
        int iHashCode = this.itineraryOverview.hashCode() * 31;
        Map<String, String> map = this.standardEventAttributes;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, Number> map2 = this.standardEventMetrics;
        return iHashCode2 + (map2 != null ? map2.hashCode() : 0);
    }

    public String toString() {
        ItineraryOverview itineraryOverview = this.itineraryOverview;
        Map<String, String> map = this.standardEventAttributes;
        Map<String, Number> map2 = this.standardEventMetrics;
        StringBuilder sb = new StringBuilder("ShowItineraryOverviewContract(itineraryOverview=");
        sb.append(itineraryOverview);
        sb.append(", standardEventAttributes=");
        sb.append(map);
        sb.append(", standardEventMetrics=");
        return AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, map2, sb);
    }
}
