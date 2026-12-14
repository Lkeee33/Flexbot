package com.google.android.gms.internal.vision;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes10.dex */
public final class zzcw extends WeakReference<Throwable> {
    public final int zzlv;

    public zzcw(Throwable th) {
        super(th, null);
        if (th == null) {
            throw new NullPointerException("The referent cannot be null");
        }
        this.zzlv = System.identityHashCode(th);
    }

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass() == zzcw.class) {
            if (this == obj) {
                return true;
            }
            zzcw zzcwVar = (zzcw) obj;
            if (this.zzlv == zzcwVar.zzlv && get() == zzcwVar.get()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.zzlv;
    }
}
