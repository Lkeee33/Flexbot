package com.amazon.geo.client.navigation;

import java.util.ArrayList;
import java.util.HashMap;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class ECSnapResponse {
    final ArrayList<ECRoadNetworkLocation> mCandidates;
    final DatasetInformation mDataset;
    final HashMap<ECSnapDataSource, ECSnapError> mHybridFailoverErrors;
    final ECSnapRequest mRequest;
    final long mRequestDuration;
    final ECSnapDataSource mSelectedSource;

    public ECSnapResponse(ECSnapDataSource eCSnapDataSource, DatasetInformation datasetInformation, ECSnapRequest eCSnapRequest, ArrayList<ECRoadNetworkLocation> arrayList, long j2, HashMap<ECSnapDataSource, ECSnapError> map) {
        this.mSelectedSource = eCSnapDataSource;
        this.mDataset = datasetInformation;
        this.mRequest = eCSnapRequest;
        this.mCandidates = arrayList;
        this.mRequestDuration = j2;
        this.mHybridFailoverErrors = map;
    }

    public ArrayList<ECRoadNetworkLocation> getCandidates() {
        return this.mCandidates;
    }

    public DatasetInformation getDataset() {
        return this.mDataset;
    }

    public HashMap<ECSnapDataSource, ECSnapError> getHybridFailoverErrors() {
        return this.mHybridFailoverErrors;
    }

    public ECSnapRequest getRequest() {
        return this.mRequest;
    }

    public long getRequestDuration() {
        return this.mRequestDuration;
    }

    public ECSnapDataSource getSelectedSource() {
        return this.mSelectedSource;
    }

    public String toString() {
        return "ECSnapResponse{mSelectedSource=" + this.mSelectedSource + ",mDataset=" + this.mDataset + ",mRequest=" + this.mRequest + ",mCandidates=" + this.mCandidates + ",mRequestDuration=" + this.mRequestDuration + ",mHybridFailoverErrors=" + this.mHybridFailoverErrors + VectorFormat.DEFAULT_SUFFIX;
    }
}
