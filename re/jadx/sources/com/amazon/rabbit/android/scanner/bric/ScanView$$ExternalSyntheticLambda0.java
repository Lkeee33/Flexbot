package com.amazon.rabbit.android.scanner.bric;

import android.view.View;
import com.amazon.flex.scheduling.options.preferredscheduling.viewlayer.DateTimePreferredBlockFragment;
import com.amazon.rabbit.android.communication.iris.media.previewmedia.PreviewMediaAnnotationDialog;
import com.amazon.rabbit.android.forwardnode.presentation.scanroute.ScanRouteQRCodeView;
import com.amazon.rabbit.android.presentation.instantoffers.IOLearnMoreHelper;
import com.amazon.rabbit.android.presentation.settings.OtpCodeVerifyFragment;
import com.amazon.safeguard.rabbit.atstopsummary.AtStopSummaryView;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes11.dex */
public final /* synthetic */ class ScanView$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ ScanView$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ScanView._init_$lambda$1((ScanView) obj, view);
                break;
            case 1:
                ((DateTimePreferredBlockFragment) obj).dateTimeSaveButtonClick$FlexScheduling_Kotlin_release(view);
                break;
            case 2:
                PreviewMediaAnnotationDialog.setupMenuButtons$lambda$0((PreviewMediaAnnotationDialog) obj, view);
                break;
            case 3:
                ScanRouteQRCodeView.render$lambda$1((ScanRouteQRCodeView) obj, view);
                break;
            case 4:
                IOLearnMoreHelper.showModal$lambda$0$0((Function0) obj, view);
                break;
            case 5:
                ((OtpCodeVerifyFragment) obj).lambda$onViewCreated$1(view);
                break;
            default:
                AtStopSummaryView._init_$lambda$0((AtStopSummaryView) obj, view);
                break;
        }
    }
}
