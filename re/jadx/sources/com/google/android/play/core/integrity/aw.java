package com.google.android.play.core.integrity;

import androidx.annotation.Nullable;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.integrity.internal.r;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.2.0 */
/* JADX INFO: loaded from: classes12.dex */
public abstract class aw extends r {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ax f3250f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aw(@Nullable ax axVar, TaskCompletionSource taskCompletionSource) {
        super(taskCompletionSource);
        this.f3250f = axVar;
    }

    @Override // com.google.android.play.integrity.internal.r
    public final void a(Exception exc) {
        if (!(exc instanceof com.google.android.play.integrity.internal.ad)) {
            super.a(exc);
        } else if (ax.g(this.f3250f)) {
            super.a(new StandardIntegrityException(-2, exc));
        } else {
            super.a(new StandardIntegrityException(-9, exc));
        }
    }
}
