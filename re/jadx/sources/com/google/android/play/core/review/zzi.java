package com.google.android.play.core.review;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.play.core.review.internal.zzk;
import com.google.android.play.core.review.internal.zzm;
import com.google.android.play.core.review.internal.zzt;
import com.google.android.play.core.review.internal.zzw;
import java.util.Locale;

/* JADX INFO: compiled from: com.google.android.play:review@@2.0.1 */
/* JADX INFO: loaded from: classes12.dex */
@SuppressLint({"RestrictedApi"})
public final class zzi {
    private static final com.google.android.play.core.review.internal.zzi zzb = new com.google.android.play.core.review.internal.zzi("ReviewService");

    @Nullable
    @VisibleForTesting
    public final zzt zza;
    public final String zzc;

    public zzi(Context context) {
        this.zzc = context.getPackageName();
        if (zzw.zza(context)) {
            Intent intent = new Intent("com.google.android.finsky.BIND_IN_APP_REVIEW_SERVICE").setPackage("com.android.vending");
            com.google.android.play.core.review.internal.zzi zziVar = zzb;
            zze zzeVar = new Object() { // from class: com.google.android.play.core.review.zze
            };
            this.zza = new zzt(context, zziVar, intent);
        }
    }

    public final Task zza() {
        com.google.android.play.core.review.internal.zzi zziVar = zzb;
        zziVar.zzd("requestInAppReview (%s)", this.zzc);
        if (this.zza == null) {
            zziVar.zzb(new Object[0]);
            return Tasks.forException(new ReviewException(new Status(-1, String.format(Locale.getDefault(), "Review Error(%d): %s", -1, com.google.android.play.core.review.model.zza.zza(-1)), null, null)));
        }
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        zzt zztVar = this.zza;
        zzf zzfVar = new zzf(this, taskCompletionSource, taskCompletionSource);
        synchronized (zztVar.zzg) {
            zztVar.zzf.add(taskCompletionSource);
            taskCompletionSource.zza.addOnCompleteListener(new zzk(zztVar, taskCompletionSource));
        }
        synchronized (zztVar.zzg) {
            try {
                if (zztVar.zzl.getAndIncrement() > 0) {
                    zztVar.zzc.zza(new Object[0]);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        zztVar.zzc().post(new zzm(zztVar, taskCompletionSource, zzfVar));
        return taskCompletionSource.zza;
    }
}
