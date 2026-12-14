package com.google.android.gms.internal.location;

import android.location.Location;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes8.dex */
public final class zzap extends zza implements zzao {
    @Override // com.google.android.gms.internal.location.zzao
    public final Location zza(String str) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.zzb);
        parcelObtain.writeString(str);
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            try {
                this.zza.transact(21, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                parcelObtain.recycle();
                Location location = (Location) zzc.zza(parcelObtain2, Location.CREATOR);
                parcelObtain2.recycle();
                return location;
            } catch (RuntimeException e2) {
                parcelObtain2.recycle();
                throw e2;
            }
        } catch (Throwable th) {
            parcelObtain.recycle();
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.location.zzao
    public final void zza(zzbf zzbfVar) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.zzb);
        zzc.zza(parcelObtain, zzbfVar);
        transactAndReadExceptionReturnVoid(parcelObtain, 59);
    }

    @Override // com.google.android.gms.internal.location.zzao
    public final void zza(zzo zzoVar) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.zzb);
        zzc.zza(parcelObtain, zzoVar);
        transactAndReadExceptionReturnVoid(parcelObtain, 75);
    }
}
