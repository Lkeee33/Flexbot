package com.amazon.maps.engagement.widget;

import android.view.View;
import com.amazon.rabbit.activityhub.compliments.home.ComplimentsHomeView;
import com.amazon.rabbit.android.onroad.stops.grouping.LegacyEditGroupsDialogView;
import com.amazon.rabbit.android.presentation.collectsingletextentry.CollectSingleTextEntryView;
import com.amazon.rabbit.android.presentation.delivery.OtpVerificationEnhancedExperienceFragment;
import com.amazon.rabbit.android.presentation.stops.removal.WeMissedYouRedirectFragment;
import com.amazon.rds.modal.RDSModal;
import com.withpersona.sdk2.inquiry.nfc.impl.NfcReaderActivity;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class BusinessHoursWidget$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ BusinessHoursWidget$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((BusinessHoursWidget) obj).showBusinessHoursDialog();
                break;
            case 1:
                ComplimentsHomeView.setupSeeAllHyperlink$lambda$0((ComplimentsHomeView) obj, view);
                break;
            case 2:
                ((Function1) obj).invoke(view);
                break;
            case 3:
                LegacyEditGroupsDialogView._init_$lambda$2((LegacyEditGroupsDialogView) obj, view);
                break;
            case 4:
                CollectSingleTextEntryView.render$lambda$2((CollectSingleTextEntryView) obj, view);
                break;
            case 5:
                OtpVerificationEnhancedExperienceFragment.callOtpDialogFragment$lambda$0((OtpVerificationEnhancedExperienceFragment) obj, view);
                break;
            case 6:
                ((WeMissedYouRedirectFragment) obj).onClick(view);
                break;
            case 7:
                ((RDSModal) obj).dismiss();
                break;
            default:
                NfcReaderActivity.setupViews$lambda$21$lambda$18((NfcReaderActivity) obj, view);
                break;
        }
    }
}
