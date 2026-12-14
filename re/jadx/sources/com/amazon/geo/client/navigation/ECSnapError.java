package com.amazon.geo.client.navigation;

import java.util.HashMap;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class ECSnapError {
    final DatasetInformation mDataset;
    final HashMap<ECSnapDataSource, ECSnapError> mHybridFailoverErrors;
    final String mMessage;
    final ECSnapRequest mRequest;
    final long mRequestDuration;
    final ECSnapDataSource mSelectedSource;
    final ECSnapErrorType mType;

    public ECSnapError(ECSnapErrorType eCSnapErrorType, String str, ECSnapDataSource eCSnapDataSource, DatasetInformation datasetInformation, ECSnapRequest eCSnapRequest, long j2, HashMap<ECSnapDataSource, ECSnapError> map) {
        this.mType = eCSnapErrorType;
        this.mMessage = str;
        this.mSelectedSource = eCSnapDataSource;
        this.mDataset = datasetInformation;
        this.mRequest = eCSnapRequest;
        this.mRequestDuration = j2;
        this.mHybridFailoverErrors = map;
    }

    public DatasetInformation getDataset() {
        return this.mDataset;
    }

    public HashMap<ECSnapDataSource, ECSnapError> getHybridFailoverErrors() {
        return this.mHybridFailoverErrors;
    }

    public String getMessage() {
        return this.mMessage;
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

    public ECSnapErrorType getType() {
        return this.mType;
    }

    public String toString() {
        return "ECSnapError{mType=" + this.mType + ",mMessage=" + this.mMessage + ",mSelectedSource=" + this.mSelectedSource + ",mDataset=" + this.mDataset + ",mRequest=" + this.mRequest + ",mRequestDuration=" + this.mRequestDuration + ",mHybridFailoverErrors=" + this.mHybridFailoverErrors + VectorFormat.DEFAULT_SUFFIX;
    }
}
