package com.google.android.play.core.splitinstall;

import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.play:feature-delivery@@2.1.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class zzay extends zzbb {
    @Override // com.google.android.play.core.splitinstall.zzbb, com.google.android.play.core.splitinstall.internal.zzbq
    public final void zzg(int i2, Bundle bundle) throws RemoteException {
        super.zzg(i2, bundle);
        this.zza.trySetResult(SplitInstallSessionState.zzd(bundle));
    }
}
