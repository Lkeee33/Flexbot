package com.google.android.play.core.splitinstall.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.play.core.splitinstall.zzba;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.play:feature-delivery@@2.1.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class zzbm implements zzbo, IInterface {
    public final IBinder zza;

    public zzbm(IBinder iBinder) {
        this.zza = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.zza;
    }

    public final void zzb(Parcel parcel, int i2) throws RemoteException {
        try {
            this.zza.transact(i2, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzbo
    public final void zzc(String str, int i2, Bundle bundle, com.google.android.play.core.splitinstall.zzat zzatVar) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken("com.google.android.play.core.splitinstall.protocol.ISplitInstallService");
        parcelObtain.writeString(str);
        parcelObtain.writeInt(i2);
        zzm.zzc(parcelObtain, bundle);
        parcelObtain.writeStrongBinder(zzatVar);
        zzb(parcelObtain, 4);
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzbo
    public final void zzh(String str, int i2, com.google.android.play.core.splitinstall.zzay zzayVar) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken("com.google.android.play.core.splitinstall.protocol.ISplitInstallService");
        parcelObtain.writeString(str);
        parcelObtain.writeInt(i2);
        int i3 = zzm.zza;
        parcelObtain.writeStrongBinder(zzayVar);
        zzb(parcelObtain, 5);
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzbo
    public final void zzj(String str, ArrayList arrayList, Bundle bundle, zzba zzbaVar) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken("com.google.android.play.core.splitinstall.protocol.ISplitInstallService");
        parcelObtain.writeString(str);
        parcelObtain.writeTypedList(arrayList);
        zzm.zzc(parcelObtain, bundle);
        parcelObtain.writeStrongBinder(zzbaVar);
        zzb(parcelObtain, 2);
    }
}
