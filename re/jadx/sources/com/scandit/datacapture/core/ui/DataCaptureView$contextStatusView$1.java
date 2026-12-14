package com.scandit.datacapture.core.ui;

import com.scandit.datacapture.core.common.ContextStatus;
import com.scandit.datacapture.core.internal.module.ui.ErrorOverlay;
import com.scandit.datacapture.core.internal.sdk.common.NativeContextStatusCompat;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class DataCaptureView$contextStatusView$1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DataCaptureView f7408a;

    public DataCaptureView$contextStatusView$1(DataCaptureView dataCaptureView) {
        this.f7408a = dataCaptureView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(ContextStatus contextStatus, DataCaptureView this$0) {
        Intrinsics.checkNotNullParameter(contextStatus, "$status");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (NativeContextStatusCompat.isSuccessOrUnknown(contextStatus.f5858b)) {
            ErrorOverlay errorOverlay = this$0.f7398m;
            errorOverlay.getClass();
            Intrinsics.checkNotNullParameter("", "string");
            errorOverlay.f6764a.setText("");
            this$0.f7398m.setVisibility(4);
            return;
        }
        ErrorOverlay errorOverlay2 = this$0.f7398m;
        errorOverlay2.getClass();
        Intrinsics.checkNotNullParameter(contextStatus, "contextStatus");
        String string = "Error " + contextStatus.f5858b + ": " + contextStatus.f5857a;
        Intrinsics.checkNotNullParameter(string, "string");
        errorOverlay2.f6764a.setText(string);
        this$0.f7398m.setVisibility(0);
    }
}
