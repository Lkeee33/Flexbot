package com.google.android.gms.vision.clearcut;

import android.content.Context;
import android.util.Log;
import androidx.annotation.Keep;
import com.google.android.gms.clearcut.ClearcutLogger;
import com.google.android.gms.clearcut.ClearcutLogger.LogEventBuilder;
import com.google.android.gms.common.util.DefaultClock;
import com.google.android.gms.internal.clearcut.zzbe$$ExternalSyntheticOutline0;
import com.google.android.gms.internal.clearcut.zze;
import com.google.android.gms.internal.clearcut.zzp;
import com.google.android.gms.internal.vision.zzct;
import com.google.android.gms.internal.vision.zzdu;
import com.google.android.gms.internal.vision.zzjt;
import com.google.android.gms.internal.vision.zzju;
import com.google.android.gms.vision.L;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public class VisionClearcutLogger {
    private final ClearcutLogger zzbw;
    private boolean zzbx = true;

    public VisionClearcutLogger(Context context) {
        this.zzbw = new ClearcutLogger(context, "VISION", false, zze.zzb(context), DefaultClock.getInstance(), new zzp(context));
    }

    public final void zzb(int i2, zzdu zzduVar) {
        int iZzt = zzduVar.zzt();
        zzduVar.zzadp = iZzt;
        byte[] bArr = new byte[iZzt];
        zzjt.zza(zzduVar, bArr, 0, iZzt);
        if (i2 < 0 || i2 > 3) {
            String strM = zzbe$$ExternalSyntheticOutline0.m(31, i2, "Illegal event code: ");
            Object[] objArr = new Object[0];
            if (L.isLoggable(4)) {
                Log.i("Vision", String.format(strM, objArr));
                return;
            }
            return;
        }
        try {
            if (this.zzbx) {
                ClearcutLogger clearcutLogger = this.zzbw;
                clearcutLogger.getClass();
                ClearcutLogger.LogEventBuilder logEventBuilder = clearcutLogger.new LogEventBuilder(bArr);
                logEventBuilder.zzaa.zzbji = i2;
                logEventBuilder.log();
                return;
            }
            zzdu zzduVar2 = new zzdu();
            try {
                zzjt.zza(zzduVar2, bArr);
                L.zzc("Would have logged:\n%s", zzju.zzb(zzduVar2));
            } catch (Exception e2) {
                L.zza(e2, "Parsing error", new Object[0]);
            }
        } catch (Exception e3) {
            zzct.zza(e3);
            L.zza(e3, "Failed to log", new Object[0]);
        }
    }
}
