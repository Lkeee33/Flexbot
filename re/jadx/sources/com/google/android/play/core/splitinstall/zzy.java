package com.google.android.play.core.splitinstall;

import android.os.Bundle;
import com.amazon.rabbit.dvic.kmp.dependencies.metrics.MetricEvent;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.play:feature-delivery@@2.1.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class zzy implements Runnable {
    public final /* synthetic */ SplitInstallRequest zza;
    public final /* synthetic */ zzaa zzb;

    public zzy(zzaa zzaaVar, SplitInstallRequest splitInstallRequest) {
        this.zzb = zzaaVar;
        this.zza = splitInstallRequest;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzx zzxVar = this.zzb.zzb;
        SplitInstallRequest splitInstallRequest = this.zza;
        ArrayList arrayList = splitInstallRequest.zza;
        List listZze = zzaa.zze(splitInstallRequest.zzb);
        Bundle bundle = new Bundle();
        bundle.putInt(MetricEvent.ATTR_SESSION_ID, 0);
        bundle.putInt("status", 5);
        bundle.putInt("error_code", 0);
        if (!arrayList.isEmpty()) {
            bundle.putStringArrayList("module_names", new ArrayList<>(arrayList));
        }
        if (!listZze.isEmpty()) {
            bundle.putStringArrayList("languages", new ArrayList<>(listZze));
        }
        bundle.putLong("total_bytes_to_download", 0L);
        bundle.putLong("bytes_downloaded", 0L);
        zzxVar.zzk(SplitInstallSessionState.zzd(bundle));
    }
}
