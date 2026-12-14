package com.google.android.play.integrity.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.play.core.integrity.au;
import com.google.android.play.core.integrity.av;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.2.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class g extends a implements i {
    @Override // com.google.android.play.integrity.internal.i
    public final void c(Bundle bundle, au auVar) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f3279b);
        c.c(parcelObtain, bundle);
        parcelObtain.writeStrongBinder(auVar);
        try {
            this.f3278a.transact(3, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // com.google.android.play.integrity.internal.i
    public final void d(Bundle bundle, av avVar) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f3279b);
        c.c(parcelObtain, bundle);
        parcelObtain.writeStrongBinder(avVar);
        try {
            this.f3278a.transact(2, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }
}
