package com.amazon.identity.kcpsdk.common;

import com.amazon.rabbit.android.accesspoints.data.coreblelockers.CoreBleConstants;
import com.amazon.rabbit.android.dvic.business.photostore.PhotoHTTPURLNetworking;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public enum HttpVerb {
    HttpVerbConnect(CoreBleConstants.METRICS_ERROR_CONNECT),
    HttpVerbDelete("DELETE"),
    HttpVerbGet("GET"),
    HttpVerbHead("HEAD"),
    HttpVerbOptions("OPTIONS"),
    HttpVerbPost("POST"),
    HttpVerbPut(PhotoHTTPURLNetworking.UPLOAD_REQUEST_METHOD),
    HttpVerbTrace("TRACE");

    private final String mValue;

    HttpVerb(String str) {
        this.mValue = str;
    }

    public static HttpVerb parse(String str) {
        for (HttpVerb httpVerb : values()) {
            if (httpVerb.getValue().equals(str)) {
                return httpVerb;
            }
        }
        return null;
    }

    public String getValue() {
        return this.mValue;
    }
}
