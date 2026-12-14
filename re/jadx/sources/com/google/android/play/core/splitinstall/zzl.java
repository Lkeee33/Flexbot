package com.google.android.play.core.splitinstall;

import androidx.annotation.NonNull;
import com.amazon.bivis.connectivity.ditto.OnDemandDittoInstaller$installDitto$1$$ExternalSyntheticLambda0;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.splitinstall.internal.zzby;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.play:feature-delivery@@2.1.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class zzl implements SplitInstallManager {
    public final zzby zza;
    public final zzby zzb;
    public final zzby zzc;

    public zzl(zzby zzbyVar, zzby zzbyVar2, zzby zzbyVar3) {
        this.zza = zzbyVar;
        this.zzb = zzbyVar2;
        this.zzc = zzbyVar3;
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    @NonNull
    public final Task<Void> cancelInstall(int i2) {
        return zzc().cancelInstall(i2);
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    @NonNull
    public final Set<String> getInstalledModules() {
        return zzc().getInstalledModules();
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    @NonNull
    public final Task<SplitInstallSessionState> getSessionState(int i2) {
        return zzc().getSessionState(i2);
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final void registerListener(@NonNull OnDemandDittoInstaller$installDitto$1$$ExternalSyntheticLambda0 onDemandDittoInstaller$installDitto$1$$ExternalSyntheticLambda0) {
        zzc().registerListener(onDemandDittoInstaller$installDitto$1$$ExternalSyntheticLambda0);
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final Task<Integer> startInstall(@NonNull SplitInstallRequest splitInstallRequest) {
        return zzc().startInstall(splitInstallRequest);
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final void unregisterListener(@NonNull SplitInstallStateUpdatedListener splitInstallStateUpdatedListener) {
        zzc().unregisterListener(splitInstallStateUpdatedListener);
    }

    public final SplitInstallManager zzc() {
        return this.zzc.zza() != null ? (SplitInstallManager) this.zzb.zza() : (SplitInstallManager) this.zza.zza();
    }
}
