package com.google.mlkit.common.sdkinternal;

import androidx.annotation.NonNull;
import java.lang.ref.ReferenceQueue;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes15.dex */
public class Cleaner {
    public final ReferenceQueue zza = new ReferenceQueue();
    public final Set zzb = Collections.synchronizedSet(new HashSet());

    private Cleaner() {
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.google.mlkit.common.sdkinternal.zza] */
    @NonNull
    public static Cleaner create() {
        Cleaner cleaner = new Cleaner();
        ?? r1 = new Runnable() { // from class: com.google.mlkit.common.sdkinternal.zza
            @Override // java.lang.Runnable
            public final void run() {
            }
        };
        final ReferenceQueue referenceQueue = cleaner.zza;
        final Set set = cleaner.zzb;
        set.add(new zzd(cleaner, referenceQueue, set, r1));
        Thread thread = new Thread(new Runnable() { // from class: com.google.mlkit.common.sdkinternal.zzb
            @Override // java.lang.Runnable
            public final void run() {
                ReferenceQueue referenceQueue2 = referenceQueue;
                while (!set.isEmpty()) {
                    try {
                        zzd zzdVar = (zzd) referenceQueue2.remove();
                        if (zzdVar.zza.remove(zzdVar)) {
                            zzdVar.clear();
                            zzdVar.zzb.getClass();
                        }
                    } catch (InterruptedException unused) {
                    }
                }
            }
        }, "MlKitCleaner");
        thread.setDaemon(true);
        thread.start();
        return cleaner;
    }
}
