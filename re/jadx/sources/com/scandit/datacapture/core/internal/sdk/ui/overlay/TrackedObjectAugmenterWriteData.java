package com.scandit.datacapture.core.internal.sdk.ui.overlay;

import a.F$$ExternalSyntheticOutline0;
import android.view.View;
import androidx.collection.DoubleList$$ExternalSyntheticOutline0;
import com.scandit.datacapture.core.common.geometry.Anchor;
import com.scandit.datacapture.core.common.geometry.PointWithUnit;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class TrackedObjectAugmenterWriteData<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f7292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f7293b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f7294c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f7295d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map f7296e;

    public TrackedObjectAugmenterWriteData(Set<String> activeIdentifiers, Map<String, Augmentation<T>> augmentations, Map<String, View> viewOverrideMap, Map<String, Anchor> anchorOverrideMap, Map<String, PointWithUnit> offsetOverrideMap) {
        Intrinsics.checkNotNullParameter(activeIdentifiers, "activeIdentifiers");
        Intrinsics.checkNotNullParameter(augmentations, "augmentations");
        Intrinsics.checkNotNullParameter(viewOverrideMap, "viewOverrideMap");
        Intrinsics.checkNotNullParameter(anchorOverrideMap, "anchorOverrideMap");
        Intrinsics.checkNotNullParameter(offsetOverrideMap, "offsetOverrideMap");
        this.f7292a = activeIdentifiers;
        this.f7293b = augmentations;
        this.f7294c = viewOverrideMap;
        this.f7295d = anchorOverrideMap;
        this.f7296e = offsetOverrideMap;
    }

    public static TrackedObjectAugmenterWriteData copy$default(TrackedObjectAugmenterWriteData trackedObjectAugmenterWriteData, Set activeIdentifiers, Map augmentations, Map viewOverrideMap, Map anchorOverrideMap, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            activeIdentifiers = trackedObjectAugmenterWriteData.f7292a;
        }
        if ((i2 & 2) != 0) {
            augmentations = trackedObjectAugmenterWriteData.f7293b;
        }
        if ((i2 & 4) != 0) {
            viewOverrideMap = trackedObjectAugmenterWriteData.f7294c;
        }
        if ((i2 & 8) != 0) {
            anchorOverrideMap = trackedObjectAugmenterWriteData.f7295d;
        }
        if ((i2 & 16) != 0) {
            map = trackedObjectAugmenterWriteData.f7296e;
        }
        Map offsetOverrideMap = map;
        trackedObjectAugmenterWriteData.getClass();
        Intrinsics.checkNotNullParameter(activeIdentifiers, "activeIdentifiers");
        Intrinsics.checkNotNullParameter(augmentations, "augmentations");
        Intrinsics.checkNotNullParameter(viewOverrideMap, "viewOverrideMap");
        Intrinsics.checkNotNullParameter(anchorOverrideMap, "anchorOverrideMap");
        Intrinsics.checkNotNullParameter(offsetOverrideMap, "offsetOverrideMap");
        Map map2 = viewOverrideMap;
        return new TrackedObjectAugmenterWriteData(activeIdentifiers, augmentations, map2, anchorOverrideMap, offsetOverrideMap);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TrackedObjectAugmenterWriteData)) {
            return false;
        }
        TrackedObjectAugmenterWriteData trackedObjectAugmenterWriteData = (TrackedObjectAugmenterWriteData) obj;
        return Intrinsics.areEqual(this.f7292a, trackedObjectAugmenterWriteData.f7292a) && Intrinsics.areEqual(this.f7293b, trackedObjectAugmenterWriteData.f7293b) && Intrinsics.areEqual(this.f7294c, trackedObjectAugmenterWriteData.f7294c) && Intrinsics.areEqual(this.f7295d, trackedObjectAugmenterWriteData.f7295d) && Intrinsics.areEqual(this.f7296e, trackedObjectAugmenterWriteData.f7296e);
    }

    public final int hashCode() {
        return this.f7296e.hashCode() + DoubleList$$ExternalSyntheticOutline0.m(this.f7295d, DoubleList$$ExternalSyntheticOutline0.m(this.f7294c, DoubleList$$ExternalSyntheticOutline0.m(this.f7293b, this.f7292a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TrackedObjectAugmenterWriteData(activeIdentifiers=");
        sb.append(this.f7292a);
        sb.append(", augmentations=");
        sb.append(this.f7293b);
        sb.append(", viewOverrideMap=");
        sb.append(this.f7294c);
        sb.append(", anchorOverrideMap=");
        sb.append(this.f7295d);
        sb.append(", offsetOverrideMap=");
        return F$$ExternalSyntheticOutline0.m(sb, this.f7296e, ')');
    }
}
