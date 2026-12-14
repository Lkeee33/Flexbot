package com.google.android.gms.location;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.location.zzat;
import com.google.android.gms.internal.location.zzau;
import com.google.android.gms.internal.location.zzav;

/* JADX INFO: loaded from: classes10.dex */
public abstract class zzv extends com.google.android.gms.internal.location.zzb implements zzu {
    public zzv() {
        super("com.google.android.gms.location.ILocationCallback");
    }

    public static zzu zzb(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
        return iInterfaceQueryLocalInterface instanceof zzu ? (zzu) iInterfaceQueryLocalInterface : new zzw(iBinder, "com.google.android.gms.location.ILocationCallback");
    }

    @Override // com.google.android.gms.internal.location.zzb
    public final boolean dispatchTransaction(Parcel parcel, int i2) throws RemoteException {
        if (i2 == 1) {
            final zzau zzauVar = new zzau((LocationResult) com.google.android.gms.internal.location.zzc.zza(parcel, LocationResult.CREATOR));
            final ListenerHolder<LocationCallback> listenerHolder = ((zzat) this).zzda;
            listenerHolder.getClass();
            Preconditions.checkNotNull(zzauVar, "Notifier must not be null");
            listenerHolder.zaa.execute(new Runnable() { // from class: com.google.android.gms.common.api.internal.zacb
                @Override // java.lang.Runnable
                public final void run() {
                    ListenerHolder listenerHolder2 = listenerHolder;
                    ListenerHolder.Notifier notifier = zzauVar;
                    Object obj = listenerHolder2.zab;
                    if (obj == null) {
                        return;
                    }
                    notifier.notifyListener(obj);
                }
            });
            return true;
        }
        if (i2 != 2) {
            return false;
        }
        final zzav zzavVar = new zzav((LocationAvailability) com.google.android.gms.internal.location.zzc.zza(parcel, LocationAvailability.CREATOR));
        final ListenerHolder<LocationCallback> listenerHolder2 = ((zzat) this).zzda;
        listenerHolder2.getClass();
        Preconditions.checkNotNull(zzavVar, "Notifier must not be null");
        listenerHolder2.zaa.execute(new Runnable() { // from class: com.google.android.gms.common.api.internal.zacb
            @Override // java.lang.Runnable
            public final void run() {
                ListenerHolder listenerHolder3 = listenerHolder2;
                ListenerHolder.Notifier notifier = zzavVar;
                Object obj = listenerHolder3.zab;
                if (obj == null) {
                    return;
                }
                notifier.notifyListener(obj);
            }
        });
        return true;
    }
}
