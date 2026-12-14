package com.amazon.geo.client.navigation;

import a.G$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public final class BatchFetchResult {
    final String mApiResponse;
    final BatchFetchRequest mRequest;
    final ArrayList<BatchTripResult> mTrips;

    public BatchFetchResult(BatchFetchRequest batchFetchRequest, ArrayList<BatchTripResult> arrayList, String str) {
        this.mRequest = batchFetchRequest;
        this.mTrips = arrayList;
        this.mApiResponse = str;
    }

    public String getApiResponse() {
        return this.mApiResponse;
    }

    public BatchFetchRequest getRequest() {
        return this.mRequest;
    }

    public ArrayList<BatchTripResult> getTrips() {
        return this.mTrips;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("BatchFetchResult{mRequest=");
        sb.append(this.mRequest);
        sb.append(",mTrips=");
        sb.append(this.mTrips);
        sb.append(",mApiResponse=");
        return G$$ExternalSyntheticOutline0.m(sb, this.mApiResponse, VectorFormat.DEFAULT_SUFFIX);
    }
}
