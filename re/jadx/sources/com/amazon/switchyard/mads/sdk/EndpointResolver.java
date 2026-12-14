package com.amazon.switchyard.mads.sdk;

import android.util.Log;
import androidx.collection.FloatFloatMap$$ExternalSyntheticOutline1;
import com.amazonaws.services.s3.model.InstructionFileId;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes18.dex */
class EndpointResolver {
    static final String EU_PRE_PROD = "https://switchyard-eu-preprod.amazon.com";
    static final String EU_PROD = "https://switchyard-eu.amazon.com";
    static final String FE_PRE_PROD = "https://switchyard-fe-preprod.amazon.com";
    static final String FE_PROD = "https://switchyard-fe.amazon.com";
    static final String NA_PRE_PROD = "https://switchyard-na-preprod.amazon.com";
    static final String NA_PROD = "https://switchyard-na.amazon.com";
    private static final String TAG = "EndpointResolver";
    private final Set<String> madsEndpoints = Collections.unmodifiableSet(new HashSet(Arrays.asList(NA_PROD, EU_PROD, FE_PROD, NA_PRE_PROD, EU_PRE_PROD, FE_PRE_PROD)));

    public boolean isEndpointValid(String str) {
        boolean zContains = this.madsEndpoints.contains(str);
        Log.i(TAG, FloatFloatMap$$ExternalSyntheticOutline1.m("Is endpoint (", str, ") valid: ", InstructionFileId.DOT, zContains));
        return zContains;
    }
}
