package com.amazon.accesspointdxcore.model.odin.requests;

import java.util.List;

/* JADX INFO: loaded from: classes22.dex */
public class VerifyPackagesInLockerRequest implements OdinRequest {
    List<String> scannableIds;

    public VerifyPackagesInLockerRequest(List<String> list) {
        if (list == null) {
            throw new NullPointerException("scannableIds is marked non-null but is null");
        }
        this.scannableIds = list;
    }

    public List<String> getScannableIds() {
        return this.scannableIds;
    }
}
