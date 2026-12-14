package com.google.android.play.core.splitinstall.internal;

import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.play.core.splitinstall.zzba;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.play:feature-delivery@@2.1.0 */
/* JADX INFO: loaded from: classes12.dex */
public interface zzbo extends IInterface {
    void zzc(String str, int i2, Bundle bundle, com.google.android.play.core.splitinstall.zzat zzatVar) throws RemoteException;

    void zzh(String str, int i2, com.google.android.play.core.splitinstall.zzay zzayVar) throws RemoteException;

    void zzj(String str, ArrayList arrayList, Bundle bundle, zzba zzbaVar) throws RemoteException;
}
