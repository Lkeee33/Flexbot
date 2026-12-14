package com.google.android.gms.internal.clearcut;

import android.content.SharedPreferences;
import android.util.Base64;
import android.util.Log;
import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public final class zzal extends zzae {
    public final Object lock;
    public String zzec;
    public zzgw$zza zzed;
    public final /* synthetic */ zzan zzee;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzal(zzao zzaoVar, String str, Object obj, zzan zzanVar) {
        super(zzaoVar, str, obj);
        this.zzee = zzanVar;
        this.lock = new Object();
    }

    @Override // com.google.android.gms.internal.clearcut.zzae
    public final Object zza(SharedPreferences sharedPreferences) {
        String str = this.zzds;
        try {
            return zzb(sharedPreferences.getString(str, ""));
        } catch (ClassCastException e2) {
            String strValueOf = String.valueOf(str);
            Log.e("PhenotypeFlag", strValueOf.length() != 0 ? "Invalid byte[] value in SharedPreferences for ".concat(strValueOf) : new String("Invalid byte[] value in SharedPreferences for "), e2);
            return null;
        }
    }

    @Override // com.google.android.gms.internal.clearcut.zzae
    public final Object zzb(String str) {
        zzgw$zza zzgw_zza;
        try {
            synchronized (this.lock) {
                try {
                    if (!str.equals(this.zzec)) {
                        zzan zzanVar = this.zzee;
                        byte[] bArrDecode = Base64.decode(str, 3);
                        ((zzq) zzanVar).getClass();
                        zzgw$zza zzgw_zzaZzi = zzgw$zza.zzi(bArrDecode);
                        this.zzec = str;
                        this.zzed = zzgw_zzaZzi;
                    }
                    zzgw_zza = this.zzed;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return zzgw_zza;
        } catch (IOException | IllegalArgumentException unused) {
            String str2 = this.zzds;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + String.valueOf(str2).length() + 27);
            sb.append("Invalid byte[] value for ");
            sb.append(str2);
            sb.append(": ");
            sb.append(str);
            Log.e("PhenotypeFlag", sb.toString());
            return null;
        }
    }
}
