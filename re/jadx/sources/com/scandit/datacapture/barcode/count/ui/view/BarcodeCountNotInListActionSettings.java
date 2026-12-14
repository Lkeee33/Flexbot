package com.scandit.datacapture.barcode.count.ui.view;

import com.scandit.datacapture.barcode.count.internal.module.capture.NativeBarcodeCountNotInListActionSettings;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/scandit/datacapture/barcode/count/ui/view/BarcodeCountNotInListActionSettings;", "", "<init>", "()V", "scandit-barcode-capture"}, k = 1, mv = {1, 9, 0})
public final class BarcodeCountNotInListActionSettings {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f3934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3935b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3936c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f3937d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f3938e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f3939f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f3940g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f3941h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f3942i;

    public BarcodeCountNotInListActionSettings() {
        NativeBarcodeCountNotInListActionSettings nativeBarcodeCountNotInListActionSettingsCreate = NativeBarcodeCountNotInListActionSettings.create();
        this.f3934a = nativeBarcodeCountNotInListActionSettingsCreate.isEnabled();
        String acceptButtonText = nativeBarcodeCountNotInListActionSettingsCreate.getAcceptButtonText();
        Intrinsics.checkNotNullExpressionValue(acceptButtonText, "getAcceptButtonText(...)");
        this.f3935b = acceptButtonText;
        String acceptButtonAccessibilityLabel = nativeBarcodeCountNotInListActionSettingsCreate.getAcceptButtonAccessibilityLabel();
        Intrinsics.checkNotNullExpressionValue(acceptButtonAccessibilityLabel, "getAcceptButtonAccessibilityLabel(...)");
        this.f3936c = acceptButtonAccessibilityLabel;
        String rejectButtonText = nativeBarcodeCountNotInListActionSettingsCreate.getRejectButtonText();
        Intrinsics.checkNotNullExpressionValue(rejectButtonText, "getRejectButtonText(...)");
        this.f3937d = rejectButtonText;
        String rejectButtonAccessibilityLabel = nativeBarcodeCountNotInListActionSettingsCreate.getRejectButtonAccessibilityLabel();
        Intrinsics.checkNotNullExpressionValue(rejectButtonAccessibilityLabel, "getRejectButtonAccessibilityLabel(...)");
        this.f3938e = rejectButtonAccessibilityLabel;
        String cancelButtonText = nativeBarcodeCountNotInListActionSettingsCreate.getCancelButtonText();
        Intrinsics.checkNotNullExpressionValue(cancelButtonText, "getCancelButtonText(...)");
        this.f3939f = cancelButtonText;
        String cancelButtonAccessibilityLabel = nativeBarcodeCountNotInListActionSettingsCreate.getCancelButtonAccessibilityLabel();
        Intrinsics.checkNotNullExpressionValue(cancelButtonAccessibilityLabel, "getCancelButtonAccessibilityLabel(...)");
        this.f3940g = cancelButtonAccessibilityLabel;
        String acceptedHintText = nativeBarcodeCountNotInListActionSettingsCreate.getAcceptedHintText();
        Intrinsics.checkNotNullExpressionValue(acceptedHintText, "getAcceptedHintText(...)");
        this.f3941h = acceptedHintText;
        String rejectedHintText = nativeBarcodeCountNotInListActionSettingsCreate.getRejectedHintText();
        Intrinsics.checkNotNullExpressionValue(rejectedHintText, "getRejectedHintText(...)");
        this.f3942i = rejectedHintText;
    }
}
