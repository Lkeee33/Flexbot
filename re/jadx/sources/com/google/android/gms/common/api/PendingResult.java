package com.google.android.gms.common.api;

import com.google.android.gms.common.api.Result;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.1.0 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class PendingResult<R extends Result> {

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.1.0 */
    public interface StatusListener {
        void onComplete();
    }
}
