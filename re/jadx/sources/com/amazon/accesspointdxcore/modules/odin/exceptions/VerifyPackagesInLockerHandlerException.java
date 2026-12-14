package com.amazon.accesspointdxcore.modules.odin.exceptions;

import com.amazon.accesspointdxcore.model.odin.failureReasons.VerifyPackagesInLockerFailureReason;

/* JADX INFO: loaded from: classes22.dex */
public class VerifyPackagesInLockerHandlerException extends Exception {
    private VerifyPackagesInLockerFailureReason failureReason;

    public VerifyPackagesInLockerHandlerException(VerifyPackagesInLockerFailureReason verifyPackagesInLockerFailureReason) {
        super(verifyPackagesInLockerFailureReason.getFailureMessage());
        this.failureReason = verifyPackagesInLockerFailureReason;
    }

    public VerifyPackagesInLockerFailureReason getFailureReason() {
        return this.failureReason;
    }
}
