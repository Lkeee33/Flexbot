package com.amazon.accesspointdxcore.interfaces.odin.listeners;

import com.amazon.accesspointdxcore.model.odin.failureReasons.CheckInFailureReason;

/* JADX INFO: loaded from: classes22.dex */
public interface CheckInListener extends OdinListener {
    void onFailure(CheckInFailureReason checkInFailureReason);

    void onSuccess(Boolean bool);
}
