package com.google.mlkit.common.sdkinternal;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import java.util.HashMap;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes15.dex */
public abstract class LazyInstanceMap<K, V> {

    @GuardedBy("instances")
    public final HashMap zza = new HashMap();

    @NonNull
    public abstract V create(@NonNull K k2);

    @NonNull
    public final V get(@NonNull K k2) {
        synchronized (this.zza) {
            try {
                if (this.zza.containsKey(k2)) {
                    return (V) this.zza.get(k2);
                }
                V vCreate = create(k2);
                this.zza.put(k2, vCreate);
                return vCreate;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
