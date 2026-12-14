package com.amazon.geo.client.navigation;

import androidx.savedstate.SavedStateReader$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class BatchTripError {
    final int mErrorCode;
    final String mMessage;
    final ArrayList<OfflineRegionMatch> mOfflineMatches;
    final int mSecondaryErrorCode;
    final ApiDataSource mSource;

    public BatchTripError(ApiDataSource apiDataSource, int i2, int i3, String str, ArrayList<OfflineRegionMatch> arrayList) {
        this.mSource = apiDataSource;
        this.mErrorCode = i2;
        this.mSecondaryErrorCode = i3;
        this.mMessage = str;
        this.mOfflineMatches = arrayList;
    }

    public int getErrorCode() {
        return this.mErrorCode;
    }

    public String getMessage() {
        return this.mMessage;
    }

    public ArrayList<OfflineRegionMatch> getOfflineMatches() {
        return this.mOfflineMatches;
    }

    public int getSecondaryErrorCode() {
        return this.mSecondaryErrorCode;
    }

    public ApiDataSource getSource() {
        return this.mSource;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("BatchTripError{mSource=");
        sb.append(this.mSource);
        sb.append(",mErrorCode=");
        sb.append(this.mErrorCode);
        sb.append(",mSecondaryErrorCode=");
        sb.append(this.mSecondaryErrorCode);
        sb.append(",mMessage=");
        sb.append(this.mMessage);
        sb.append(",mOfflineMatches=");
        return SavedStateReader$$ExternalSyntheticOutline0.m(sb, this.mOfflineMatches, VectorFormat.DEFAULT_SUFFIX);
    }
}
