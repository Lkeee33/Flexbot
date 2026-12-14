package com.amazon.geo.client.navigation;

import a.G$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class ElCaminoOfflineRegion {
    final LatLngBounds mBoundingBox;
    final String mEtag;
    final String mRegionId;
    final ArrayList<String> mRegionName;
    final long mSize;

    public ElCaminoOfflineRegion(LatLngBounds latLngBounds, String str, ArrayList<String> arrayList, long j2, String str2) {
        this.mBoundingBox = latLngBounds;
        this.mRegionId = str;
        this.mRegionName = arrayList;
        this.mSize = j2;
        this.mEtag = str2;
    }

    public LatLngBounds getBoundingBox() {
        return this.mBoundingBox;
    }

    public String getEtag() {
        return this.mEtag;
    }

    public String getRegionId() {
        return this.mRegionId;
    }

    public ArrayList<String> getRegionName() {
        return this.mRegionName;
    }

    public long getSize() {
        return this.mSize;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ElCaminoOfflineRegion{mBoundingBox=");
        sb.append(this.mBoundingBox);
        sb.append(",mRegionId=");
        sb.append(this.mRegionId);
        sb.append(",mRegionName=");
        sb.append(this.mRegionName);
        sb.append(",mSize=");
        sb.append(this.mSize);
        sb.append(",mEtag=");
        return G$$ExternalSyntheticOutline0.m(sb, this.mEtag, VectorFormat.DEFAULT_SUFFIX);
    }
}
