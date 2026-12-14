package com.amazon.accesspointdxcore.interfaces.odin.listeners;

import com.amazon.accesspointdxcore.model.odin.failureReasons.ResetConnectionTimeoutFailureReason;

/* JADX INFO: loaded from: classes22.dex */
public interface ResetConnectionTimeoutListener extends OdinListener {
    void onAboutToTimeout(Integer num);

    void onFailure(ResetConnectionTimeoutFailureReason resetConnectionTimeoutFailureReason);

    void onTimeout();
}
