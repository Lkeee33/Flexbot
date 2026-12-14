package com.amazon.geo.client.navigation;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class OfflineRegionMatch {
    final boolean mContainsDestination;
    final boolean mContainsSource;
    final ElCaminoOfflineRegion mRegion;

    public OfflineRegionMatch(ElCaminoOfflineRegion elCaminoOfflineRegion, boolean z2, boolean z3) {
        this.mRegion = elCaminoOfflineRegion;
        this.mContainsSource = z2;
        this.mContainsDestination = z3;
    }

    public boolean getContainsDestination() {
        return this.mContainsDestination;
    }

    public boolean getContainsSource() {
        return this.mContainsSource;
    }

    public ElCaminoOfflineRegion getRegion() {
        return this.mRegion;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("OfflineRegionMatch{mRegion=");
        sb.append(this.mRegion);
        sb.append(",mContainsSource=");
        sb.append(this.mContainsSource);
        sb.append(",mContainsDestination=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, this.mContainsDestination, VectorFormat.DEFAULT_SUFFIX);
    }
}
