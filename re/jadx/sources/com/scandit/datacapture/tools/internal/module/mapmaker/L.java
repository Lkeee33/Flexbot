package com.scandit.datacapture.tools.internal.module.mapmaker;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes19.dex */
public final class L extends WeakReference implements K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC3179m f7588a;

    public L(ReferenceQueue referenceQueue, Object obj, InterfaceC3179m interfaceC3179m) {
        super(obj, referenceQueue);
        this.f7588a = interfaceC3179m;
    }

    @Override // com.scandit.datacapture.tools.internal.module.mapmaker.K
    public final K a(ReferenceQueue referenceQueue, J j2) {
        return new L(referenceQueue, get(), j2);
    }

    @Override // com.scandit.datacapture.tools.internal.module.mapmaker.K
    public final InterfaceC3179m a() {
        return this.f7588a;
    }
}
