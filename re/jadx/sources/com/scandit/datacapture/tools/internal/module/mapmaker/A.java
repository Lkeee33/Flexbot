package com.scandit.datacapture.tools.internal.module.mapmaker;

import java.lang.ref.ReferenceQueue;

/* JADX INFO: loaded from: classes19.dex */
public final class A extends r {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ReferenceQueue f7579h;

    public A(N n2, int i2) {
        super(n2, i2);
        this.f7579h = new ReferenceQueue();
    }

    @Override // com.scandit.datacapture.tools.internal.module.mapmaker.r
    public final void b() {
        while (this.f7579h.poll() != null) {
        }
    }

    @Override // com.scandit.datacapture.tools.internal.module.mapmaker.r
    public final void c() {
        b(this.f7579h);
    }

    @Override // com.scandit.datacapture.tools.internal.module.mapmaker.r
    public final r f() {
        return this;
    }
}
