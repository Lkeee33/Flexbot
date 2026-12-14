package com.google.android.play.core.integrity;

import com.google.android.play.integrity.internal.ai;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.2.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class am implements ai {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.play.integrity.internal.al f3232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.play.integrity.internal.al f3233b;

    public am(com.google.android.play.integrity.internal.al alVar, com.google.android.play.integrity.internal.al alVar2) {
        this.f3232a = alVar;
        this.f3233b = alVar2;
    }

    @Override // com.google.android.play.integrity.internal.al
    public final /* bridge */ /* synthetic */ Object a() {
        return new al((ax) this.f3232a.a(), (bd) this.f3233b.a());
    }
}
