package com.google.android.play.core.appupdate;

import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;

/* JADX INFO: compiled from: com.google.android.play:app-update@@2.1.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class zzx extends AppUpdateOptions {
    public final int zza;

    public /* synthetic */ zzx(int i2) {
        this.zza = i2;
    }

    @Override // com.google.android.play.core.appupdate.AppUpdateOptions
    public final boolean allowAssetPackDeletion() {
        return false;
    }

    @Override // com.google.android.play.core.appupdate.AppUpdateOptions
    public final int appUpdateType() {
        return this.zza;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AppUpdateOptions)) {
            return false;
        }
        AppUpdateOptions appUpdateOptions = (AppUpdateOptions) obj;
        return this.zza == appUpdateOptions.appUpdateType() && !appUpdateOptions.allowAssetPackDeletion();
    }

    public final int hashCode() {
        return ((this.zza ^ 1000003) * 1000003) ^ 1237;
    }

    public final String toString() {
        return Transition$$ExternalSyntheticLambda2.m(this.zza, "AppUpdateOptions{appUpdateType=", ", allowAssetPackDeletion=false}");
    }
}
