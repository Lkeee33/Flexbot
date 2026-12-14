package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes8.dex */
public abstract class zzak extends zzb implements zzaj {
    public zzak() {
        super("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
    }

    @Override // com.google.android.gms.internal.location.zzb
    public final boolean dispatchTransaction(Parcel parcel, int i2) throws RemoteException {
        if (i2 != 1) {
            return false;
        }
        zza((zzad) zzc.zza(parcel, zzad.CREATOR));
        return true;
    }
}
