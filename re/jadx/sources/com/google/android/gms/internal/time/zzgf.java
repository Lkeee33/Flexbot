package com.google.android.gms.internal.time;

import android.util.Log;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.logging.Level;

/* JADX INFO: compiled from: com.google.android.gms:play-services-time@@16.0.1 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzgf extends zzfs {
    private static final Set zza;
    private static final zzfb zzb;
    private static final zzgc zzc;
    public final String zzd;
    public final Level zze;
    public final Set zzf;
    public final zzfb zzg;

    static {
        Set setUnmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(zzdd.zza, zzeg.zza, zzeh.zza)));
        zza = setUnmodifiableSet;
        zzew zzewVarZza = zzfe.zza(setUnmodifiableSet);
        zzewVarZza.getClass();
        zzb = new zzex(zzewVarZza);
        zzc = new zzgc(Level.ALL, zza, zzb);
    }

    public /* synthetic */ zzgf(String str, Level level, Set set, zzfb zzfbVar) {
        super(str);
        this.zzd = zzfx.zza("", str, true);
        this.zze = level;
        this.zzf = set;
        this.zzg = zzfbVar;
    }

    public static zzgc zzf() {
        return zzc;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:28:0x006f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0078  */
    /* JADX WARN: Code duplicated, block: B:32:0x007e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0096  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d7  */
    public static void zzi(zzen zzenVar, String str, int i2, Level level, Set set, zzfb zzfbVar) {
        StringBuilder sb;
        zzdh zzdhVar;
        zzem zzemVar;
        String string;
        zzdf zzdfVar = (zzdf) zzenVar;
        zzet zzetVarZzg = zzdfVar.zzg();
        Level level2 = zzdfVar.zzb;
        Boolean bool = (Boolean) zzetVarZzg.zzc(zzeh.zza);
        if (bool == null || !bool.booleanValue()) {
            zzfm zzfmVarZzh = zzfm.zzh(zzfp.zzf(), zzdfVar.zzg());
            boolean z2 = level2.intValue() < level.intValue();
            if (z2) {
                sb = new StringBuilder();
                zzdhVar = zzdfVar.zze;
                if (zzdhVar != null) {
                    throw new IllegalStateException("cannot request log site information prior to postProcess()");
                }
                if (zzeo.zza(2, zzdhVar, sb)) {
                    sb.append(" ");
                }
                if (z2) {
                    zzei.zzb(zzdfVar, sb);
                    int i3 = zzfq.zza;
                    zzemVar = new zzem(sb);
                    zzfmVarZzh.zzc(zzfbVar, zzemVar);
                    if (zzemVar.zze) {
                        sb.append(" ]");
                    }
                } else {
                    zzei.zzb(zzdfVar, sb);
                    int i4 = zzfq.zza;
                    zzemVar = new zzem(sb);
                    zzfmVarZzh.zzc(zzfbVar, zzemVar);
                    if (zzemVar.zze) {
                        sb.append(" ]");
                    }
                }
                string = sb.toString();
            } else {
                int i5 = zzfq.zza;
                if (zzdfVar.zzg == null && zzfmVarZzh.zza() <= set.size() && set.containsAll(zzfmVarZzh.zzb())) {
                    zzhf.zzd(zzdfVar.zzg == null, "cannot get literal argument if a template context exists");
                    Object[] objArr = zzdfVar.zzh;
                    if (objArr == null) {
                        throw new IllegalStateException("cannot get literal argument before calling log()");
                    }
                    string = zzer.zza(objArr[0]);
                } else {
                    sb = new StringBuilder();
                    zzdhVar = zzdfVar.zze;
                    if (zzdhVar != null) {
                        throw new IllegalStateException("cannot request log site information prior to postProcess()");
                    }
                    if (zzeo.zza(2, zzdhVar, sb)) {
                        sb.append(" ");
                    }
                    if (z2 || zzdfVar.zzg == null) {
                        zzei.zzb(zzdfVar, sb);
                        int i6 = zzfq.zza;
                        zzemVar = new zzem(sb);
                        zzfmVarZzh.zzc(zzfbVar, zzemVar);
                        if (zzemVar.zze) {
                            sb.append(" ]");
                        }
                    } else {
                        sb.append("(REDACTED) ");
                        sb.append(zzdfVar.zzg.zzb);
                    }
                    string = sb.toString();
                }
            }
            Throwable th = (Throwable) zzdfVar.zzg().zzc(zzdd.zza);
            int iZzb = zzfx.zzb(level2);
            if (iZzb == 2 || iZzb == 3) {
                return;
            }
            if (iZzb == 4) {
                Log.i(str, string, th);
            } else if (iZzb != 5) {
                Log.e(str, string, th);
            } else {
                Log.w(str, string, th);
            }
        }
    }

    @Override // com.google.android.gms.internal.time.zzep
    public final void zzb(zzdf zzdfVar) {
        zzi(zzdfVar, this.zzd, 2, this.zze, this.zzf, this.zzg);
    }

    @Override // com.google.android.gms.internal.time.zzep
    public final boolean zzc(Level level) {
        int iZzb = zzfx.zzb(level);
        return Log.isLoggable(this.zzd, iZzb) || Log.isLoggable("all", iZzb);
    }
}
