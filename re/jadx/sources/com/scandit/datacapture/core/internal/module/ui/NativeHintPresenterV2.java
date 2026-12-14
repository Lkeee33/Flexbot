package com.scandit.datacapture.core.internal.module.ui;

import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeHintPresenterV2 {

    @DjinniGenerated
    public static final class CppProxy extends NativeHintPresenterV2 {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private final long nativeRef;

        private CppProxy(long j2) {
            new AtomicBoolean(false);
            if (j2 == 0) {
                throw new RuntimeException("nativeRef is zero");
            }
            this.nativeRef = j2;
            NativeObjectManager.register(this, j2);
        }

        public static native void nativeDestroy(long j2);

        private native void native_hideAllToasts(long j2);

        private native void native_hideCurrentGuidance(long j2);

        private native void native_hideToast(long j2, String str);

        private native void native_showGuidance(long j2, NativeGuidanceHint nativeGuidanceHint);

        private native void native_showToast(long j2, NativeToastHint nativeToastHint);

        private native void native_update(long j2);

        private native void native_userWantsToHideGuidance(long j2, NativeGuidanceHint nativeGuidanceHint);

        private native void native_userWantsToHideToast(long j2, NativeToastHint nativeToastHint);

        @Override // com.scandit.datacapture.core.internal.module.ui.NativeHintPresenterV2
        public void hideAllToasts() {
            native_hideAllToasts(this.nativeRef);
        }

        @Override // com.scandit.datacapture.core.internal.module.ui.NativeHintPresenterV2
        public void hideCurrentGuidance() {
            native_hideCurrentGuidance(this.nativeRef);
        }

        @Override // com.scandit.datacapture.core.internal.module.ui.NativeHintPresenterV2
        public void hideToast(String str) {
            native_hideToast(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.core.internal.module.ui.NativeHintPresenterV2
        public void showGuidance(NativeGuidanceHint nativeGuidanceHint) {
            native_showGuidance(this.nativeRef, nativeGuidanceHint);
        }

        @Override // com.scandit.datacapture.core.internal.module.ui.NativeHintPresenterV2
        public void showToast(NativeToastHint nativeToastHint) {
            native_showToast(this.nativeRef, nativeToastHint);
        }

        @Override // com.scandit.datacapture.core.internal.module.ui.NativeHintPresenterV2
        public void update() {
            native_update(this.nativeRef);
        }

        @Override // com.scandit.datacapture.core.internal.module.ui.NativeHintPresenterV2
        public void userWantsToHideGuidance(NativeGuidanceHint nativeGuidanceHint) {
            native_userWantsToHideGuidance(this.nativeRef, nativeGuidanceHint);
        }

        @Override // com.scandit.datacapture.core.internal.module.ui.NativeHintPresenterV2
        public void userWantsToHideToast(NativeToastHint nativeToastHint) {
            native_userWantsToHideToast(this.nativeRef, nativeToastHint);
        }
    }

    public static native NativeHintPresenterV2 create(NativePlatformHintPresenter nativePlatformHintPresenter);

    public abstract void hideAllToasts();

    public abstract void hideCurrentGuidance();

    public abstract void hideToast(String str);

    public abstract void showGuidance(NativeGuidanceHint nativeGuidanceHint);

    public abstract void showToast(NativeToastHint nativeToastHint);

    public abstract void update();

    public abstract void userWantsToHideGuidance(NativeGuidanceHint nativeGuidanceHint);

    public abstract void userWantsToHideToast(NativeToastHint nativeToastHint);
}
