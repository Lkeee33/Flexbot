package com.google.android.play.core.appupdate;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.google.android.play:app-update@@2.1.0 */
/* JADX INFO: loaded from: classes12.dex */
public abstract class AppUpdateOptions {

    /* JADX INFO: compiled from: com.google.android.play:app-update@@2.1.0 */
    public static abstract class Builder {
        @NonNull
        public abstract zzx build();
    }

    @NonNull
    public static AppUpdateOptions defaultOptions(int i2) {
        return newBuilder(i2).build();
    }

    @NonNull
    public static Builder newBuilder(int i2) {
        zzv zzvVar = new zzv();
        zzvVar.zza = i2;
        zzvVar.zzc = (byte) (((byte) (zzvVar.zzc | 1)) | 2);
        return zzvVar;
    }

    public abstract boolean allowAssetPackDeletion();

    public abstract int appUpdateType();
}
