package com.amazon.accesspointdxcore.model.odin.requests;

import com.amazon.accesspointdxcore.model.odin.enums.ReattemptOpenSlotReason;

/* JADX INFO: loaded from: classes22.dex */
public class OpenSlotRequest implements OdinRequest {
    private ReattemptOpenSlotReason reattemptOpenSlotReason;
    private String scannableId;

    public OpenSlotRequest(String str, ReattemptOpenSlotReason reattemptOpenSlotReason) {
        if (str == null) {
            throw new NullPointerException("scannableId is marked non-null but is null");
        }
        this.scannableId = str;
        this.reattemptOpenSlotReason = reattemptOpenSlotReason;
    }

    public ReattemptOpenSlotReason getReattemptOpenSlotReason() {
        return this.reattemptOpenSlotReason;
    }

    public String getScannableId() {
        return this.scannableId;
    }
}
