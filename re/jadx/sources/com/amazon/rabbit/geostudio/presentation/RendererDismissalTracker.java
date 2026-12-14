package com.amazon.rabbit.geostudio.presentation;

import kotlin.Metadata;

/* JADX INFO: compiled from: RendererDismissalTracker.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0007\u001a\u00020\bJ\u0006\u0010\t\u001a\u00020\bJ\u0006\u0010\n\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/geostudio/presentation/RendererDismissalTracker;", "", "<init>", "()V", "hasStartedRenderer", "", "wasCoveredByRenderer", "onRendererStarted", "", "onHostStopped", "isRendererDismissed", "RabbitGeoStudioIntegrationAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RendererDismissalTracker {
    private boolean hasStartedRenderer;
    private boolean wasCoveredByRenderer;

    /* JADX INFO: renamed from: isRendererDismissed, reason: from getter */
    public final boolean getWasCoveredByRenderer() {
        return this.wasCoveredByRenderer;
    }

    public final void onHostStopped() {
        if (this.hasStartedRenderer) {
            this.wasCoveredByRenderer = true;
        }
    }

    public final void onRendererStarted() {
        this.hasStartedRenderer = true;
    }
}
