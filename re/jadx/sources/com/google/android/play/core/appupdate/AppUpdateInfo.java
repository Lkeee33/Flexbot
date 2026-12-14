package com.google.android.play.core.appupdate;

import android.app.PendingIntent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.play:app-update@@2.1.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class AppUpdateInfo {
    public final int zzc;

    @Nullable
    public final Integer zze;
    public final long zzi;
    public final long zzj;

    @Nullable
    public final PendingIntent zzk;

    @Nullable
    public final PendingIntent zzl;

    @Nullable
    public final PendingIntent zzm;

    @Nullable
    public final PendingIntent zzn;
    public final Map zzo;
    public boolean zzp = false;

    public AppUpdateInfo(int i2, @Nullable Integer num, long j2, long j3, @Nullable PendingIntent pendingIntent, @Nullable PendingIntent pendingIntent2, @Nullable PendingIntent pendingIntent3, @Nullable PendingIntent pendingIntent4, Map map) {
        this.zzc = i2;
        this.zze = num;
        this.zzi = j2;
        this.zzj = j3;
        this.zzk = pendingIntent;
        this.zzl = pendingIntent2;
        this.zzm = pendingIntent3;
        this.zzn = pendingIntent4;
        this.zzo = map;
    }

    public static AppUpdateInfo zzb(@NonNull String str, int i2, int i3, int i4, @Nullable Integer num, int i5, long j2, long j3, long j4, long j5, @Nullable PendingIntent pendingIntent, @Nullable PendingIntent pendingIntent2, @Nullable PendingIntent pendingIntent3, @Nullable PendingIntent pendingIntent4, Map map) {
        return new AppUpdateInfo(i3, num, j4, j5, pendingIntent, pendingIntent2, pendingIntent3, pendingIntent4, map);
    }

    private static Set zze(@Nullable Set set) {
        return set == null ? new HashSet() : set;
    }

    @Nullable
    public final PendingIntent zza(AppUpdateOptions appUpdateOptions) {
        int iAppUpdateType = appUpdateOptions.appUpdateType();
        long j2 = this.zzj;
        long j3 = this.zzi;
        if (iAppUpdateType == 0) {
            PendingIntent pendingIntent = this.zzl;
            if (pendingIntent != null) {
                return pendingIntent;
            }
            if (!appUpdateOptions.allowAssetPackDeletion() || j3 > j2) {
                return null;
            }
            return this.zzn;
        }
        if (appUpdateOptions.appUpdateType() == 1) {
            PendingIntent pendingIntent2 = this.zzk;
            if (pendingIntent2 != null) {
                return pendingIntent2;
            }
            if (appUpdateOptions.allowAssetPackDeletion() && j3 <= j2) {
                return this.zzm;
            }
        }
        return null;
    }
}
