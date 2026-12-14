package com.scandit.datacapture.core.internal.module.https;

import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeHttpsSession {
    public abstract NativeHttpsSessionConfiguration getConfiguration();

    public abstract NativeHttpsSessionDelegate getDelegate();

    public abstract void setDelegate(NativeHttpsSessionDelegate nativeHttpsSessionDelegate);

    public abstract void shouldAllowExpiredCertificates(boolean z2);

    public abstract NativeHttpsTask startRequest(NativeHttpsRequest nativeHttpsRequest);
}
