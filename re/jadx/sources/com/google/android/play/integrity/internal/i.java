package com.google.android.play.integrity.internal;

import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.play.core.integrity.au;
import com.google.android.play.core.integrity.av;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.2.0 */
/* JADX INFO: loaded from: classes12.dex */
public interface i extends IInterface {
    void c(Bundle bundle, au auVar) throws RemoteException;

    void d(Bundle bundle, av avVar) throws RemoteException;
}
