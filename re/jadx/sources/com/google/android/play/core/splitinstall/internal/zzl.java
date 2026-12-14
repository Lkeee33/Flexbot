package com.google.android.play.core.splitinstall.internal;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.core.splitinstall.SplitInstallException;

/* JADX INFO: compiled from: com.google.android.play:feature-delivery@@2.1.0 */
/* JADX INFO: loaded from: classes12.dex */
public class zzl extends Binder implements IInterface {
    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        if (i2 <= 16777215) {
            parcel.enforceInterface(getInterfaceDescriptor());
        } else if (super.onTransact(i2, parcel, parcel2, i3)) {
            return true;
        }
        zzbp zzbpVar = (zzbp) this;
        switch (i2) {
            case 2:
                int i4 = parcel.readInt();
                Bundle bundle = (Bundle) zzm.zza(parcel, Bundle.CREATOR);
                zzm.zzb(parcel);
                zzbpVar.zzi(i4, bundle);
                return true;
            case 3:
                int i5 = parcel.readInt();
                zzm.zzb(parcel);
                com.google.android.play.core.splitinstall.zzbb zzbbVar = (com.google.android.play.core.splitinstall.zzbb) zzbpVar;
                zzbbVar.zzb.zza.zzu(zzbbVar.zza);
                com.google.android.play.core.splitinstall.zzbc.zzb.zzd("onCompleteInstall(%d)", Integer.valueOf(i5));
                return true;
            case 4:
                int i6 = parcel.readInt();
                Bundle bundle2 = (Bundle) zzm.zza(parcel, Bundle.CREATOR);
                zzm.zzb(parcel);
                zzbpVar.zzb(i6, bundle2);
                return true;
            case 5:
                int i7 = parcel.readInt();
                Bundle bundle3 = (Bundle) zzm.zza(parcel, Bundle.CREATOR);
                zzm.zzb(parcel);
                zzbpVar.zzg(i7, bundle3);
                return true;
            case 6:
                Bundle bundle4 = (Bundle) zzm.zza(parcel, Bundle.CREATOR);
                zzm.zzb(parcel);
                com.google.android.play.core.splitinstall.zzbb zzbbVar2 = (com.google.android.play.core.splitinstall.zzbb) zzbpVar;
                zzaf zzafVar = zzbbVar2.zzb.zza;
                TaskCompletionSource taskCompletionSource = zzbbVar2.zza;
                zzafVar.zzu(taskCompletionSource);
                int i8 = bundle4.getInt("error_code");
                com.google.android.play.core.splitinstall.zzbc.zzb.zzb("onError(%d)", Integer.valueOf(i8));
                taskCompletionSource.trySetException(new SplitInstallException(i8));
                return true;
            case 7:
                parcel.createTypedArrayList(Bundle.CREATOR);
                zzm.zzb(parcel);
                com.google.android.play.core.splitinstall.zzbb zzbbVar3 = (com.google.android.play.core.splitinstall.zzbb) zzbpVar;
                zzbbVar3.zzb.zza.zzu(zzbbVar3.zza);
                com.google.android.play.core.splitinstall.zzbc.zzb.zzd("onGetSessionStates", new Object[0]);
                return true;
            case 8:
                zzm.zzb(parcel);
                com.google.android.play.core.splitinstall.zzbb zzbbVar4 = (com.google.android.play.core.splitinstall.zzbb) zzbpVar;
                zzbbVar4.zzb.zza.zzu(zzbbVar4.zza);
                com.google.android.play.core.splitinstall.zzbc.zzb.zzd("onDeferredUninstall", new Object[0]);
                return true;
            case 9:
                zzm.zzb(parcel);
                com.google.android.play.core.splitinstall.zzbb zzbbVar5 = (com.google.android.play.core.splitinstall.zzbb) zzbpVar;
                zzbbVar5.zzb.zza.zzu(zzbbVar5.zza);
                com.google.android.play.core.splitinstall.zzbc.zzb.zzd("onDeferredInstall", new Object[0]);
                return true;
            case 10:
                zzm.zzb(parcel);
                com.google.android.play.core.splitinstall.zzbb zzbbVar6 = (com.google.android.play.core.splitinstall.zzbb) zzbpVar;
                zzbbVar6.zzb.zza.zzu(zzbbVar6.zza);
                com.google.android.play.core.splitinstall.zzbc.zzb.zzd("onGetSplitsForAppUpdate", new Object[0]);
                return true;
            case 11:
                zzm.zzb(parcel);
                com.google.android.play.core.splitinstall.zzbb zzbbVar7 = (com.google.android.play.core.splitinstall.zzbb) zzbpVar;
                zzbbVar7.zzb.zza.zzu(zzbbVar7.zza);
                com.google.android.play.core.splitinstall.zzbc.zzb.zzd("onCompleteInstallForAppUpdate", new Object[0]);
                return true;
            case 12:
                zzm.zzb(parcel);
                com.google.android.play.core.splitinstall.zzbb zzbbVar8 = (com.google.android.play.core.splitinstall.zzbb) zzbpVar;
                zzbbVar8.zzb.zza.zzu(zzbbVar8.zza);
                com.google.android.play.core.splitinstall.zzbc.zzb.zzd("onDeferredLanguageInstall", new Object[0]);
                return true;
            case 13:
                zzm.zzb(parcel);
                com.google.android.play.core.splitinstall.zzbb zzbbVar9 = (com.google.android.play.core.splitinstall.zzbb) zzbpVar;
                zzbbVar9.zzb.zza.zzu(zzbbVar9.zza);
                com.google.android.play.core.splitinstall.zzbc.zzb.zzd("onDeferredLanguageUninstall", new Object[0]);
                return true;
            default:
                return false;
        }
    }
}
