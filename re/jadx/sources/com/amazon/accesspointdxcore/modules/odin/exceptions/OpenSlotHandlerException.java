package com.amazon.accesspointdxcore.modules.odin.exceptions;

import com.amazon.accesspointdxcore.model.odin.failureReasons.OpenSlotFailureReason;

/* JADX INFO: loaded from: classes22.dex */
public class OpenSlotHandlerException extends Exception {
    private OpenSlotFailureReason failureReason;

    public OpenSlotHandlerException(OpenSlotFailureReason openSlotFailureReason) {
        super(openSlotFailureReason.getFailureMessage());
        this.failureReason = openSlotFailureReason;
    }

    public OpenSlotFailureReason getFailureReason() {
        return this.failureReason;
    }
}
