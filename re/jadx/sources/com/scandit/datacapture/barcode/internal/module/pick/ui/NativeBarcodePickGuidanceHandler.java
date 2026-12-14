package com.scandit.datacapture.barcode.internal.module.pick.ui;

import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeBarcodePickGuidanceHandler {
    public abstract void hideLoadingPopup();

    public abstract void setInitialGuidance(boolean z2, String str);

    public abstract void setMoveCloserGuidance(boolean z2, String str);

    public abstract void setTapShutterToPauseGuidance(boolean z2, String str);

    public abstract void showLoadingPopup(boolean z2);
}
