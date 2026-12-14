package com.google.android.play.core.appupdate;

import android.content.Context;
import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import com.google.android.play.core.appupdate.internal.zzae;
import com.google.android.play.core.appupdate.internal.zzaf;

/* JADX INFO: compiled from: com.google.android.play:app-update@@2.1.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class zzk implements zzaf {
    public final Object zza;

    public zzk(zzi zziVar) {
        this.zza = zziVar;
    }

    public zzk(String str) {
        this.zza = str.concat("_");
    }

    public String getFor(Object obj) {
        String string = obj.toString();
        if (string != null && string.length() != 0) {
            int length = string.length();
            int iCharCount = 0;
            while (iCharCount < length) {
                int iCodePointAt = string.codePointAt(iCharCount);
                if (Character.isLetterOrDigit(iCodePointAt)) {
                    iCharCount += Character.charCount(iCodePointAt);
                }
            }
            return ((String) this.zza) + obj;
        }
        throw new IllegalArgumentException(TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Invalid key: ", string));
    }

    @Override // com.google.android.play.core.appupdate.internal.zzaf
    public Object zza() {
        Context context = (Context) ((zzi) this.zza).zza;
        zzae.zza(context);
        return context;
    }
}
