package com.scandit.datacapture.barcode.internal.module.find.ui.camera;

import android.app.AlertDialog;
import android.view.View;
import com.amazon.flex.scheduling.offers.utils.CustomIntervalTimePickerDialog;
import com.amazon.rabbit.android.accesspoints.business.elockers.monitorstatus.MonitorELockerStatusView;
import com.amazon.rabbit.android.business.deviceeligibility.DeviceEligibilityView;
import com.amazon.rabbit.android.communication.iris.media.previewmedia.PreviewMediaAnnotationDialog;
import com.amazon.rabbit.android.keyforbusiness.lockbox.unlocksuccess.LockboxUnlockSuccessView;
import com.amazon.rabbit.android.onroad.core.presentoverview.PresentOverviewView;
import com.amazon.rabbit.android.payments.sdk.presentation.cashcollection.CashCollectionContentView;
import com.amazon.rabbit.android.presentation.instant.offers.IOHomeScreenFragment;
import com.amazon.rabbit.routeassignment.presentation.dsplite.contactdsp.DSPLiteContactDSPView;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class e$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ e$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                e.a((Function1) obj, view);
                break;
            case 1:
                ((CustomIntervalTimePickerDialog) obj).onTimeSet$FlexScheduling_Kotlin_release();
                break;
            case 2:
                ((AlertDialog) obj).dismiss();
                break;
            case 3:
                MonitorELockerStatusView.displayDialog$lambda$0((MonitorELockerStatusView) obj, view);
                break;
            case 4:
                DeviceEligibilityView.setUpGotItButton$lambda$0((DeviceEligibilityView) obj, view);
                break;
            case 5:
                PreviewMediaAnnotationDialog.setupAnnotationButtons$lambda$0((PreviewMediaAnnotationDialog) obj, view);
                break;
            case 6:
                LockboxUnlockSuccessView.lambda$0$0((LockboxUnlockSuccessView) obj, view);
                break;
            case 7:
                PresentOverviewView._init_$lambda$1((PresentOverviewView) obj, view);
                break;
            case 8:
                ((CashCollectionContentView) obj).handleExactAmountButtonClicked();
                break;
            case 9:
                ((IOHomeScreenFragment) obj).lambda$onViewCreated$2(view);
                break;
            default:
                DSPLiteContactDSPView.manualPickupClickListener$lambda$0((DSPLiteContactDSPView) obj, view);
                break;
        }
    }
}
