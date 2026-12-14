package com.google.android.gms.internal.time;

import com.google.android.gms.time.trustedtime.OnNewTimeSignalAvailableListener;
import com.google.android.gms.time.trustedtime.TimeSignal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzs extends zzbb {
    @Override // com.google.android.gms.internal.time.zzbb
    public final /* synthetic */ void zza(Object obj, Object obj2) {
        ((OnNewTimeSignalAvailableListener) obj).onNewTimeSignalAvailable((TimeSignal) obj2);
    }
}
