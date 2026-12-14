package com.scandit.datacapture.barcode.internal.sdk.count.ui;

import com.amazon.rabbit.android.amxl.onroad.util.weight.WeightUnit;
import com.facebook.common.callercontext.ContextChain;
import com.scandit.datacapture.barcode.internal.module.count.ui.NativeBarcodeCountViewDefaults;
import com.scandit.datacapture.core.common.geometry.Anchor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u001e\bÆ\u0002\u0018\u00002\u00020\u0001R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\"\u0010\u000f\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0017\u0010\u0015\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0018\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0017\u0010\u0014R\u0017\u0010\u001b\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0012\u001a\u0004\b\u001a\u0010\u0014R\u0017\u0010\u001e\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0012\u001a\u0004\b\u001d\u0010\u0014R\u0017\u0010!\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0012\u001a\u0004\b \u0010\u0014R\u0017\u0010$\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\"\u0010\u0012\u001a\u0004\b#\u0010\u0014R\u0017\u0010'\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b%\u0010\u0012\u001a\u0004\b&\u0010\u0014R\u0017\u0010*\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b(\u0010\u0012\u001a\u0004\b)\u0010\u0014R\u0017\u0010-\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b+\u0010\u0012\u001a\u0004\b,\u0010\u0014¨\u0006."}, d2 = {"Lcom/scandit/datacapture/barcode/internal/sdk/count/ui/BarcodeCountViewDefaults;", "", "", "a", "Z", "getShouldShowTorchControl", "()Z", "shouldShowTorchControl", "Lcom/scandit/datacapture/core/common/geometry/Anchor;", "b", "Lcom/scandit/datacapture/core/common/geometry/Anchor;", "getTorchControlPosition", "()Lcom/scandit/datacapture/core/common/geometry/Anchor;", "setTorchControlPosition", "(Lcom/scandit/datacapture/core/common/geometry/Anchor;)V", "torchControlPosition", "", "c", "Ljava/lang/String;", "getNextButtonText", "()Ljava/lang/String;", "nextButtonText", "d", "getNextButtonContentDescription", "nextButtonContentDescription", "e", "getRedoScanButtonText", "redoScanButtonText", "f", "getRedoScanButtonContentDescription", "redoScanButtonContentDescription", WeightUnit.GRAMS, "getRestartButtonText", "restartButtonText", "h", "getRestartButtonContentDescription", "restartButtonContentDescription", ContextChain.TAG_INFRA, "getTextForMappingFlowStepBackGuidance", "textForMappingFlowStepBackGuidance", "j", "getTextForMappingFlowScanBarcodesGuidance", "textForMappingFlowScanBarcodesGuidance", "k", "getTextForScreenCleanedUpHint", "textForScreenCleanedUpHint", "scandit-barcode-capture"}, k = 1, mv = {1, 9, 0})
public final class BarcodeCountViewDefaults {
    public static final BarcodeCountViewDefaults INSTANCE = new BarcodeCountViewDefaults();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private static final boolean shouldShowTorchControl = NativeBarcodeCountViewDefaults.shouldShowTorchControl();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static Anchor torchControlPosition;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final String nextButtonText;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final String nextButtonContentDescription;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static final String redoScanButtonText;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private static final String redoScanButtonContentDescription;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private static final String restartButtonText;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private static final String restartButtonContentDescription;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private static final String textForMappingFlowStepBackGuidance;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private static final String textForMappingFlowScanBarcodesGuidance;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private static final String textForScreenCleanedUpHint;

    static {
        Anchor anchor = NativeBarcodeCountViewDefaults.torchControlPosition();
        Intrinsics.checkNotNullExpressionValue(anchor, "torchControlPosition(...)");
        torchControlPosition = anchor;
        String strNextButtonText = NativeBarcodeCountViewDefaults.nextButtonText();
        Intrinsics.checkNotNullExpressionValue(strNextButtonText, "nextButtonText(...)");
        nextButtonText = strNextButtonText;
        String strNextButtonContentDescription = NativeBarcodeCountViewDefaults.nextButtonContentDescription();
        Intrinsics.checkNotNullExpressionValue(strNextButtonContentDescription, "nextButtonContentDescription(...)");
        nextButtonContentDescription = strNextButtonContentDescription;
        String strRedoScanButtonText = NativeBarcodeCountViewDefaults.redoScanButtonText();
        Intrinsics.checkNotNullExpressionValue(strRedoScanButtonText, "redoScanButtonText(...)");
        redoScanButtonText = strRedoScanButtonText;
        String strRedoScanButtonContentDescription = NativeBarcodeCountViewDefaults.redoScanButtonContentDescription();
        Intrinsics.checkNotNullExpressionValue(strRedoScanButtonContentDescription, "redoScanButtonContentDescription(...)");
        redoScanButtonContentDescription = strRedoScanButtonContentDescription;
        String strRestartButtonText = NativeBarcodeCountViewDefaults.restartButtonText();
        Intrinsics.checkNotNullExpressionValue(strRestartButtonText, "restartButtonText(...)");
        restartButtonText = strRestartButtonText;
        String strRestartButtonContentDescription = NativeBarcodeCountViewDefaults.restartButtonContentDescription();
        Intrinsics.checkNotNullExpressionValue(strRestartButtonContentDescription, "restartButtonContentDescription(...)");
        restartButtonContentDescription = strRestartButtonContentDescription;
        String strTextForMappingFlowStepBackGuidance = NativeBarcodeCountViewDefaults.textForMappingFlowStepBackGuidance();
        Intrinsics.checkNotNullExpressionValue(strTextForMappingFlowStepBackGuidance, "textForMappingFlowStepBackGuidance(...)");
        textForMappingFlowStepBackGuidance = strTextForMappingFlowStepBackGuidance;
        String strTextForMappingFlowScanBarcodesGuidance = NativeBarcodeCountViewDefaults.textForMappingFlowScanBarcodesGuidance();
        Intrinsics.checkNotNullExpressionValue(strTextForMappingFlowScanBarcodesGuidance, "textForMappingFlowScanBarcodesGuidance(...)");
        textForMappingFlowScanBarcodesGuidance = strTextForMappingFlowScanBarcodesGuidance;
        String strTextForScreenCleanedUpHint = NativeBarcodeCountViewDefaults.textForScreenCleanedUpHint();
        Intrinsics.checkNotNullExpressionValue(strTextForScreenCleanedUpHint, "textForScreenCleanedUpHint(...)");
        textForScreenCleanedUpHint = strTextForScreenCleanedUpHint;
    }

    private BarcodeCountViewDefaults() {
    }

    public static String getExitButtonContentDescription() {
        String strExitButtonContentDescription = NativeBarcodeCountViewDefaults.exitButtonContentDescription();
        Intrinsics.checkNotNullExpressionValue(strExitButtonContentDescription, "exitButtonContentDescription(...)");
        return strExitButtonContentDescription;
    }

    public static String getNextButtonText() {
        return nextButtonText;
    }

    public static String getRedoScanButtonText() {
        return redoScanButtonText;
    }

    public static String getRestartButtonText() {
        return restartButtonText;
    }

    public static boolean getShouldShowTorchControl() {
        return shouldShowTorchControl;
    }

    public static String getTextForMappingFlowScanBarcodesGuidance() {
        return textForMappingFlowScanBarcodesGuidance;
    }

    public static String getTextForMappingFlowStepBackGuidance() {
        return textForMappingFlowStepBackGuidance;
    }

    public static Anchor getTorchControlPosition() {
        return torchControlPosition;
    }
}
