package com.withpersona.sdk2.inquiry.workflows;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.scandit.datacapture.barcode.batch.internal.module.ui.overlay.NativeBarcodeTrackingBasicOverlay;
import com.scandit.datacapture.core.internal.sdk.ui.overlay.NativeDataCaptureOverlay;
import com.scandit.datacapture.core.ui.overlay.DataCaptureOverlay;
import com.scandit.datacapture.tools.internal.sdk.GuavaMapMakerProxyCache;
import com.scandit.datacapture.tools.internal.sdk.ProxyCacheKt;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: FlowWorkflowWorker.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class FlowWorkflowWorker implements DataCaptureOverlay, WorkflowWorker {
    public final /* synthetic */ int $r8$classId = 1;
    public final Object name;
    public final Object work;

    public FlowWorkflowWorker(NativeBarcodeTrackingBasicOverlay _NativeBarcodeTrackingBasicOverlay) {
        GuavaMapMakerProxyCache proxyCache = ProxyCacheKt.getGlobalProxyCache();
        Intrinsics.checkNotNullParameter(_NativeBarcodeTrackingBasicOverlay, "_NativeBarcodeTrackingBasicOverlay");
        Intrinsics.checkNotNullParameter(proxyCache, "proxyCache");
        this.name = _NativeBarcodeTrackingBasicOverlay;
        NativeDataCaptureOverlay nativeDataCaptureOverlayAsDataCaptureOverlay = _NativeBarcodeTrackingBasicOverlay.asDataCaptureOverlay();
        Intrinsics.checkNotNullExpressionValue(nativeDataCaptureOverlayAsDataCaptureOverlay, "asDataCaptureOverlay(...)");
        this.work = nativeDataCaptureOverlayAsDataCaptureOverlay;
    }

    public FlowWorkflowWorker(String name, Flow work) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(work, "work");
        this.name = name;
        this.work = work;
    }

    @Override // com.scandit.datacapture.core.ui.overlay.DataCaptureOverlay
    public NativeDataCaptureOverlay _dataCaptureOverlayImpl() {
        return (NativeDataCaptureOverlay) this.work;
    }

    @Override // com.withpersona.sdk2.inquiry.workflows.WorkflowWorker
    public boolean doesSameWorkAs(WorkflowWorker otherWorker) {
        Intrinsics.checkNotNullParameter(otherWorker, "otherWorker");
        return super.doesSameWorkAs(otherWorker) && Intrinsics.areEqual(toString(), otherWorker.toString());
    }

    @Override // com.withpersona.sdk2.inquiry.workflows.WorkflowWorker
    public boolean isOneShot() {
        return false;
    }

    @Override // com.withpersona.sdk2.inquiry.workflows.WorkflowWorker
    public boolean isSameWorkerAs(WorkflowWorker otherWorker) {
        Intrinsics.checkNotNullParameter(otherWorker, "otherWorker");
        return Intrinsics.areEqual(this, otherWorker);
    }

    @Override // com.withpersona.sdk2.inquiry.workflows.WorkflowWorker, com.squareup.workflow1.Worker
    public Flow run() {
        return (Flow) this.work;
    }

    public String toString() {
        switch (this.$r8$classId) {
            case 0:
                return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("FlowWorkflowWorker(", (String) this.name, CrashDetailKeys.CLOSED_PARENTHESIS);
            default:
                return super.toString();
        }
    }
}
