package com.google.android.play.core.splitcompat;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.StrictMode;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.google.android.play.core.splitinstall.internal.zzah;
import com.google.android.play.core.splitinstall.internal.zzak;
import com.google.android.play.core.splitinstall.internal.zzam;
import com.google.android.play.core.splitinstall.internal.zzan;
import com.google.android.play.core.splitinstall.internal.zzao;
import com.google.android.play.core.splitinstall.internal.zzbh;
import com.google.android.play.core.splitinstall.zzbe;
import com.google.android.play.core.splitinstall.zzx;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: compiled from: com.google.android.play:feature-delivery@@2.1.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class SplitCompat {
    public static final /* synthetic */ int zza = 0;
    private static final AtomicReference zzb = new AtomicReference(null);
    public final zze zzc;
    public final zzbe zzd;

    @GuardedBy("emulatedSplits")
    public final HashSet zze = new HashSet();
    public final zza zzf;

    public SplitCompat(Context context) {
        try {
            zze zzeVar = new zze(context);
            this.zzc = zzeVar;
            this.zzf = new zza(zzeVar);
            this.zzd = new zzbe(context);
        } catch (PackageManager.NameNotFoundException e2) {
            throw new zzbh("Failed to initialize FileStorage", e2);
        }
    }

    public static boolean install(@NonNull Context context) {
        return zzi(context, false);
    }

    public static boolean installActivity(@NonNull Context context) {
        HashSet hashSet;
        StrictMode.ThreadPolicy threadPolicy;
        if (zzj()) {
            return false;
        }
        SplitCompat splitCompat = (SplitCompat) zzb.get();
        if (splitCompat == null) {
            if (context.getApplicationContext() != null) {
                install(context.getApplicationContext());
            }
            return install(context);
        }
        zza zzaVar = splitCompat.zzf;
        synchronized (splitCompat.zze) {
            hashSet = new HashSet(splitCompat.zze);
        }
        synchronized (zzaVar) {
            try {
                threadPolicy = StrictMode.getThreadPolicy();
                try {
                    StrictMode.allowThreadDiskReads();
                    StrictMode.allowThreadDiskWrites();
                } catch (Exception e2) {
                    e = e2;
                    Log.i("SplitCompat", "Unable to set up strict mode.", e);
                }
            } catch (Exception e3) {
                e = e3;
                threadPolicy = null;
            }
            try {
                try {
                    HashSet hashSet2 = new HashSet();
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        hashSet2.add(zzaVar.zza.zzg((String) it.next()));
                    }
                    zzaVar.zza(context, hashSet2);
                    if (threadPolicy != null) {
                        StrictMode.setThreadPolicy(threadPolicy);
                    }
                } catch (Exception e4) {
                    Log.e("SplitCompat", "Error installing additional splits", e4);
                    if (threadPolicy == null) {
                        return false;
                    }
                    StrictMode.setThreadPolicy(threadPolicy);
                    return false;
                }
            } catch (Throwable th) {
                if (threadPolicy != null) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
                throw th;
            }
        }
        return true;
    }

    public static Set zzb(SplitCompat splitCompat) {
        HashSet hashSet;
        synchronized (splitCompat.zze) {
            hashSet = new HashSet(splitCompat.zze);
        }
        return hashSet;
    }

    public static boolean zzd(Context context) {
        return zzi(context, true);
    }

    public static boolean zze() {
        return zzb.get() != null;
    }

    private static boolean zzi(final Context context, boolean z2) {
        boolean z3;
        if (zzj()) {
            return false;
        }
        AtomicReference atomicReference = zzb;
        SplitCompat splitCompat = new SplitCompat(context);
        while (true) {
            if (atomicReference.compareAndSet(null, splitCompat)) {
                z3 = true;
                break;
            }
            if (atomicReference.get() != null) {
                z3 = false;
                break;
            }
        }
        SplitCompat splitCompat2 = (SplitCompat) zzb.get();
        if (z3) {
            com.google.android.play.core.splitinstall.zzo zzoVar = com.google.android.play.core.splitinstall.zzo.INSTANCE;
            Executor executorZza = zzd.zza();
            zze zzeVar = splitCompat2.zzc;
            new zzah();
            zzam zzamVar = new zzam(context, zzeVar);
            zze zzeVar2 = splitCompat2.zzc;
            new zzs();
            zzoVar.zzb(new zzak(context, executorZza, zzamVar, zzeVar2));
            com.google.android.play.core.splitinstall.zzr.zzb(new zzp(splitCompat2));
            zzd.zza().execute(new Runnable() { // from class: com.google.android.play.core.splitcompat.zzo
                @Override // java.lang.Runnable
                public final void run() {
                    Context context2 = context;
                    int i2 = SplitCompat.zza;
                    try {
                        zzx zzxVarZzg = zzx.zzg(context2);
                        synchronized (zzxVarZzg) {
                            ((com.google.android.play.core.splitinstall.internal.zzs) zzxVarZzg).zzf = true;
                            zzxVarZzg.zzf();
                        }
                    } catch (SecurityException unused) {
                        Log.e("SplitCompat", "Failed to set broadcast receiver to always on.");
                    }
                }
            });
        }
        try {
            splitCompat2.zzh(context, z2);
            return true;
        } catch (Exception e2) {
            Log.e("SplitCompat", "Error installing additional splits", e2);
            return false;
        }
    }

    private static boolean zzj() {
        return false;
    }

    public final void zzg(Set set) throws IOException {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            zze.zzl(this.zzc.zzg((String) it.next()));
        }
        zzbe zzbeVar = this.zzd;
        zzbeVar.getClass();
        synchronized (zzbe.class) {
            zzbeVar.zza.getSharedPreferences("playcore_split_install_internal", 0).edit().putStringSet("modules_to_uninstall_if_emulated", new HashSet()).apply();
        }
    }

    @RequiresApi(21)
    public final synchronized void zzh(Context context, boolean z2) throws IOException {
        ZipFile zipFile;
        try {
            if (z2) {
                this.zzc.zzk();
            } else {
                zzd.zza().execute(new zzq(this));
            }
            String packageName = context.getPackageName();
            try {
                String[] strArr = context.getPackageManager().getPackageInfo(packageName, 0).splitNames;
                List<String> arrayList = strArr == null ? new ArrayList() : Arrays.asList(strArr);
                HashSet<zzt> hashSetZzj = this.zzc.zzj();
                Set setZza = this.zzd.zza();
                HashSet hashSet = new HashSet();
                Iterator it = hashSetZzj.iterator();
                while (it.hasNext()) {
                    String strZzb = ((zzt) it.next()).zzb();
                    if (arrayList.contains(strZzb) || setZza.contains(com.google.android.play.core.splitinstall.zzs.zzb(strZzb))) {
                        hashSet.add(strZzb);
                        it.remove();
                    }
                }
                if (z2) {
                    zzg(hashSet);
                } else if (!hashSet.isEmpty()) {
                    zzd.zza().execute(new zzr(this, hashSet));
                }
                HashSet hashSet2 = new HashSet();
                Iterator it2 = hashSetZzj.iterator();
                while (it2.hasNext()) {
                    String strZzb2 = ((zzt) it2.next()).zzb();
                    if (!com.google.android.play.core.splitinstall.zzs.zze(strZzb2)) {
                        hashSet2.add(strZzb2);
                    }
                }
                for (String str : arrayList) {
                    if (!com.google.android.play.core.splitinstall.zzs.zze(str)) {
                        hashSet2.add(str);
                    }
                }
                HashSet<zzt> hashSet3 = new HashSet(hashSetZzj.size());
                for (zzt zztVar : hashSetZzj) {
                    String strZzb3 = zztVar.zzb();
                    int i2 = com.google.android.play.core.splitinstall.zzs.zza;
                    if (strZzb3.startsWith("config.") || hashSet2.contains(com.google.android.play.core.splitinstall.zzs.zzb(zztVar.zzb()))) {
                        hashSet3.add(zztVar);
                    }
                }
                zzn zznVar = new zzn(this.zzc);
                zzan zzanVarZza = zzao.zza();
                ClassLoader classLoader = context.getClassLoader();
                if (z2) {
                    zzanVarZza.zza(classLoader, zznVar.zzc());
                } else {
                    Iterator it3 = hashSet3.iterator();
                    while (it3.hasNext()) {
                        HashSet hashSetZzb = zznVar.zzb((zzt) it3.next());
                        if (hashSetZzb == null) {
                            it3.remove();
                        } else {
                            zzanVarZza.zza(classLoader, hashSetZzb);
                        }
                    }
                }
                HashSet hashSet4 = new HashSet();
                for (zzt zztVar2 : hashSet3) {
                    try {
                        zipFile = new ZipFile(zztVar2.zza());
                        try {
                            ZipEntry entry = zipFile.getEntry("classes.dex");
                            zipFile.close();
                            if (entry == null || zzanVarZza.zzb(classLoader, this.zzc.zza(zztVar2.zzb()), zztVar2.zza(), z2)) {
                                hashSet4.add(zztVar2.zza());
                            } else {
                                Log.w("SplitCompat", "split was not installed ".concat(zztVar2.zza().toString()));
                            }
                        } catch (IOException e2) {
                            e = e2;
                            if (zipFile != null) {
                                try {
                                    zipFile.close();
                                } catch (IOException e3) {
                                    try {
                                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(e, e3);
                                    } catch (Exception unused) {
                                    }
                                }
                            }
                            throw e;
                        }
                    } catch (IOException e4) {
                        e = e4;
                        zipFile = null;
                    }
                }
                this.zzf.zza(context, hashSet4);
                HashSet hashSet5 = new HashSet();
                for (zzt zztVar3 : hashSet3) {
                    if (hashSet4.contains(zztVar3.zza())) {
                        hashSet5.add(zztVar3.zzb());
                    }
                }
                synchronized (this.zze) {
                    this.zze.addAll(hashSet5);
                }
            } catch (PackageManager.NameNotFoundException e5) {
                throw new IOException("Cannot load data for application '" + packageName + "'", e5);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
