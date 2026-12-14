package com.google.android.gms.internal.vision;

import android.content.Context;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.vision.face.internal.client.zzg;
import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;

/* JADX INFO: loaded from: classes10.dex */
public abstract class zzm<T> {
    private static String PREFIX = "com.google.android.gms.vision.dynamite";
    public final String zzdh;
    public final String zzdi;
    public zzg zzdk;
    public final Context zze;
    public final Object lock = new Object();
    public boolean zzdj = false;

    public zzm(Context context) {
        this.zze = context;
        String str = PREFIX;
        StringBuilder sb = new StringBuilder(OptionalModuleUtils.FACE.length() + String.valueOf(str).length() + 1);
        sb.append(str);
        sb.append(".face");
        this.zzdh = sb.toString();
        this.zzdi = PREFIX;
    }

    public final boolean isOperational() {
        return zzq() != null;
    }

    public abstract zzg zza(DynamiteModule dynamiteModule, Context context) throws RemoteException, DynamiteModule.LoadingException;

    public final T zzq() {
        DynamiteModule dynamiteModuleLoad;
        synchronized (this.lock) {
            T t2 = (T) this.zzdk;
            try {
                if (t2 != null) {
                    return t2;
                }
                try {
                    try {
                        dynamiteModuleLoad = DynamiteModule.load(this.zze, DynamiteModule.PREFER_HIGHEST_OR_REMOTE_VERSION, this.zzdh);
                    } catch (DynamiteModule.LoadingException e2) {
                        Log.e("FaceNativeHandle", "Error Loading module", e2);
                        dynamiteModuleLoad = null;
                    }
                } catch (DynamiteModule.LoadingException unused) {
                    dynamiteModuleLoad = DynamiteModule.load(this.zze, DynamiteModule.PREFER_HIGHEST_OR_REMOTE_VERSION, this.zzdi);
                }
                if (dynamiteModuleLoad != null) {
                    this.zzdk = zza(dynamiteModuleLoad, this.zze);
                }
            } catch (RemoteException | DynamiteModule.LoadingException e3) {
                Log.e("FaceNativeHandle", "Error creating remote native handle", e3);
            }
            boolean z2 = this.zzdj;
            if (!z2 && this.zzdk == null) {
                Log.w("FaceNativeHandle", "Native handle not yet available. Reverting to no-op handle.");
                this.zzdj = true;
            } else if (z2 && this.zzdk != null) {
                Log.w("FaceNativeHandle", "Native handle is now available.");
            }
            return (T) this.zzdk;
        }
    }
}
