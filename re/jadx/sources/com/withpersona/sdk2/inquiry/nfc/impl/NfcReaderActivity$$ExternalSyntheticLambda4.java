package com.withpersona.sdk2.inquiry.nfc.impl;

import android.view.View;
import com.amazon.maps.engagement.widget.BusinessHoursEditDialog;
import com.amazon.rabbit.android.presentation.checkout.EndOfWorkSummaryActivity;
import com.amazon.rabbit.android.presentation.delivery.OtpDialogFragment;
import com.amazon.rabbit.android.presentation.reviewitems.rejectitems.ReturnReasonSelectionView;
import com.amazon.rabbit.android.stopdetail.PresentStopDetailView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class NfcReaderActivity$$ExternalSyntheticLambda4 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ NfcReaderActivity$$ExternalSyntheticLambda4(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                NfcReaderActivity.setupViews$lambda$21$lambda$8((NfcReaderActivity) obj, view);
                break;
            case 1:
                ((BusinessHoursEditDialog) obj).saveChanges();
                break;
            case 2:
                ((EndOfWorkSummaryActivity) obj).onCloseClicked();
                break;
            case 3:
                ((OtpDialogFragment) obj).dismiss();
                break;
            case 4:
                ReturnReasonSelectionView._init_$lambda$2((ReturnReasonSelectionView) obj, view);
                break;
            default:
                PresentStopDetailView._init_$lambda$1((PresentStopDetailView) obj, view);
                break;
        }
    }
}
