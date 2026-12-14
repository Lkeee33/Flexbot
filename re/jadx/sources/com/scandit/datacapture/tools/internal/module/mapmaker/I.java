package com.scandit.datacapture.tools.internal.module.mapmaker;

import java.lang.ref.ReferenceQueue;

/* JADX INFO: loaded from: classes19.dex */
public final class I extends r {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ReferenceQueue f7586h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ReferenceQueue f7587i;

    public I(N n2, int i2) {
        super(n2, i2);
        this.f7586h = new ReferenceQueue();
        this.f7587i = new ReferenceQueue();
    }

    @Override // com.scandit.datacapture.tools.internal.module.mapmaker.r
    public final void b() {
        while (this.f7586h.poll() != null) {
        }
    }

    @Override // com.scandit.datacapture.tools.internal.module.mapmaker.r
    public final void c() {
        a(this.f7586h);
        b(this.f7587i);
    }

    @Override // com.scandit.datacapture.tools.internal.module.mapmaker.r
    public final r f() {
        return this;
    }
}
