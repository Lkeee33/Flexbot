package com.amazon.geo.client.navigation;

import com.amazon.ion.IonBufferConfiguration$Builder$$ExternalSyntheticLambda2;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class NavigationMetadata {
    final Boolean mIsCached;
    final Integer mRefreshCount;

    public NavigationMetadata(Integer num, Boolean bool) {
        this.mRefreshCount = num;
        this.mIsCached = bool;
    }

    public Boolean getIsCached() {
        return this.mIsCached;
    }

    public Integer getRefreshCount() {
        return this.mRefreshCount;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("NavigationMetadata{mRefreshCount=");
        sb.append(this.mRefreshCount);
        sb.append(",mIsCached=");
        return IonBufferConfiguration$Builder$$ExternalSyntheticLambda2.m(sb, this.mIsCached, VectorFormat.DEFAULT_SUFFIX);
    }
}
