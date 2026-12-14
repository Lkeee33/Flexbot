package com.google.android.play.core.splitinstall.internal;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.scandit.datacapture.core.internal.sdk.ui.animation.AnimationSpec;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.play:feature-delivery@@2.1.0 */
/* JADX INFO: loaded from: classes12.dex */
public final /* synthetic */ class zzw implements OnCompleteListener {
    public final Object zza;
    public final Object zzb;

    public /* synthetic */ zzw(zzaf zzafVar, TaskCompletionSource taskCompletionSource) {
        this.zza = zzafVar;
        this.zzb = taskCompletionSource;
    }

    public zzw(AnimationSpec from, AnimationSpec to) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        this.zza = from;
        this.zzb = to;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        zzaf zzafVar = (zzaf) this.zza;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.zzb;
        synchronized (zzafVar.zzg) {
            zzafVar.zzf.remove(taskCompletionSource);
        }
    }
}
