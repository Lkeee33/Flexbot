package com.scandit.datacapture.core.internal.sdk.ui.overlay;

import a.F$$ExternalSyntheticOutline0;
import android.view.View;
import androidx.collection.DoubleList$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface;
import com.scandit.datacapture.core.common.geometry.Anchor;
import com.scandit.datacapture.core.common.geometry.PointWithUnit;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lcom/scandit/datacapture/core/internal/sdk/ui/overlay/TrackedObjectAugmenterReadData;", ExifInterface.GPS_DIRECTION_TRUE, "", "scandit-capture-core"}, k = 1, mv = {1, 9, 0})
public final /* data */ class TrackedObjectAugmenterReadData<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f7287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f7288b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f7289c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f7290d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map f7291e;

    /* JADX WARN: Multi-variable type inference failed */
    public TrackedObjectAugmenterReadData() {
        this(null, 0 == true ? 1 : 0, 31);
    }

    public /* synthetic */ TrackedObjectAugmenterReadData(LinkedHashSet linkedHashSet, LinkedHashMap linkedHashMap, int i2) {
        this((i2 & 1) != 0 ? new LinkedHashSet() : linkedHashSet, (i2 & 2) != 0 ? new LinkedHashMap() : linkedHashMap, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap());
    }

    public TrackedObjectAugmenterReadData(Set<String> activeIdentifiers, Map<String, Augmentation<T>> augmentations, Map<String, View> viewOverrideMap, Map<String, Anchor> anchorOverrideMap, Map<String, PointWithUnit> offsetOverrideMap) {
        Intrinsics.checkNotNullParameter(activeIdentifiers, "activeIdentifiers");
        Intrinsics.checkNotNullParameter(augmentations, "augmentations");
        Intrinsics.checkNotNullParameter(viewOverrideMap, "viewOverrideMap");
        Intrinsics.checkNotNullParameter(anchorOverrideMap, "anchorOverrideMap");
        Intrinsics.checkNotNullParameter(offsetOverrideMap, "offsetOverrideMap");
        this.f7287a = activeIdentifiers;
        this.f7288b = augmentations;
        this.f7289c = viewOverrideMap;
        this.f7290d = anchorOverrideMap;
        this.f7291e = offsetOverrideMap;
    }

    public static TrackedObjectAugmenterReadData copy$default(TrackedObjectAugmenterReadData trackedObjectAugmenterReadData, Set activeIdentifiers, Map augmentations, Map viewOverrideMap, Map anchorOverrideMap, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            activeIdentifiers = trackedObjectAugmenterReadData.f7287a;
        }
        if ((i2 & 2) != 0) {
            augmentations = trackedObjectAugmenterReadData.f7288b;
        }
        if ((i2 & 4) != 0) {
            viewOverrideMap = trackedObjectAugmenterReadData.f7289c;
        }
        if ((i2 & 8) != 0) {
            anchorOverrideMap = trackedObjectAugmenterReadData.f7290d;
        }
        if ((i2 & 16) != 0) {
            map = trackedObjectAugmenterReadData.f7291e;
        }
        Map offsetOverrideMap = map;
        trackedObjectAugmenterReadData.getClass();
        Intrinsics.checkNotNullParameter(activeIdentifiers, "activeIdentifiers");
        Intrinsics.checkNotNullParameter(augmentations, "augmentations");
        Intrinsics.checkNotNullParameter(viewOverrideMap, "viewOverrideMap");
        Intrinsics.checkNotNullParameter(anchorOverrideMap, "anchorOverrideMap");
        Intrinsics.checkNotNullParameter(offsetOverrideMap, "offsetOverrideMap");
        Map map2 = viewOverrideMap;
        return new TrackedObjectAugmenterReadData(activeIdentifiers, augmentations, map2, anchorOverrideMap, offsetOverrideMap);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TrackedObjectAugmenterReadData)) {
            return false;
        }
        TrackedObjectAugmenterReadData trackedObjectAugmenterReadData = (TrackedObjectAugmenterReadData) obj;
        return Intrinsics.areEqual(this.f7287a, trackedObjectAugmenterReadData.f7287a) && Intrinsics.areEqual(this.f7288b, trackedObjectAugmenterReadData.f7288b) && Intrinsics.areEqual(this.f7289c, trackedObjectAugmenterReadData.f7289c) && Intrinsics.areEqual(this.f7290d, trackedObjectAugmenterReadData.f7290d) && Intrinsics.areEqual(this.f7291e, trackedObjectAugmenterReadData.f7291e);
    }

    public final int hashCode() {
        return this.f7291e.hashCode() + DoubleList$$ExternalSyntheticOutline0.m(this.f7290d, DoubleList$$ExternalSyntheticOutline0.m(this.f7289c, DoubleList$$ExternalSyntheticOutline0.m(this.f7288b, this.f7287a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TrackedObjectAugmenterReadData(activeIdentifiers=");
        sb.append(this.f7287a);
        sb.append(", augmentations=");
        sb.append(this.f7288b);
        sb.append(", viewOverrideMap=");
        sb.append(this.f7289c);
        sb.append(", anchorOverrideMap=");
        sb.append(this.f7290d);
        sb.append(", offsetOverrideMap=");
        return F$$ExternalSyntheticOutline0.m(sb, this.f7291e, ')');
    }
}
