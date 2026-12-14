package com.google.android.play.core.splitinstall;

/* JADX INFO: compiled from: com.google.android.play:feature-delivery@@2.1.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class zzw implements Runnable {
    public final /* synthetic */ SplitInstallSessionState zza;
    public final /* synthetic */ int zzb;
    public final /* synthetic */ int zzc;
    public final /* synthetic */ zzx zzd;

    public zzw(zzx zzxVar, SplitInstallSessionState splitInstallSessionState, int i2, int i3) {
        this.zzd = zzxVar;
        this.zza = splitInstallSessionState;
        this.zzb = i2;
        this.zzc = i3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SplitInstallSessionState splitInstallSessionState = this.zza;
        this.zzd.zzk(new zza(splitInstallSessionState.sessionId(), this.zzb, this.zzc, splitInstallSessionState.bytesDownloaded(), splitInstallSessionState.totalBytesToDownload(), splitInstallSessionState.zzb(), splitInstallSessionState.zza(), splitInstallSessionState.resolutionIntent(), splitInstallSessionState.zzc()));
    }
}
