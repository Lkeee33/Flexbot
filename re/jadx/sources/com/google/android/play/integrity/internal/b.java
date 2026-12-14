package com.google.android.play.integrity.internal;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.play.core.integrity.at;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.2.0 */
/* JADX INFO: loaded from: classes12.dex */
public class b extends Binder implements IInterface {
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
        j jVar = (j) this;
        if (i2 == 2) {
            Bundle bundle = (Bundle) c.a(parcel, Bundle.CREATOR);
            c.b(parcel);
            jVar.e(bundle);
            return true;
        }
        if (i2 == 3) {
            Bundle bundle2 = (Bundle) c.a(parcel, Bundle.CREATOR);
            c.b(parcel);
            jVar.c(bundle2);
            return true;
        }
        if (i2 == 4) {
            c.b(parcel);
            at atVar = (at) jVar;
            atVar.f3247b.f3251a.v(atVar.f3246a);
            return true;
        }
        if (i2 != 5) {
            return false;
        }
        c.b(parcel);
        at atVar2 = (at) jVar;
        atVar2.f3247b.f3251a.v(atVar2.f3246a);
        return true;
    }
}
