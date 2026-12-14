package com.withpersona.sdk2.inquiry.nfc.impl;

import android.view.View;
import com.amazon.flex.scheduling.validation.presentation.ValidationActivity;
import com.amazon.rabbit.android.presentation.alert.dialog.TextErrorDialog;
import com.amazon.rabbit.android.presentation.collectsingletextentry.CollectSingleTextEntryView;
import com.amazon.rabbit.android.presentation.delivery.OtpVerificationEnhancedExperienceFragment;
import com.scandit.datacapture.barcode.ar.ui.annotations.BarcodeArInfoAnnotationDataHolder;
import com.scandit.datacapture.barcode.internal.module.ar.ui.annotations.info.BarcodeArInfoAnnotationView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class NfcReaderActivity$$ExternalSyntheticLambda7 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ NfcReaderActivity$$ExternalSyntheticLambda7(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                NfcReaderActivity.setupViews$lambda$21$lambda$20((NfcReaderActivity) obj, view);
                break;
            case 1:
                ValidationActivity.initToolbar$lambda$0((ValidationActivity) obj, view);
                break;
            case 2:
                ((TextErrorDialog) obj).lambda$new$0(view);
                break;
            case 3:
                CollectSingleTextEntryView.render$lambda$3((CollectSingleTextEntryView) obj, view);
                break;
            case 4:
                ((OtpVerificationEnhancedExperienceFragment) obj).onPinSubmitButtonClick();
                break;
            default:
                BarcodeArInfoAnnotationView.a((BarcodeArInfoAnnotationDataHolder) obj, view);
                break;
        }
    }
}
