package com.google.android.gms.internal.clearcut;

import android.content.SharedPreferences;
import android.util.Log;

/* JADX INFO: loaded from: classes8.dex */
public final class zzak extends zzae<String> {
    @Override // com.google.android.gms.internal.clearcut.zzae
    public final String zza(SharedPreferences sharedPreferences) {
        String str = this.zzds;
        try {
            return sharedPreferences.getString(str, null);
        } catch (ClassCastException e2) {
            String strValueOf = String.valueOf(str);
            Log.e("PhenotypeFlag", strValueOf.length() != 0 ? "Invalid string value in SharedPreferences for ".concat(strValueOf) : new String("Invalid string value in SharedPreferences for "), e2);
            return null;
        }
    }

    @Override // com.google.android.gms.internal.clearcut.zzae
    public final /* synthetic */ String zzb(String str) {
        return str;
    }
}
