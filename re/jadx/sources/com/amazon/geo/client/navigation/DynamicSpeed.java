package com.amazon.geo.client.navigation;

import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class DynamicSpeed {
    final Long mMaxSpeedKph;
    final Long mMaxSpeedMph;
    final Long mMaxSpeedMps;
    final ECSpeedConstraintType mSpeedType;

    public DynamicSpeed(Long l2, Long l3, Long l4, ECSpeedConstraintType eCSpeedConstraintType) {
        this.mMaxSpeedKph = l2;
        this.mMaxSpeedMph = l3;
        this.mMaxSpeedMps = l4;
        this.mSpeedType = eCSpeedConstraintType;
    }

    public Long getMaxSpeedKph() {
        return this.mMaxSpeedKph;
    }

    public Long getMaxSpeedMph() {
        return this.mMaxSpeedMph;
    }

    public Long getMaxSpeedMps() {
        return this.mMaxSpeedMps;
    }

    public ECSpeedConstraintType getSpeedType() {
        return this.mSpeedType;
    }

    public String toString() {
        return "DynamicSpeed{mMaxSpeedKph=" + this.mMaxSpeedKph + ",mMaxSpeedMph=" + this.mMaxSpeedMph + ",mMaxSpeedMps=" + this.mMaxSpeedMps + ",mSpeedType=" + this.mSpeedType + VectorFormat.DEFAULT_SUFFIX;
    }
}
