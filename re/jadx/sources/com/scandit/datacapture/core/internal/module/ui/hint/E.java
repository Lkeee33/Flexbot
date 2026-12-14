package com.scandit.datacapture.core.internal.module.ui.hint;

import android.os.Handler;
import android.os.Looper;
import com.scandit.datacapture.core.internal.module.ui.NativeGuidanceHint;
import com.scandit.datacapture.core.internal.module.ui.NativeHintPresenterV2;
import com.scandit.datacapture.core.internal.module.ui.NativePlatformHintPresenter;
import com.scandit.datacapture.core.internal.module.ui.NativeToastHint;
import com.scandit.datacapture.core.internal.sdk.ui.hint.GuidanceHint;
import com.scandit.datacapture.core.internal.sdk.ui.hint.HintHolderV2;
import com.scandit.datacapture.core.internal.sdk.ui.hint.HintHolderV2Impl;
import com.scandit.datacapture.core.internal.sdk.ui.hint.ToastHint;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class E extends NativePlatformHintPresenter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f6851a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public WeakReference f6852b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f6853c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicLong f6854d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final WeakReference f6855e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final D f6856f;

    public E(HintHolderV2Impl hintHolder) {
        Handler handler = new Handler(Looper.getMainLooper());
        Intrinsics.checkNotNullParameter(hintHolder, "hintHolder");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f6851a = handler;
        this.f6852b = new WeakReference(null);
        this.f6853c = new AtomicBoolean(false);
        this.f6854d = new AtomicLong(Long.MAX_VALUE);
        this.f6855e = new WeakReference(hintHolder);
        this.f6856f = new D(this);
    }

    @Override // com.scandit.datacapture.core.internal.module.ui.NativePlatformHintPresenter
    public final void hideGuidance(NativeGuidanceHint guidance) {
        Intrinsics.checkNotNullParameter(guidance, "guidance");
        HintHolderV2 hintHolderV2 = (HintHolderV2) this.f6855e.get();
        if (hintHolderV2 != null) {
            hintHolderV2.hideGuidance(new GuidanceHint(guidance));
        }
    }

    @Override // com.scandit.datacapture.core.internal.module.ui.NativePlatformHintPresenter
    public final void hideToast(NativeToastHint toast) {
        Intrinsics.checkNotNullParameter(toast, "toast");
        HintHolderV2 hintHolderV2 = (HintHolderV2) this.f6855e.get();
        if (hintHolderV2 != null) {
            hintHolderV2.hideToast(new ToastHint(toast));
        }
    }

    @Override // com.scandit.datacapture.core.internal.module.ui.NativePlatformHintPresenter
    public final void setHintPresenter(NativeHintPresenterV2 presenter) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        this.f6852b = new WeakReference(presenter);
    }

    @Override // com.scandit.datacapture.core.internal.module.ui.NativePlatformHintPresenter
    public final void showGuidance(NativeGuidanceHint guidance) {
        Intrinsics.checkNotNullParameter(guidance, "guidance");
        HintHolderV2 hintHolderV2 = (HintHolderV2) this.f6855e.get();
        if (hintHolderV2 != null) {
            hintHolderV2.showGuidance(new GuidanceHint(guidance));
        }
    }

    @Override // com.scandit.datacapture.core.internal.module.ui.NativePlatformHintPresenter
    public final void showToast(NativeToastHint toast) {
        Intrinsics.checkNotNullParameter(toast, "toast");
        HintHolderV2 hintHolderV2 = (HintHolderV2) this.f6855e.get();
        if (hintHolderV2 != null) {
            hintHolderV2.showToast(new ToastHint(toast));
        }
    }

    @Override // com.scandit.datacapture.core.internal.module.ui.NativePlatformHintPresenter
    public final void startUpdateTimer(long j2) {
        this.f6853c.set(true);
        this.f6854d.set(j2);
        Handler handler = this.f6851a;
        D d2 = this.f6856f;
        handler.removeCallbacks(d2);
        handler.post(d2);
    }

    @Override // com.scandit.datacapture.core.internal.module.ui.NativePlatformHintPresenter
    public final void stopUpdateTimer() {
        this.f6853c.set(false);
        this.f6851a.removeCallbacks(this.f6856f);
    }
}
