package com.amazon.accesspointdxcore.interfaces.odin.listeners;

import com.amazon.accesspointdxcore.model.odin.failureReasons.VerifyPackagesInLockerFailureReason;
import java.util.Map;

/* JADX INFO: loaded from: classes22.dex */
public interface VerifyPackagesInLockerListener extends OdinListener {
    void onFailure(VerifyPackagesInLockerFailureReason verifyPackagesInLockerFailureReason);

    void onSuccess(Map<String, Boolean> map);
}
