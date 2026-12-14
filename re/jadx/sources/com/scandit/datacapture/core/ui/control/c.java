package com.scandit.datacapture.core.ui.control;

import com.scandit.datacapture.core.capture.DataCaptureContext;
import com.scandit.datacapture.core.source.FrameSource;
import com.scandit.datacapture.core.source.FrameSourceState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes19.dex */
public final class c extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DataCaptureContext f7500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FrameSource f7501b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(DataCaptureContext dataCaptureContext, FrameSource frameSource) {
        super(0);
        this.f7500a = dataCaptureContext;
        this.f7501b = frameSource;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        DataCaptureContext dataCaptureContext = this.f7500a;
        FrameSource frameSource = this.f7501b;
        DataCaptureContext.setFrameSource$default(dataCaptureContext, frameSource, null, 2, null);
        if (frameSource != null) {
            FrameSource.DefaultImpls.switchToDesiredState$default(frameSource, FrameSourceState.ON, null, 2, null);
        }
        return Unit.INSTANCE;
    }
}
