package com.google.android.play.core.splitinstall;

import androidx.annotation.NonNull;
import com.amazon.bivis.connectivity.ditto.OnDemandDittoInstaller$installDitto$1$$ExternalSyntheticLambda0;
import com.google.android.gms.tasks.Task;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.play:feature-delivery@@2.1.0 */
/* JADX INFO: loaded from: classes12.dex */
public interface SplitInstallManager {
    @NonNull
    Task<Void> cancelInstall(int i2);

    @NonNull
    Set<String> getInstalledModules();

    @NonNull
    Task<SplitInstallSessionState> getSessionState(int i2);

    void registerListener(@NonNull OnDemandDittoInstaller$installDitto$1$$ExternalSyntheticLambda0 onDemandDittoInstaller$installDitto$1$$ExternalSyntheticLambda0);

    Task<Integer> startInstall(@NonNull SplitInstallRequest splitInstallRequest);

    void unregisterListener(@NonNull SplitInstallStateUpdatedListener splitInstallStateUpdatedListener);
}
