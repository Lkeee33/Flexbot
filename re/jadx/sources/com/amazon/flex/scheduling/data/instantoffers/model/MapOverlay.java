package com.amazon.flex.scheduling.data.instantoffers.model;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.collection.DoubleList$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MapOverlay.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u001b\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\nHÆ\u0003J9\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u001a\b\u0002\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00052\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0014\u0010\u0017\u001a\u00020\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0006HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR#\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001b"}, d2 = {"Lcom/amazon/flex/scheduling/data/instantoffers/model/MapOverlay;", "", "refreshInterval", "", "serviceAreaInfoMap", "", "", "", "Lcom/amazon/flex/scheduling/data/instantoffers/model/AccessPoint;", "showOrHideRingsInfoText", "", "<init>", "(ILjava/util/Map;Z)V", "getRefreshInterval", "()I", "getServiceAreaInfoMap", "()Ljava/util/Map;", "getShowOrHideRingsInfoText", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MapOverlay {
    public static final int $stable = 8;
    private final int refreshInterval;
    private final Map<String, List<AccessPoint>> serviceAreaInfoMap;
    private final boolean showOrHideRingsInfoText;

    /* JADX WARN: Multi-variable type inference failed */
    public MapOverlay(int i2, Map<String, ? extends List<AccessPoint>> serviceAreaInfoMap, boolean z2) {
        Intrinsics.checkNotNullParameter(serviceAreaInfoMap, "serviceAreaInfoMap");
        this.refreshInterval = i2;
        this.serviceAreaInfoMap = serviceAreaInfoMap;
        this.showOrHideRingsInfoText = z2;
    }

    public /* synthetic */ MapOverlay(int i2, Map map, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, map, (i3 & 4) != 0 ? false : z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MapOverlay copy$default(MapOverlay mapOverlay, int i2, Map map, boolean z2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = mapOverlay.refreshInterval;
        }
        if ((i3 & 2) != 0) {
            map = mapOverlay.serviceAreaInfoMap;
        }
        if ((i3 & 4) != 0) {
            z2 = mapOverlay.showOrHideRingsInfoText;
        }
        return mapOverlay.copy(i2, map, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getRefreshInterval() {
        return this.refreshInterval;
    }

    public final Map<String, List<AccessPoint>> component2() {
        return this.serviceAreaInfoMap;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getShowOrHideRingsInfoText() {
        return this.showOrHideRingsInfoText;
    }

    public final MapOverlay copy(int refreshInterval, Map<String, ? extends List<AccessPoint>> serviceAreaInfoMap, boolean showOrHideRingsInfoText) {
        Intrinsics.checkNotNullParameter(serviceAreaInfoMap, "serviceAreaInfoMap");
        return new MapOverlay(refreshInterval, serviceAreaInfoMap, showOrHideRingsInfoText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MapOverlay)) {
            return false;
        }
        MapOverlay mapOverlay = (MapOverlay) other;
        return this.refreshInterval == mapOverlay.refreshInterval && Intrinsics.areEqual(this.serviceAreaInfoMap, mapOverlay.serviceAreaInfoMap) && this.showOrHideRingsInfoText == mapOverlay.showOrHideRingsInfoText;
    }

    public final int getRefreshInterval() {
        return this.refreshInterval;
    }

    public final Map<String, List<AccessPoint>> getServiceAreaInfoMap() {
        return this.serviceAreaInfoMap;
    }

    public final boolean getShowOrHideRingsInfoText() {
        return this.showOrHideRingsInfoText;
    }

    public int hashCode() {
        return Boolean.hashCode(this.showOrHideRingsInfoText) + DoubleList$$ExternalSyntheticOutline0.m(this.serviceAreaInfoMap, Integer.hashCode(this.refreshInterval) * 31, 31);
    }

    public String toString() {
        int i2 = this.refreshInterval;
        Map<String, List<AccessPoint>> map = this.serviceAreaInfoMap;
        boolean z2 = this.showOrHideRingsInfoText;
        StringBuilder sb = new StringBuilder("MapOverlay(refreshInterval=");
        sb.append(i2);
        sb.append(", serviceAreaInfoMap=");
        sb.append(map);
        sb.append(", showOrHideRingsInfoText=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, z2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
