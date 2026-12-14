package com.google.android.gms.internal.mlkit_vision_face;

import java.util.Arrays;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-face-detection@@17.1.0 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzv {
    public final String zza;
    public final zzu zzb;
    public zzu zzc;

    public /* synthetic */ zzv(String str) {
        zzu zzuVar = new zzu();
        this.zzb = zzuVar;
        this.zzc = zzuVar;
        this.zza = str;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(32);
        sb.append(this.zza);
        sb.append(AbstractJsonLexerKt.BEGIN_OBJ);
        zzu zzuVar = this.zzb.zzc;
        String str = "";
        while (zzuVar != null) {
            Object obj = zzuVar.zzb;
            sb.append(str);
            String str2 = zzuVar.zza;
            if (str2 != null) {
                sb.append(str2);
                sb.append('=');
            }
            if (obj == null || !obj.getClass().isArray()) {
                sb.append(obj);
            } else {
                String strDeepToString = Arrays.deepToString(new Object[]{obj});
                sb.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
            }
            zzuVar = zzuVar.zzc;
            str = ", ";
        }
        sb.append(AbstractJsonLexerKt.END_OBJ);
        return sb.toString();
    }

    public final void zza(String str, float f2) {
        String strValueOf = String.valueOf(f2);
        zzt zztVar = new zzt();
        this.zzc.zzc = zztVar;
        this.zzc = zztVar;
        zztVar.zzb = strValueOf;
        zztVar.zza = str;
    }

    public final void zzb(int i2, String str) {
        String strValueOf = String.valueOf(i2);
        zzt zztVar = new zzt();
        this.zzc.zzc = zztVar;
        this.zzc = zztVar;
        zztVar.zzb = strValueOf;
        zztVar.zza = str;
    }

    public final void zzc(Object obj, String str) {
        zzu zzuVar = new zzu();
        this.zzc.zzc = zzuVar;
        this.zzc = zzuVar;
        zzuVar.zzb = obj;
        zzuVar.zza = str;
    }
}
