package com.google.android.play.core.integrity;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.2.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class av extends at {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.play.integrity.internal.q f3249c;

    public av(ax axVar, TaskCompletionSource taskCompletionSource) {
        super(axVar, taskCompletionSource);
        this.f3249c = new com.google.android.play.integrity.internal.q("OnWarmUpIntegrityTokenCallback");
    }

    @Override // com.google.android.play.core.integrity.at, com.google.android.play.integrity.internal.k
    public final void e(Bundle bundle) throws RemoteException {
        super.e(bundle);
        this.f3249c.c("onWarmUpExpressIntegrityToken", new Object[0]);
        int i2 = bundle.getInt("error");
        TaskCompletionSource taskCompletionSource = this.f3246a;
        if (i2 != 0) {
            taskCompletionSource.trySetException(new StandardIntegrityException(i2, null));
        } else {
            taskCompletionSource.trySetResult(Long.valueOf(bundle.getLong("warm.up.sid")));
        }
    }
}
