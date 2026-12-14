package com.google.android.gms.vision.face.internal.client;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes10.dex */
public abstract class zzk extends com.google.android.gms.internal.vision.zzb implements zzj {
    public zzk() {
        attachInterface(this, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
    }

    public static zzj asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
        return iInterfaceQueryLocalInterface instanceof zzj ? (zzj) iInterfaceQueryLocalInterface : new zzl(iBinder, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
    }
}
