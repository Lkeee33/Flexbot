package com.amazon.identity.auth.device;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
final class za implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ x2 f3056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f3057b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ ab f3058c;

    public za(ab abVar, x2 x2Var, String str) {
        this.f3058c = abVar;
        this.f3056a = x2Var;
        this.f3057b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f3058c.a(this.f3056a, this.f3057b);
    }
}
