package com.amazon.accesspointdxcore.interfaces.odin.listeners;

import com.amazon.accesspointdxcore.model.odin.failureReasons.UpdatePackageFailureReason;
import com.amazon.accesspointdxcore.model.odin.requests.UpdatePackageRequest;

/* JADX INFO: loaded from: classes22.dex */
public interface UpdatePackageListener extends OdinListener {
    void onFailure(UpdatePackageRequest updatePackageRequest, UpdatePackageFailureReason updatePackageFailureReason);
}
