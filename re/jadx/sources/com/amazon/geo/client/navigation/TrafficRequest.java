package com.amazon.geo.client.navigation;

import java.util.ArrayList;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class TrafficRequest {
    final GPSLocation mEnd;
    final boolean mOfflineEnabled;
    final String mParentServerRequestId;
    final String mRequestId;
    final ArrayList<TrafficSegment> mSegments;
    final GPSLocation mStart;
    final Transporter mTransporter;
    final String mTripId;
    final String mUserId;
    final String mVersion;

    public TrafficRequest(String str, String str2, String str3, ArrayList<TrafficSegment> arrayList, GPSLocation gPSLocation, GPSLocation gPSLocation2, boolean z2, String str4, String str5, Transporter transporter) {
        this.mTripId = str;
        this.mRequestId = str2;
        this.mParentServerRequestId = str3;
        this.mSegments = arrayList;
        this.mStart = gPSLocation;
        this.mEnd = gPSLocation2;
        this.mOfflineEnabled = z2;
        this.mUserId = str4;
        this.mVersion = str5;
        this.mTransporter = transporter;
    }

    public GPSLocation getEnd() {
        return this.mEnd;
    }

    public boolean getOfflineEnabled() {
        return this.mOfflineEnabled;
    }

    public String getParentServerRequestId() {
        return this.mParentServerRequestId;
    }

    public String getRequestId() {
        return this.mRequestId;
    }

    public ArrayList<TrafficSegment> getSegments() {
        return this.mSegments;
    }

    public GPSLocation getStart() {
        return this.mStart;
    }

    public Transporter getTransporter() {
        return this.mTransporter;
    }

    public String getTripId() {
        return this.mTripId;
    }

    public String getUserId() {
        return this.mUserId;
    }

    public String getVersion() {
        return this.mVersion;
    }

    public String toString() {
        return "TrafficRequest{mTripId=" + this.mTripId + ",mRequestId=" + this.mRequestId + ",mParentServerRequestId=" + this.mParentServerRequestId + ",mSegments=" + this.mSegments + ",mStart=" + this.mStart + ",mEnd=" + this.mEnd + ",mOfflineEnabled=" + this.mOfflineEnabled + ",mUserId=" + this.mUserId + ",mVersion=" + this.mVersion + ",mTransporter=" + this.mTransporter + VectorFormat.DEFAULT_SUFFIX;
    }
}
