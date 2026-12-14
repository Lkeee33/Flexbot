package com.scandit.datacapture.tools.internal.module.mapmaker;

import java.lang.ref.ReferenceQueue;

/* JADX INFO: loaded from: classes19.dex */
public final class E extends AbstractC3175i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile Object f7582c;

    public E(ReferenceQueue referenceQueue, Object obj, int i2, E e2) {
        super(referenceQueue, obj, i2, e2);
        this.f7582c = null;
    }

    @Override // com.scandit.datacapture.tools.internal.module.mapmaker.InterfaceC3179m
    public final Object getValue() {
        return this.f7582c;
    }
}
