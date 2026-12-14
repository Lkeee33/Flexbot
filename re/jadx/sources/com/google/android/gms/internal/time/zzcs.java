package com.google.android.gms.internal.time;

import androidx.camera.core.impl.utils.Exif$$ExternalSyntheticOutline0;
import com.fasterxml.jackson.databind.util.StdDateFormat;
import com.google.android.gms.internal.time.zzdn;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public abstract class zzcs<API extends zzdn<API>> {
    public final zzep zza;

    public zzcs(zzep zzepVar) {
        this.zza = zzepVar;
    }

    private static void zzb(String str, zzen zzenVar) {
        StringBuilder sb = new StringBuilder();
        zzdf zzdfVar = (zzdf) zzenVar;
        sb.append(new SimpleDateFormat(StdDateFormat.DATE_FORMAT_STR_ISO8601).format(new Date(TimeUnit.NANOSECONDS.toMillis(zzdfVar.zzc))));
        sb.append(": logging error [");
        zzdh zzdhVar = zzdfVar.zze;
        if (zzdhVar == null) {
            throw new IllegalStateException("cannot request log site information prior to postProcess()");
        }
        zzeo.zza(1, zzdhVar, sb);
        sb.append("]: ");
        sb.append(str);
        System.err.println(sb);
        System.err.flush();
    }

    public final void zzd(zzdf zzdfVar) {
        zzep zzepVar = this.zza;
        try {
            zzhh zzhhVarZzc = zzhh.zzc();
            try {
                if (zzhhVarZzc.zzb <= 100) {
                    zzepVar.zzb(zzdfVar);
                } else {
                    zzb("unbounded recursion in log statement", zzdfVar);
                }
                zzhhVarZzc.close();
            } catch (Throwable th) {
                if (zzhhVarZzc != null) {
                    try {
                        zzhhVarZzc.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (RuntimeException e2) {
            try {
                zzepVar.zza(e2, zzdfVar);
            } catch (RuntimeException e3) {
                zzb(Exif$$ExternalSyntheticOutline0.m(e3.getClass().getName(), ": ", e3.getMessage()), zzdfVar);
                try {
                    e3.printStackTrace(System.err);
                } catch (RuntimeException unused) {
                }
            }
        }
    }
}
