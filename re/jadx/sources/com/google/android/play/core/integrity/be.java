package com.google.android.play.core.integrity;

import android.content.Context;
import com.google.android.play.integrity.internal.ai;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.2.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class be implements ai {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f3263a;

    public be(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f3263a = context;
    }

    public be(com.google.android.play.integrity.internal.al alVar) {
        this.f3263a = alVar;
    }

    @Override // com.google.android.play.integrity.internal.al
    public /* bridge */ /* synthetic */ Object a() {
        return new bd((ax) ((com.google.android.play.integrity.internal.al) this.f3263a).a());
    }
}
