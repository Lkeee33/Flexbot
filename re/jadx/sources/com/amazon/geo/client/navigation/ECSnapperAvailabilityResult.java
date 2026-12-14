package com.amazon.geo.client.navigation;

import a.G$$ExternalSyntheticOutline0;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class ECSnapperAvailabilityResult {
    final String mError;
    final boolean mIsSuccess;
    final ECSnapperAvailability mResponse;

    public ECSnapperAvailabilityResult(boolean z2, ECSnapperAvailability eCSnapperAvailability, String str) {
        this.mIsSuccess = z2;
        this.mResponse = eCSnapperAvailability;
        this.mError = str;
    }

    public String getError() {
        return this.mError;
    }

    public boolean getIsSuccess() {
        return this.mIsSuccess;
    }

    public ECSnapperAvailability getResponse() {
        return this.mResponse;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ECSnapperAvailabilityResult{mIsSuccess=");
        sb.append(this.mIsSuccess);
        sb.append(",mResponse=");
        sb.append(this.mResponse);
        sb.append(",mError=");
        return G$$ExternalSyntheticOutline0.m(sb, this.mError, VectorFormat.DEFAULT_SUFFIX);
    }
}
