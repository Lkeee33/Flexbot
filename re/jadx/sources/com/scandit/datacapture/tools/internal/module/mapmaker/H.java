package com.scandit.datacapture.tools.internal.module.mapmaker;

import java.lang.ref.ReferenceQueue;

/* JADX INFO: loaded from: classes19.dex */
public final class H extends AbstractC3175i implements J {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile K f7585c;

    public H(ReferenceQueue referenceQueue, Object obj, int i2, H h2) {
        super(referenceQueue, obj, i2, h2);
        this.f7585c = N.f7592j;
    }

    @Override // com.scandit.datacapture.tools.internal.module.mapmaker.J
    public final K a() {
        return this.f7585c;
    }

    @Override // com.scandit.datacapture.tools.internal.module.mapmaker.InterfaceC3179m
    public final Object getValue() {
        return this.f7585c.get();
    }
}
