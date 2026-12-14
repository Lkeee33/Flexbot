package com.google.android.play.core.integrity;

import android.content.Context;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.integrity.internal.ag;
import com.google.android.play.integrity.internal.r;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.2.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class aq extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f3236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ax f3237b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aq(ax axVar, TaskCompletionSource taskCompletionSource, Context context) {
        super(taskCompletionSource);
        this.f3237b = axVar;
        this.f3236a = context;
    }

    @Override // com.google.android.play.integrity.internal.r
    public final void b() {
        this.f3237b.f3254d.trySetResult(Boolean.valueOf(ag.a(this.f3236a)));
    }
}
