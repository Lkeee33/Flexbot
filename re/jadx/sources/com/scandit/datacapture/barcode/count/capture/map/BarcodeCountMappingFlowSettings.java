package com.scandit.datacapture.barcode.count.capture.map;

import com.scandit.datacapture.barcode.internal.module.count.ui.NativeBarcodeCountViewDefaults;
import com.scandit.datacapture.barcode.internal.sdk.count.ui.BarcodeCountViewDefaults;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/scandit/datacapture/barcode/count/capture/map/BarcodeCountMappingFlowSettings;", "", "<init>", "()V", "scandit-barcode-capture"}, k = 1, mv = {1, 9, 0})
public final class BarcodeCountMappingFlowSettings {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3860b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3861c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f3862d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f3863e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f3864f;

    public BarcodeCountMappingFlowSettings() {
        BarcodeCountViewDefaults.INSTANCE.getClass();
        this.f3859a = BarcodeCountViewDefaults.getTextForMappingFlowScanBarcodesGuidance();
        this.f3860b = BarcodeCountViewDefaults.getNextButtonText();
        this.f3861c = BarcodeCountViewDefaults.getTextForMappingFlowStepBackGuidance();
        this.f3862d = BarcodeCountViewDefaults.getRedoScanButtonText();
        this.f3863e = BarcodeCountViewDefaults.getRestartButtonText();
        String strExitButtonText = NativeBarcodeCountViewDefaults.exitButtonText();
        Intrinsics.checkNotNullExpressionValue(strExitButtonText, "exitButtonText(...)");
        this.f3864f = strExitButtonText;
    }
}
