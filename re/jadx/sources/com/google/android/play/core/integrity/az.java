package com.google.android.play.core.integrity;

import android.content.Context;
import com.google.android.play.integrity.internal.ai;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.2.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class az implements ai {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.play.integrity.internal.al f3256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.play.integrity.internal.al f3257b;

    public az(ai aiVar, com.google.android.play.integrity.internal.al alVar) {
        this.f3256a = aiVar;
        this.f3257b = alVar;
    }

    @Override // com.google.android.play.integrity.internal.al
    public final /* bridge */ /* synthetic */ Object a() {
        return new ax((Context) this.f3256a.a(), (com.google.android.play.integrity.internal.q) this.f3257b.a());
    }
}
