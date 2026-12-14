package com.amazon.rabbit.android.presentation.surveys;

import android.view.View;
import com.amazon.rabbit.android.onroad.core.contactcustomer.ContactCustomerView;
import com.amazon.rabbit.android.onroad.stops.grouping.editstopdialog.EditStopDialogView;
import com.amazon.rabbit.android.presentation.alert.dialog.VirtualIdDialog;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class SurveyActivity$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ SurveyActivity$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((SurveyActivity) obj).lambda$loadSurveyScreen$1(view);
                break;
            case 1:
                ContactCustomerView._init_$lambda$3((ContactCustomerView) obj, view);
                break;
            case 2:
                EditStopDialogView.render$lambda$0((EditStopDialogView) obj, view);
                break;
            default:
                ((VirtualIdDialog) obj).lambda$onCreateView$0(view);
                break;
        }
    }
}
