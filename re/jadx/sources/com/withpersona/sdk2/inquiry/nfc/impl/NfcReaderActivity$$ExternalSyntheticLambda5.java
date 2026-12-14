package com.withpersona.sdk2.inquiry.nfc.impl;

import android.view.View;
import com.amazon.maps.engagement.widget.BusinessHoursEditDialog;
import com.amazon.rabbit.activityhub.challengesV2.widget.ChallengesV2WidgetView;
import com.amazon.rabbit.android.onroad.stops.grouping.LegacyEditGroupsDialogView;
import com.amazon.rabbit.android.presentation.alert.dialog.StopChangedDialog;
import com.amazon.rabbit.android.presentation.collectsingletextentry.CollectSingleTextEntryView;
import com.amazon.rabbit.android.presentation.delivery.OtpDialogFragment;
import com.amazon.rabbit.android.presentation.reviewitems.rejectitems.ReturnReasonSelectionView;
import com.amazon.rds.modal.RDSModal;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class NfcReaderActivity$$ExternalSyntheticLambda5 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ NfcReaderActivity$$ExternalSyntheticLambda5(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                NfcReaderActivity.setupViews$lambda$21$lambda$16((NfcReaderActivity) obj, view);
                break;
            case 1:
                ((BusinessHoursEditDialog) obj).dismiss();
                break;
            case 2:
                ChallengesV2WidgetView._init_$lambda$0((ChallengesV2WidgetView) obj, view);
                break;
            case 3:
                ((Function1) obj).invoke(view);
                break;
            case 4:
                LegacyEditGroupsDialogView._init_$lambda$1((LegacyEditGroupsDialogView) obj, view);
                break;
            case 5:
                ((StopChangedDialog) obj).onAcceptButtonClick();
                break;
            case 6:
                CollectSingleTextEntryView.render$lambda$0$0((CollectSingleTextEntryView) obj, view);
                break;
            case 7:
                ((OtpDialogFragment) obj).dismiss();
                break;
            case 8:
                ReturnReasonSelectionView._init_$lambda$3((ReturnReasonSelectionView) obj, view);
                break;
            default:
                ((RDSModal) obj).dismiss();
                break;
        }
    }
}
