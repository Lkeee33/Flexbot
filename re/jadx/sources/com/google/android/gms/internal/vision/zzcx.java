package com.google.android.gms.internal.vision;

import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes10.dex */
public final class zzcx extends zzcu {
    public final zzcv zzlw = new zzcv();

    @Override // com.google.android.gms.internal.vision.zzcu
    public final void zza(Throwable th) {
        th.printStackTrace();
        zzcv zzcvVar = this.zzlw;
        ConcurrentHashMap<zzcw, List<Throwable>> concurrentHashMap = zzcvVar.zzlt;
        ReferenceQueue<Throwable> referenceQueue = zzcvVar.zzlu;
        for (Reference<? extends Throwable> referencePoll = referenceQueue.poll(); referencePoll != null; referencePoll = referenceQueue.poll()) {
            concurrentHashMap.remove(referencePoll);
        }
        List<Throwable> list = concurrentHashMap.get(new zzcw(th));
        if (list == null) {
            return;
        }
        synchronized (list) {
            try {
                for (Throwable th2 : list) {
                    System.err.print("Suppressed: ");
                    th2.printStackTrace();
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
