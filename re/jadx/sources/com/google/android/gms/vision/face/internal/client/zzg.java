package com.google.android.gms.vision.face.internal.client;

import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.vision.zzn;

/* JADX INFO: loaded from: classes10.dex */
public interface zzg extends IInterface {
    FaceParcel[] zzc(IObjectWrapper iObjectWrapper, zzn zznVar) throws RemoteException;

    void zzn() throws RemoteException;
}
