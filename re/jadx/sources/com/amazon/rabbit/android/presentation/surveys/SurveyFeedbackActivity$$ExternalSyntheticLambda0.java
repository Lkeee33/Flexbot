package com.amazon.rabbit.android.presentation.surveys;

import android.view.View;
import com.amazon.rabbit.android.presentation.alert.notification.BlockingNotificationDialog;
import com.amazon.rabbit.returns.business.revy.adolselection.ADOLSelectionView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class SurveyFeedbackActivity$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ SurveyFeedbackActivity$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((SurveyFeedbackActivity) obj).lambda$onCreate$0(view);
                break;
            case 1:
                BlockingNotificationDialog.onViewCreated$lambda$0((BlockingNotificationDialog) obj, view);
                break;
            default:
                ADOLSelectionView.renderDetail$lambda$2((ADOLSelectionView) obj, view);
                break;
        }
    }
}
