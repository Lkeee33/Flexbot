package com.amazon.rabbit.returns.business.revy.adolselection;

import android.view.View;
import com.amazon.rabbit.android.onroad.core.contactcustomer.ContactCustomerView;
import com.amazon.rabbit.android.presentation.delivery.OtpVerificationEnhancedExperienceFragment;
import com.amazon.rabbit.android.questionverification.presentation.optionalquestions.OptionalQuestionView;
import com.amazon.rabbit.avd.presentation.enterrecipientinformation.EnterRecipientInformationView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes17.dex */
public final /* synthetic */ class ADOLSelectionView$$ExternalSyntheticLambda15 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ ADOLSelectionView$$ExternalSyntheticLambda15(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ADOLSelectionView.showReturnToStationButton$lambda$0((ADOLSelectionView) obj, view);
                break;
            case 1:
                ContactCustomerView._init_$lambda$2((ContactCustomerView) obj, view);
                break;
            case 2:
                OtpVerificationEnhancedExperienceFragment.onCreateView$lambda$0$0((OtpVerificationEnhancedExperienceFragment) obj, view);
                break;
            case 3:
                OptionalQuestionView.updateChoices$lambda$0$0((OptionalQuestionView) obj, view);
                break;
            default:
                EnterRecipientInformationView.lambda$0$0((EnterRecipientInformationView) obj, view);
                break;
        }
    }
}
