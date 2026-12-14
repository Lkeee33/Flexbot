package com.google.android.gms.internal.vision;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.vision.face.internal.client.zzg;
import com.google.android.gms.vision.face.internal.client.zzk;

/* JADX INFO: loaded from: classes10.dex */
public class zzb extends Binder implements IInterface {
    private static zzd zzc;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        boolean zOnTransact;
        if (i2 > 16777215) {
            zOnTransact = super.onTransact(i2, parcel, parcel2, i3);
        } else {
            parcel.enforceInterface(getInterfaceDescriptor());
            zOnTransact = false;
        }
        if (zOnTransact) {
            return true;
        }
        zzk zzkVar = (zzk) this;
        if (i2 != 1) {
            return false;
        }
        zzg zzgVarNewFaceDetector = zzkVar.newFaceDetector(IObjectWrapper.Stub.asInterface(parcel.readStrongBinder()), (com.google.android.gms.vision.face.internal.client.zze) zzc.zza(parcel, com.google.android.gms.vision.face.internal.client.zze.CREATOR));
        parcel2.writeNoException();
        zzc.zza(parcel2, zzgVarNewFaceDetector);
        return true;
    }
}
