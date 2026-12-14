package com.amazon.geo.client.navigation;

import androidx.savedstate.SavedStateReader$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class ETAUpdateResponse {
    final String mClientRequestId;
    final ETAUpdateResponseCoraltype mCoralType;
    final String mDatasetId;
    final ArrayList<DiagnosticChildren> mDiags;
    final String mParentServerRequestId;
    final String mRequestId;
    final ArrayList<Action> mSegments;
    final double mTotalDistance;
    final double mTotalTime;
    final String mTripId;
    final double mTtl;
    final ETAUpdateResponseType mType;
    final String mVersion;

    public ETAUpdateResponse(ETAUpdateResponseType eTAUpdateResponseType, ETAUpdateResponseCoraltype eTAUpdateResponseCoraltype, ArrayList<Action> arrayList, double d2, double d3, double d4, String str, String str2, String str3, String str4, String str5, String str6, ArrayList<DiagnosticChildren> arrayList2) {
        this.mType = eTAUpdateResponseType;
        this.mCoralType = eTAUpdateResponseCoraltype;
        this.mSegments = arrayList;
        this.mTotalDistance = d2;
        this.mTotalTime = d3;
        this.mTtl = d4;
        this.mTripId = str;
        this.mClientRequestId = str2;
        this.mParentServerRequestId = str3;
        this.mDatasetId = str4;
        this.mVersion = str5;
        this.mRequestId = str6;
        this.mDiags = arrayList2;
    }

    public String getClientRequestId() {
        return this.mClientRequestId;
    }

    public ETAUpdateResponseCoraltype getCoralType() {
        return this.mCoralType;
    }

    public String getDatasetId() {
        return this.mDatasetId;
    }

    public ArrayList<DiagnosticChildren> getDiags() {
        return this.mDiags;
    }

    public String getParentServerRequestId() {
        return this.mParentServerRequestId;
    }

    public String getRequestId() {
        return this.mRequestId;
    }

    public ArrayList<Action> getSegments() {
        return this.mSegments;
    }

    public double getTotalDistance() {
        return this.mTotalDistance;
    }

    public double getTotalTime() {
        return this.mTotalTime;
    }

    public String getTripId() {
        return this.mTripId;
    }

    public double getTtl() {
        return this.mTtl;
    }

    public ETAUpdateResponseType getType() {
        return this.mType;
    }

    public String getVersion() {
        return this.mVersion;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ETAUpdateResponse{mType=");
        sb.append(this.mType);
        sb.append(",mCoralType=");
        sb.append(this.mCoralType);
        sb.append(",mSegments=");
        sb.append(this.mSegments);
        sb.append(",mTotalDistance=");
        sb.append(this.mTotalDistance);
        sb.append(",mTotalTime=");
        sb.append(this.mTotalTime);
        sb.append(",mTtl=");
        sb.append(this.mTtl);
        sb.append(",mTripId=");
        sb.append(this.mTripId);
        sb.append(",mClientRequestId=");
        sb.append(this.mClientRequestId);
        sb.append(",mParentServerRequestId=");
        sb.append(this.mParentServerRequestId);
        sb.append(",mDatasetId=");
        sb.append(this.mDatasetId);
        sb.append(",mVersion=");
        sb.append(this.mVersion);
        sb.append(",mRequestId=");
        sb.append(this.mRequestId);
        sb.append(",mDiags=");
        return SavedStateReader$$ExternalSyntheticOutline0.m(sb, this.mDiags, VectorFormat.DEFAULT_SUFFIX);
    }
}
