package com.google.android.gms.internal.mlkit_vision_face;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-face-detection@@17.1.0 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzno extends zzns {
    public String zza;
    public boolean zzb;
    public int zzc;
    public byte zzd;

    @Override // com.google.android.gms.internal.mlkit_vision_face.zzns
    public final zznq zzd() {
        String str;
        if (this.zzd == 3 && (str = this.zza) != null) {
            return new zznq(str, this.zzb, this.zzc);
        }
        StringBuilder sb = new StringBuilder();
        if (this.zza == null) {
            sb.append(" libraryName");
        }
        if ((this.zzd & 1) == 0) {
            sb.append(" enableFirelog");
        }
        if ((this.zzd & 2) == 0) {
            sb.append(" firelogEventType");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }
}
