package com.amazon.geo.client.navigation;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.error.ErrorCode;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class Road {
    final String mPrimaryName;
    final String mSecondaryName;

    public Road(String str, String str2) {
        this.mPrimaryName = str;
        this.mSecondaryName = str2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Road)) {
            return false;
        }
        Road road = (Road) obj;
        return this.mPrimaryName.equals(road.mPrimaryName) && this.mSecondaryName.equals(road.mSecondaryName);
    }

    public String getPrimaryName() {
        return this.mPrimaryName;
    }

    public String getSecondaryName() {
        return this.mSecondaryName;
    }

    public int hashCode() {
        return this.mSecondaryName.hashCode() + c$$ExternalSyntheticOutline0.m(ErrorCode.SYNC_EES, 31, this.mPrimaryName);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Road{mPrimaryName=");
        sb.append(this.mPrimaryName);
        sb.append(",mSecondaryName=");
        return G$$ExternalSyntheticOutline0.m(sb, this.mSecondaryName, VectorFormat.DEFAULT_SUFFIX);
    }
}
