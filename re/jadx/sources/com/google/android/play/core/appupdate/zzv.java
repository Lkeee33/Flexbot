package com.google.android.play.core.appupdate;

/* JADX INFO: compiled from: com.google.android.play:app-update@@2.1.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class zzv extends AppUpdateOptions.Builder {
    public int zza;
    public byte zzc;

    @Override // com.google.android.play.core.appupdate.AppUpdateOptions.Builder
    public final zzx build() {
        if (this.zzc == 3) {
            return new zzx(this.zza);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.zzc & 1) == 0) {
            sb.append(" appUpdateType");
        }
        if ((this.zzc & 2) == 0) {
            sb.append(" allowAssetPackDeletion");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }
}
