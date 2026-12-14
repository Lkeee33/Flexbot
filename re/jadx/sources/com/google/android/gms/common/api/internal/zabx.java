package com.google.android.gms.common.api.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.1.0 */
/* JADX INFO: loaded from: classes8.dex */
public final class zabx extends BroadcastReceiver {

    @Nullable
    public Context zaa;
    public final zan zab;

    public zabx(zan zanVar) {
        this.zab = zanVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Uri data = intent.getData();
        if ("com.google.android.gms".equals(data != null ? data.getSchemeSpecificPart() : null)) {
            this.zab.zaa();
            synchronized (this) {
                try {
                    Context context2 = this.zaa;
                    if (context2 != null) {
                        context2.unregisterReceiver(this);
                    }
                    this.zaa = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
