package com.google.android.gms.vision.face.internal.client;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes10.dex */
public final class zzl extends com.google.android.gms.internal.vision.zza implements zzj {
    @Override // com.google.android.gms.vision.face.internal.client.zzj
    public final zzg newFaceDetector(IObjectWrapper iObjectWrapper, zze zzeVar) throws RemoteException {
        zzg zziVar;
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.zzb);
        com.google.android.gms.internal.vision.zzc.zza(parcelObtain, iObjectWrapper);
        com.google.android.gms.internal.vision.zzc.zza(parcelObtain, zzeVar);
        Parcel parcelZza = zza(parcelObtain);
        IBinder strongBinder = parcelZza.readStrongBinder();
        if (strongBinder == null) {
            zziVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetector");
            zziVar = iInterfaceQueryLocalInterface instanceof zzg ? (zzg) iInterfaceQueryLocalInterface : new zzi(strongBinder, "com.google.android.gms.vision.face.internal.client.INativeFaceDetector");
        }
        parcelZza.recycle();
        return zziVar;
    }
}
