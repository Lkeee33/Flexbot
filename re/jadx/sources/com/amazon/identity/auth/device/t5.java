package com.amazon.identity.auth.device;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
final class t5 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f2591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f2592b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f2593c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ List f2594d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ u5 f2595e;

    public t5(u5 u5Var, String str, String str2, String str3, ArrayList arrayList) {
        this.f2595e = u5Var;
        this.f2591a = str;
        this.f2592b = str2;
        this.f2593c = str3;
        this.f2594d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f2595e.b(this.f2591a, this.f2592b, this.f2593c, this.f2594d);
    }
}
