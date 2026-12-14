package com.scandit.datacapture.tools.internal.module.mapmaker;

/* JADX INFO: renamed from: com.scandit.datacapture.tools.internal.module.mapmaker.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public abstract class AbstractC3174h implements InterfaceC3179m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f7610a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7611b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC3179m f7612c;

    public AbstractC3174h(Object obj, int i2, AbstractC3174h abstractC3174h) {
        this.f7610a = obj;
        this.f7611b = i2;
        this.f7612c = abstractC3174h;
    }

    @Override // com.scandit.datacapture.tools.internal.module.mapmaker.InterfaceC3179m
    public final InterfaceC3179m b() {
        return this.f7612c;
    }

    @Override // com.scandit.datacapture.tools.internal.module.mapmaker.InterfaceC3179m
    public final int c() {
        return this.f7611b;
    }

    @Override // com.scandit.datacapture.tools.internal.module.mapmaker.InterfaceC3179m
    public final Object getKey() {
        return this.f7610a;
    }
}
