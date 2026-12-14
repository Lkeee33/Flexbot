package com.google.android.play.core.splitinstall;

import android.os.Handler;
import android.os.Looper;
import com.amazon.bivis.connectivity.ditto.OnDemandDittoInstaller$installDitto$1$$ExternalSyntheticLambda0;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.play.core.splitinstall.internal.zzbv;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.play:feature-delivery@@2.1.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class zzaa implements SplitInstallManager {
    public final zzbc zza;
    public final zzx zzb;
    public final zzs zzc;
    public final zzbe zzd;
    public final Handler zze = new Handler(Looper.getMainLooper());

    public zzaa(zzbc zzbcVar, zzx zzxVar, zzs zzsVar, zzbe zzbeVar) {
        this.zza = zzbcVar;
        this.zzb = zzxVar;
        this.zzc = zzsVar;
        this.zzd = zzbeVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static List zze(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((Locale) it.next()).toLanguageTag());
        }
        return arrayList;
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final Task<Void> cancelInstall(int i2) {
        return this.zza.zzc(i2);
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final Set<String> getInstalledModules() {
        return this.zzc.zzc();
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final Task<SplitInstallSessionState> getSessionState(int i2) {
        return this.zza.zzh(i2);
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final synchronized void registerListener(OnDemandDittoInstaller$installDitto$1$$ExternalSyntheticLambda0 onDemandDittoInstaller$installDitto$1$$ExternalSyntheticLambda0) {
        zzx zzxVar = this.zzb;
        synchronized (zzxVar) {
            zzxVar.zza.zzd("registerListener", new Object[0]);
            zzbv.zza(onDemandDittoInstaller$installDitto$1$$ExternalSyntheticLambda0, "Registered Play Core listener should not be null.");
            zzxVar.zzb.add(onDemandDittoInstaller$installDitto$1$$ExternalSyntheticLambda0);
            zzxVar.zzf();
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x004d  */
    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final Task<Integer> startInstall(SplitInstallRequest splitInstallRequest) {
        HashSet hashSetZzd;
        com.google.android.play.core.splitinstall.internal.zzn zznVar = new com.google.android.play.core.splitinstall.internal.zzn();
        zznVar.zza.add(com.google.android.play.core.splitinstall.internal.zzp.zzc(1, System.currentTimeMillis()));
        splitInstallRequest.zzb.isEmpty();
        ArrayList arrayList = splitInstallRequest.zzb;
        if (!arrayList.isEmpty() && (hashSetZzd = this.zzc.zzd()) != null) {
            HashSet hashSet = new HashSet();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                hashSet.add(((Locale) it.next()).getLanguage());
            }
            if (hashSetZzd.containsAll(hashSet)) {
                if (this.zzc.zzc().containsAll(splitInstallRequest.zza) && Collections.disjoint(splitInstallRequest.zza, this.zzd.zza())) {
                    this.zze.post(new zzy(this, splitInstallRequest));
                    return Tasks.forResult(0);
                }
            }
        } else if (this.zzc.zzc().containsAll(splitInstallRequest.zza)) {
            this.zze.post(new zzy(this, splitInstallRequest));
            return Tasks.forResult(0);
        }
        zzbe zzbeVar = this.zzd;
        ArrayList arrayList2 = splitInstallRequest.zza;
        zzbeVar.getClass();
        synchronized (zzbe.class) {
            Set<String> setZza = zzbeVar.zza();
            HashSet hashSet2 = new HashSet();
            boolean z2 = false;
            for (String str : setZza) {
                if (arrayList2.contains(str)) {
                    z2 = true;
                } else {
                    hashSet2.add(str);
                }
            }
            if (z2) {
                try {
                    zzbeVar.zza.getSharedPreferences("playcore_split_install_internal", 0).edit().putStringSet("modules_to_uninstall_if_emulated", hashSet2).apply();
                } catch (Exception unused) {
                }
            }
        }
        return this.zza.zzj(splitInstallRequest.zza, zze(splitInstallRequest.zzb), zznVar);
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final synchronized void unregisterListener(SplitInstallStateUpdatedListener splitInstallStateUpdatedListener) {
        zzx zzxVar = this.zzb;
        synchronized (zzxVar) {
            zzxVar.zza.zzd("unregisterListener", new Object[0]);
            zzbv.zza(splitInstallStateUpdatedListener, "Unregistered Play Core listener should not be null.");
            zzxVar.zzb.remove(splitInstallStateUpdatedListener);
            zzxVar.zzf();
        }
    }
}
