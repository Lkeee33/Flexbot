package com.amazon.rabbit.android.presentation.surveys;

import android.view.KeyEvent;
import android.view.View;
import com.amazon.rabbit.returns.business.revy.adolselection.ADOLSelectionView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class SurveyFeedbackActivity$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ KeyEvent.Callback f$0;

    public /* synthetic */ SurveyFeedbackActivity$$ExternalSyntheticLambda1(KeyEvent.Callback callback, int i2) {
        this.$r8$classId = i2;
        this.f$0 = callback;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        KeyEvent.Callback callback = this.f$0;
        switch (i2) {
            case 0:
                ((SurveyFeedbackActivity) callback).lambda$onCreate$1(view);
                break;
            default:
                ADOLSelectionView.renderStationFallback$lambda$0((ADOLSelectionView) callback, view);
                break;
        }
    }
}
