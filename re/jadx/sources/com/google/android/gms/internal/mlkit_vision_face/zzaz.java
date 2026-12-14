package com.google.android.gms.internal.mlkit_vision_face;

import java.util.AbstractMap;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-face-detection@@17.1.0 */
/* JADX INFO: loaded from: classes10.dex */
public abstract class zzaz implements Iterator {
    public final /* synthetic */ int $r8$classId = 1;
    public int zzb;
    public int zzc;
    public int zzd;
    public final /* synthetic */ AbstractMap zze;

    public zzaz(com.google.android.gms.internal.mlkit_vision_barcode.zzci zzciVar) {
        this.zze = zzciVar;
        this.zzb = zzciVar.zzf;
        this.zzc = zzciVar.isEmpty() ? -1 : 0;
        this.zzd = -1;
    }

    public zzaz(zzbd zzbdVar) {
        this.zze = zzbdVar;
        this.zzb = zzbdVar.zzf;
        this.zzc = zzbdVar.isEmpty() ? -1 : 0;
        this.zzd = -1;
    }

    public zzaz(com.google.android.gms.internal.mlkit_vision_text_common.zzba zzbaVar) {
        this.zze = zzbaVar;
        this.zzb = zzbaVar.zzf;
        this.zzc = zzbaVar.isEmpty() ? -1 : 0;
        this.zzd = -1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.$r8$classId) {
            case 0:
                return this.zzc >= 0;
            case 1:
                return this.zzc >= 0;
            default:
                return this.zzc >= 0;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.$r8$classId) {
            case 0:
                zzbd zzbdVar = (zzbd) this.zze;
                if (zzbdVar.zzf != this.zzb) {
                    throw new ConcurrentModificationException();
                }
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                int i2 = this.zzc;
                this.zzd = i2;
                Object objZza = zza(i2);
                int i3 = this.zzc + 1;
                if (i3 >= zzbdVar.zzg) {
                    i3 = -1;
                }
                this.zzc = i3;
                return objZza;
            case 1:
                com.google.android.gms.internal.mlkit_vision_barcode.zzci zzciVar = (com.google.android.gms.internal.mlkit_vision_barcode.zzci) this.zze;
                if (zzciVar.zzf != this.zzb) {
                    throw new ConcurrentModificationException();
                }
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                int i4 = this.zzc;
                this.zzd = i4;
                Object objZza2 = zza(i4);
                int i5 = this.zzc + 1;
                if (i5 >= zzciVar.zzg) {
                    i5 = -1;
                }
                this.zzc = i5;
                return objZza2;
            default:
                com.google.android.gms.internal.mlkit_vision_text_common.zzba zzbaVar = (com.google.android.gms.internal.mlkit_vision_text_common.zzba) this.zze;
                if (zzbaVar.zzf != this.zzb) {
                    throw new ConcurrentModificationException();
                }
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                int i6 = this.zzc;
                this.zzd = i6;
                Object objZza3 = zza(i6);
                int i7 = this.zzc + 1;
                if (i7 >= zzbaVar.zzg) {
                    i7 = -1;
                }
                this.zzc = i7;
                return objZza3;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.$r8$classId) {
            case 0:
                zzbd zzbdVar = (zzbd) this.zze;
                if (zzbdVar.zzf != this.zzb) {
                    throw new ConcurrentModificationException();
                }
                zzab.zzd(this.zzd >= 0, "no calls to next() since the last call to remove()");
                this.zzb += 32;
                zzbdVar.remove(zzbd.zzg(zzbdVar, this.zzd));
                this.zzc--;
                this.zzd = -1;
                return;
            case 1:
                com.google.android.gms.internal.mlkit_vision_barcode.zzci zzciVar = (com.google.android.gms.internal.mlkit_vision_barcode.zzci) this.zze;
                if (zzciVar.zzf != this.zzb) {
                    throw new ConcurrentModificationException();
                }
                com.google.android.gms.internal.mlkit_vision_barcode.zzaz.zzf(this.zzd >= 0, "no calls to next() since the last call to remove()");
                this.zzb += 32;
                zzciVar.remove(com.google.android.gms.internal.mlkit_vision_barcode.zzci.zzg(zzciVar, this.zzd));
                this.zzc--;
                this.zzd = -1;
                return;
            default:
                com.google.android.gms.internal.mlkit_vision_text_common.zzba zzbaVar = (com.google.android.gms.internal.mlkit_vision_text_common.zzba) this.zze;
                if (zzbaVar.zzf != this.zzb) {
                    throw new ConcurrentModificationException();
                }
                com.google.android.gms.internal.mlkit_vision_text_common.zzx.zzd(this.zzd >= 0, "no calls to next() since the last call to remove()");
                this.zzb += 32;
                zzbaVar.remove(com.google.android.gms.internal.mlkit_vision_text_common.zzba.zzg(zzbaVar, this.zzd));
                this.zzc--;
                this.zzd = -1;
                return;
        }
    }

    public abstract Object zza(int i2);
}
