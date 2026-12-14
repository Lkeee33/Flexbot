package com.amazon.identity.auth.device;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
final class ea implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f1536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f1537b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f1538c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ List f1539d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ fa f1540e;

    public ea(fa faVar, String str, String str2, String str3, ArrayList arrayList) {
        this.f1540e = faVar;
        this.f1536a = str;
        this.f1537b = str2;
        this.f1538c = str3;
        this.f1539d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f1540e.b(this.f1536a, this.f1537b, this.f1538c, this.f1539d);
    }
}
