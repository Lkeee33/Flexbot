package com.amazon.rabbit.android.presentation.surveys;

import android.view.View;
import com.amazon.rabbit.android.onroad.stops.grouping.editstopdialog.EditStopDialogView;
import com.amazon.rabbit.returns.business.revy.adolselection.ADOLSelectionView;
import com.scandit.datacapture.barcode.internal.module.count.ui.viewholders.C3009l0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class SurveyActivity$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ SurveyActivity$$ExternalSyntheticLambda1(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((SurveyActivity) obj).lambda$launchNotaFeedback$0(view);
                break;
            case 1:
                EditStopDialogView.render$lambda$1((EditStopDialogView) obj, view);
                break;
            case 2:
                ADOLSelectionView.renderDetail$lambda$1$0((ADOLSelectionView) obj, view);
                break;
            default:
                C3009l0.a((C3009l0) obj, view);
                break;
        }
    }
}
