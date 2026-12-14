package com.scandit.datacapture.tools.internal.module.mapmaker;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.scandit.datacapture.tools.internal.module.mapmaker.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public abstract class AbstractC3175i extends WeakReference implements InterfaceC3179m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC3179m f7614b;

    public AbstractC3175i(ReferenceQueue referenceQueue, Object obj, int i2, AbstractC3175i abstractC3175i) {
        super(obj, referenceQueue);
        this.f7613a = i2;
        this.f7614b = abstractC3175i;
    }

    @Override // com.scandit.datacapture.tools.internal.module.mapmaker.InterfaceC3179m
    public final InterfaceC3179m b() {
        return this.f7614b;
    }

    @Override // com.scandit.datacapture.tools.internal.module.mapmaker.InterfaceC3179m
    public final int c() {
        return this.f7613a;
    }

    @Override // com.scandit.datacapture.tools.internal.module.mapmaker.InterfaceC3179m
    public final Object getKey() {
        return get();
    }
}
