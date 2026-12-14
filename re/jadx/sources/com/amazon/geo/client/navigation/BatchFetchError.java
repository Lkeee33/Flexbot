package com.amazon.geo.client.navigation;

import androidx.savedstate.SavedStateReader$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class BatchFetchError {
    final int mErrorCode;
    final String mMessage;
    final int mSecondaryErrorCode;
    final ApiDataSource mSource;
    final ArrayList<String> mTripIds;

    public BatchFetchError(ApiDataSource apiDataSource, int i2, int i3, String str, ArrayList<String> arrayList) {
        this.mSource = apiDataSource;
        this.mErrorCode = i2;
        this.mSecondaryErrorCode = i3;
        this.mMessage = str;
        this.mTripIds = arrayList;
    }

    public int getErrorCode() {
        return this.mErrorCode;
    }

    public String getMessage() {
        return this.mMessage;
    }

    public int getSecondaryErrorCode() {
        return this.mSecondaryErrorCode;
    }

    public ApiDataSource getSource() {
        return this.mSource;
    }

    public ArrayList<String> getTripIds() {
        return this.mTripIds;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("BatchFetchError{mSource=");
        sb.append(this.mSource);
        sb.append(",mErrorCode=");
        sb.append(this.mErrorCode);
        sb.append(",mSecondaryErrorCode=");
        sb.append(this.mSecondaryErrorCode);
        sb.append(",mMessage=");
        sb.append(this.mMessage);
        sb.append(",mTripIds=");
        return SavedStateReader$$ExternalSyntheticOutline0.m(sb, this.mTripIds, VectorFormat.DEFAULT_SUFFIX);
    }
}
