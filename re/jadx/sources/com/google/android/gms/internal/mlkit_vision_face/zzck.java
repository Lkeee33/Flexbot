package com.google.android.gms.internal.mlkit_vision_face;

import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-face-detection@@17.1.0 */
/* JADX INFO: loaded from: classes10.dex */
public abstract class zzck implements Iterator {
    public final /* synthetic */ int $r8$classId;
    public final Iterator zza;

    public zzck(Iterator it, int i2) {
        this.$r8$classId = i2;
        switch (i2) {
            case 1:
                it.getClass();
                this.zza = it;
                break;
            case 2:
                it.getClass();
                this.zza = it;
                break;
            default:
                it.getClass();
                this.zza = it;
                break;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.$r8$classId) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.zza.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.$r8$classId) {
            case 0:
                break;
            case 1:
                break;
        }
        return zza(this.zza.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.$r8$classId) {
            case 0:
                this.zza.remove();
                break;
            case 1:
                this.zza.remove();
                break;
            default:
                this.zza.remove();
                break;
        }
    }

    public abstract Object zza(Object obj);
}
