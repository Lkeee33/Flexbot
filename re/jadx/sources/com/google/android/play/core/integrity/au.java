package com.google.android.play.core.integrity;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.2.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class au extends at {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.play.integrity.internal.q f3248c;

    public au(ax axVar, TaskCompletionSource taskCompletionSource) {
        super(axVar, taskCompletionSource);
        this.f3248c = new com.google.android.play.integrity.internal.q("OnRequestIntegrityTokenCallback");
    }

    @Override // com.google.android.play.core.integrity.at, com.google.android.play.integrity.internal.k
    public final void c(Bundle bundle) throws RemoteException {
        super.c(bundle);
        this.f3248c.c("onRequestExpressIntegrityToken", new Object[0]);
        int i2 = bundle.getInt("error");
        TaskCompletionSource taskCompletionSource = this.f3246a;
        if (i2 != 0) {
            taskCompletionSource.trySetException(new StandardIntegrityException(i2, null));
            return;
        }
        new b();
        String string = bundle.getString("token");
        if (string == null) {
            throw new NullPointerException("Null token");
        }
        taskCompletionSource.trySetResult(new bb(string));
    }
}
