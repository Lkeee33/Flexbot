package com.scandit.datacapture.core.internal.module.ui.hint;

import com.scandit.datacapture.core.internal.module.ui.NativeHintPresenterV2;

/* JADX INFO: loaded from: classes19.dex */
public final class D implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ E f6850a;

    public D(E e2) {
        this.f6850a = e2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        E e2 = this.f6850a;
        NativeHintPresenterV2 nativeHintPresenterV2 = (NativeHintPresenterV2) e2.f6852b.get();
        if (nativeHintPresenterV2 == null || !e2.f6853c.get()) {
            return;
        }
        nativeHintPresenterV2.update();
        e2.f6851a.postDelayed(this, e2.f6854d.get());
    }
}
