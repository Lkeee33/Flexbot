package com.amazon.rabbit.android.presentation.stopdetail;

import android.view.KeyEvent;
import com.scandit.datacapture.core.internal.sdk.ui.overlay.TrackedObjectAdvancedOverlay;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class StopDetailDrawerActivity$$ExternalSyntheticLambda5 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ KeyEvent.Callback f$0;

    public /* synthetic */ StopDetailDrawerActivity$$ExternalSyntheticLambda5(KeyEvent.Callback callback, int i2) {
        this.$r8$classId = i2;
        this.f$0 = callback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        KeyEvent.Callback callback = this.f$0;
        switch (i2) {
            case 0:
                ((StopDetailDrawerActivity) callback).lambda$showSpotlightDriverGuidance$3();
                break;
            default:
                TrackedObjectAdvancedOverlay.a((TrackedObjectAdvancedOverlay) callback);
                break;
        }
    }
}
