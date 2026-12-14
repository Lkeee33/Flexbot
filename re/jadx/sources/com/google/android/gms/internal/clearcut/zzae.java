package com.google.android.gms.internal.clearcut;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Binder;
import android.os.UserManager;
import android.util.Log;
import androidx.core.content.PermissionChecker;
import com.google.android.gms.internal.time.zzx;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public abstract class zzae<T> {
    private static final Object zzdn = new Object();
    private static boolean zzdo = false;
    private static volatile Boolean zzdp;
    private static volatile Boolean zzdq;

    @SuppressLint({"StaticFieldLeak"})
    private static Context zzh;
    public final zzao zzdr;
    public final String zzds;
    public final String zzdt;
    public final T zzdu;
    public volatile zzab zzdw;
    public volatile SharedPreferences zzdx;

    public zzae() {
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public zzae(zzao zzaoVar, String str, Object obj) {
        this.zzdw = null;
        this.zzdx = null;
        if (zzao.zza(zzaoVar) == null && zzaoVar.zzeg == null) {
            throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
        }
        if (zzao.zza(zzaoVar) != null && zzaoVar.zzeg != null) {
            throw new IllegalArgumentException("Must pass one of SharedPreferences file name or ContentProvider URI");
        }
        this.zzdr = zzaoVar;
        String strValueOf = String.valueOf(zzaoVar.zzeh);
        String strValueOf2 = String.valueOf(str);
        this.zzdt = strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf);
        String strValueOf3 = String.valueOf(zzaoVar.zzei);
        String strValueOf4 = String.valueOf(str);
        this.zzds = strValueOf4.length() != 0 ? strValueOf3.concat(strValueOf4) : new String(strValueOf3);
        this.zzdu = obj;
    }

    public static void maybeInit(Context context) {
        Context applicationContext;
        if (zzh == null) {
            synchronized (zzdn) {
                try {
                    if (!context.isDeviceProtectedStorage() && (applicationContext = context.getApplicationContext()) != null) {
                        context = applicationContext;
                    }
                    if (zzh != context) {
                        zzdp = null;
                    }
                    zzh = context;
                } catch (Throwable th) {
                    throw th;
                }
            }
            zzdo = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T> zzae<T> zza(zzao zzaoVar, String str, T t2, zzan<T> zzanVar) {
        return new zzal(zzaoVar, str, t2, zzanVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static zzae<String> zza(zzao zzaoVar, String str, String str2) {
        return new zzak(zzaoVar, str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static zzae<Boolean> zza(zzao zzaoVar, String str, boolean z2) {
        return new zzaj(zzaoVar, str, Boolean.valueOf(z2));
    }

    private static <V> V zza(zzam<V> zzamVar) {
        try {
            return zzamVar.zzp();
        } catch (SecurityException unused) {
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                return zzamVar.zzp();
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        }
    }

    public static boolean zza(String str, boolean z2) {
        if (zzn()) {
            return ((Boolean) zza(new com.google.android.gms.internal.time.zzy(str))).booleanValue();
        }
        return false;
    }

    private static boolean zzn() {
        if (zzdp == null) {
            Context context = zzh;
            if (context == null) {
                return false;
            }
            zzdp = Boolean.valueOf(PermissionChecker.checkCallingOrSelfPermission(context, "com.google.android.providers.gsf.permission.READ_GSERVICES") == 0);
        }
        return zzdp.booleanValue();
    }

    public final T get() {
        if (zzh == null) {
            throw new IllegalStateException("Must call PhenotypeFlag.init() first");
        }
        if (zzao.zze(this.zzdr)) {
            T tZzm = zzm();
            if (tZzm != null) {
                return tZzm;
            }
            T tZzl = zzl();
            if (tZzl != null) {
                return tZzl;
            }
        } else {
            T tZzl2 = zzl();
            if (tZzl2 != null) {
                return tZzl2;
            }
            T tZzm2 = zzm();
            if (tZzm2 != null) {
                return tZzm2;
            }
        }
        return this.zzdu;
    }

    public abstract T zza(SharedPreferences sharedPreferences);

    public abstract T zzb(String str);

    @TargetApi(24)
    public final T zzl() {
        boolean zBooleanValue;
        if (zza("gms:phenotype:phenotype_flag:debug_bypass_phenotype", false)) {
            String strValueOf = String.valueOf(this.zzds);
            Log.w("PhenotypeFlag", strValueOf.length() != 0 ? "Bypass reading Phenotype values for flag: ".concat(strValueOf) : new String("Bypass reading Phenotype values for flag: "));
            return null;
        }
        if (this.zzdr.zzeg != null) {
            if (this.zzdw == null) {
                this.zzdw = zzab.zza(zzh.getContentResolver(), this.zzdr.zzeg);
            }
            final zzab zzabVar = this.zzdw;
            String str = (String) zza(new zzam(this, zzabVar) { // from class: com.google.android.gms.internal.clearcut.zzaf
                public final zzae zzdy;
                public final zzab zzdz;

                {
                    this.zzdy = this;
                    this.zzdz = zzabVar;
                }

                @Override // com.google.android.gms.internal.clearcut.zzam
                public final Object zzp() {
                    zzae zzaeVar = this.zzdy;
                    zzab zzabVar2 = this.zzdz;
                    zzabVar2.getClass();
                    Map mapZzi = zzae.zza("gms:phenotype:phenotype_flag:debug_disable_caching", false) ? zzabVar2.zzi() : zzabVar2.zzdi;
                    if (mapZzi == null) {
                        synchronized (zzabVar2.zzdh) {
                            try {
                                HashMap map = zzabVar2.zzdi;
                                mapZzi = map;
                                if (map == null) {
                                    HashMap mapZzi2 = zzabVar2.zzi();
                                    zzabVar2.zzdi = mapZzi2;
                                    mapZzi = mapZzi2;
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    if (mapZzi == null) {
                        mapZzi = Collections.EMPTY_MAP;
                    }
                    return (String) mapZzi.get(zzaeVar.zzds);
                }
            });
            if (str != null) {
                return zzb(str);
            }
        } else if (zzao.zza(this.zzdr) != null) {
            if (zzh.isDeviceProtectedStorage()) {
                zBooleanValue = true;
            } else {
                if (zzdq == null || !zzdq.booleanValue()) {
                    zzdq = Boolean.valueOf(((UserManager) zzh.getSystemService(UserManager.class)).isUserUnlocked());
                }
                zBooleanValue = zzdq.booleanValue();
            }
            if (zBooleanValue) {
                if (this.zzdx == null) {
                    this.zzdx = zzh.getSharedPreferences(zzao.zza(this.zzdr), 0);
                }
                SharedPreferences sharedPreferences = this.zzdx;
                if (sharedPreferences.contains(this.zzds)) {
                    return zza(sharedPreferences);
                }
            }
        }
        return null;
    }

    public final T zzm() {
        String str;
        if (zzao.zzf(this.zzdr) || !zzn() || (str = (String) zza(new zzx(this))) == null) {
            return null;
        }
        return zzb(str);
    }

    public final /* synthetic */ String zzo() {
        return zzy.zza(zzh.getContentResolver(), this.zzdt, (String) null);
    }
}
