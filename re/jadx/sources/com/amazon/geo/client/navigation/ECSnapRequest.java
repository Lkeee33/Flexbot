package com.amazon.geo.client.navigation;

import java.util.ArrayList;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class ECSnapRequest {
    final GPSLocation mDynamicLocation;
    final ArrayList<GPSLocation> mLocationTrace;
    final int mMaxNumCandidates;
    final ECSnapOptions mOptions;
    final String mRequestId;
    final ECSnapDataSourcePriority mSource;
    final ECStaticLocation mStaticLocation;
    final ECSnapRequestType mType;

    public ECSnapRequest(ECSnapRequestType eCSnapRequestType, ECSnapDataSourcePriority eCSnapDataSourcePriority, String str, ECStaticLocation eCStaticLocation, GPSLocation gPSLocation, ArrayList<GPSLocation> arrayList, int i2, ECSnapOptions eCSnapOptions) {
        this.mType = eCSnapRequestType;
        this.mSource = eCSnapDataSourcePriority;
        this.mRequestId = str;
        this.mStaticLocation = eCStaticLocation;
        this.mDynamicLocation = gPSLocation;
        this.mLocationTrace = arrayList;
        this.mMaxNumCandidates = i2;
        this.mOptions = eCSnapOptions;
    }

    public GPSLocation getDynamicLocation() {
        return this.mDynamicLocation;
    }

    public ArrayList<GPSLocation> getLocationTrace() {
        return this.mLocationTrace;
    }

    public int getMaxNumCandidates() {
        return this.mMaxNumCandidates;
    }

    public ECSnapOptions getOptions() {
        return this.mOptions;
    }

    public String getRequestId() {
        return this.mRequestId;
    }

    public ECSnapDataSourcePriority getSource() {
        return this.mSource;
    }

    public ECStaticLocation getStaticLocation() {
        return this.mStaticLocation;
    }

    public ECSnapRequestType getType() {
        return this.mType;
    }

    public String toString() {
        return "ECSnapRequest{mType=" + this.mType + ",mSource=" + this.mSource + ",mRequestId=" + this.mRequestId + ",mStaticLocation=" + this.mStaticLocation + ",mDynamicLocation=" + this.mDynamicLocation + ",mLocationTrace=" + this.mLocationTrace + ",mMaxNumCandidates=" + this.mMaxNumCandidates + ",mOptions=" + this.mOptions + VectorFormat.DEFAULT_SUFFIX;
    }
}
