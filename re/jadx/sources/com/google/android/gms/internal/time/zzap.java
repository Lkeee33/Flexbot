package com.google.android.gms.internal.time;

import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.TaskUtil;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public abstract class zzap extends zzb implements IInterface {
    public zzap() {
        super("com.google.android.gms.time.trustedtime.internal.IOnLatestTimeSignalCallback");
    }

    @Override // com.google.android.gms.internal.time.zzb
    public final boolean zza(Parcel parcel, int i2) throws RemoteException {
        if (i2 != 1) {
            return false;
        }
        Status status = (Status) zzc.zza(parcel, Status.CREATOR);
        zzq zzqVar = (zzq) zzc.zza(parcel, zzq.CREATOR);
        zzc.zzb(parcel);
        TaskUtil.setResultOrApiException(status, zzqVar, ((zzaf) this).zza);
        return true;
    }
}
