package com.amazon.accesspointdxcore.interfaces.odin.listeners;

import com.amazon.accesspointdxcore.model.odin.CheckOutData;
import com.amazon.accesspointdxcore.model.odin.failureReasons.RemoteCheckOutFailureReason;

/* JADX INFO: loaded from: classes22.dex */
public interface RemoteCheckOutListener extends OdinListener {
    void onFailure(RemoteCheckOutFailureReason remoteCheckOutFailureReason);

    void onSuccess(CheckOutData checkOutData);
}
