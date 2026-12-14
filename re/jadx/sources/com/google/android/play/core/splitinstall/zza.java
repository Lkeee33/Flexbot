package com.google.android.play.core.splitinstall;

import a.C0742g$$ExternalSyntheticOutline0;
import android.app.PendingIntent;
import androidx.annotation.Nullable;
import androidx.camera.camera2.internal.Camera2CapturePipeline$$ExternalSyntheticOutline0;
import androidx.collection.FloatFloatMap$$ExternalSyntheticOutline1;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.List;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: compiled from: com.google.android.play:feature-delivery@@2.1.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class zza extends SplitInstallSessionState {
    public final int zza;
    public final int zzb;
    public final int zzc;
    public final long zzd;
    public final long zze;
    public final List zzf;
    public final List zzg;
    public final PendingIntent zzh;
    public final List zzi;

    public zza(int i2, int i3, int i4, long j2, long j3, @Nullable List list, @Nullable List list2, @Nullable PendingIntent pendingIntent, @Nullable List list3) {
        this.zza = i2;
        this.zzb = i3;
        this.zzc = i4;
        this.zzd = j2;
        this.zze = j3;
        this.zzf = list;
        this.zzg = list2;
        this.zzh = pendingIntent;
        this.zzi = list3;
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallSessionState
    public final long bytesDownloaded() {
        return this.zzd;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SplitInstallSessionState)) {
            return false;
        }
        SplitInstallSessionState splitInstallSessionState = (SplitInstallSessionState) obj;
        if (this.zza != splitInstallSessionState.sessionId() || this.zzb != splitInstallSessionState.status() || this.zzc != splitInstallSessionState.errorCode() || this.zzd != splitInstallSessionState.bytesDownloaded() || this.zze != splitInstallSessionState.totalBytesToDownload()) {
            return false;
        }
        List list = this.zzf;
        if (list == null) {
            if (splitInstallSessionState.zzb() != null) {
                return false;
            }
        } else if (!list.equals(splitInstallSessionState.zzb())) {
            return false;
        }
        List list2 = this.zzg;
        if (list2 == null) {
            if (splitInstallSessionState.zza() != null) {
                return false;
            }
        } else if (!list2.equals(splitInstallSessionState.zza())) {
            return false;
        }
        PendingIntent pendingIntent = this.zzh;
        if (pendingIntent == null) {
            if (splitInstallSessionState.resolutionIntent() != null) {
                return false;
            }
        } else if (!pendingIntent.equals(splitInstallSessionState.resolutionIntent())) {
            return false;
        }
        List list3 = this.zzi;
        if (list3 == null) {
            return splitInstallSessionState.zzc() == null;
        }
        return list3.equals(splitInstallSessionState.zzc());
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallSessionState
    public final int errorCode() {
        return this.zzc;
    }

    public final int hashCode() {
        int i2 = ((((this.zza ^ 1000003) * 1000003) ^ this.zzb) * 1000003) ^ this.zzc;
        long j2 = this.zzd;
        long j3 = j2 ^ (j2 >>> 32);
        long j4 = this.zze;
        long j5 = (j4 >>> 32) ^ j4;
        List list = this.zzf;
        int iHashCode = ((((((i2 * 1000003) ^ ((int) j3)) * 1000003) ^ ((int) j5)) * 1000003) ^ (list == null ? 0 : list.hashCode())) * 1000003;
        List list2 = this.zzg;
        int iHashCode2 = (iHashCode ^ (list2 == null ? 0 : list2.hashCode())) * 1000003;
        PendingIntent pendingIntent = this.zzh;
        int iHashCode3 = (iHashCode2 ^ (pendingIntent == null ? 0 : pendingIntent.hashCode())) * 1000003;
        List list3 = this.zzi;
        return iHashCode3 ^ (list3 != null ? list3.hashCode() : 0);
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallSessionState
    @Nullable
    @Deprecated
    public final PendingIntent resolutionIntent() {
        return this.zzh;
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallSessionState
    public final int sessionId() {
        return this.zza;
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallSessionState
    public final int status() {
        return this.zzb;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zzf);
        String strValueOf2 = String.valueOf(this.zzg);
        String strValueOf3 = String.valueOf(this.zzh);
        String strValueOf4 = String.valueOf(this.zzi);
        StringBuilder sbM = Camera2CapturePipeline$$ExternalSyntheticOutline0.m("SplitInstallSessionState{sessionId=", this.zza, ", status=", this.zzb, ", errorCode=");
        sbM.append(this.zzc);
        sbM.append(", bytesDownloaded=");
        sbM.append(this.zzd);
        FloatFloatMap$$ExternalSyntheticOutline1.m(this.zze, ", totalBytesToDownload=", ", moduleNamesNullable=", sbM);
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, strValueOf, ", languagesNullable=", strValueOf2, ", resolutionIntent=");
        return C0742g$$ExternalSyntheticOutline0.m(sbM, strValueOf3, ", splitFileIntents=", strValueOf4, VectorFormat.DEFAULT_SUFFIX);
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallSessionState
    public final long totalBytesToDownload() {
        return this.zze;
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallSessionState
    @Nullable
    public final List zza() {
        return this.zzg;
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallSessionState
    @Nullable
    public final List zzb() {
        return this.zzf;
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallSessionState
    @Nullable
    public final List zzc() {
        return this.zzi;
    }
}
