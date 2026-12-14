package com.amazon.rabbit.breaks.view;

import android.view.View;
import com.amazon.flex.scheduling.vegas.presentation.views.card.ViewActionDelegate;
import com.amazon.flex.scheduling.vegas.presentation.views.card.rows.LabelAndLinkRowView;
import com.amazon.rabbit.android.payments.sdk.presentation.LegacyCashCollectionFragment;
import com.amazon.rabbit.android.presentation.core.BaseActivity;
import com.amazon.rabbit.android.presentation.scan.ScanditDebugActivity;
import com.amazon.rabbit.doorstepservices.presentation.fresh.showinvoicereconciliation.ShowInvoiceReconciliationView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes26.dex */
public final /* synthetic */ class BreaksReminderFragment$$ExternalSyntheticLambda2 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ BreaksReminderFragment$$ExternalSyntheticLambda2(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((BreaksReminderFragment) obj).startTakeBreaksActivity();
                break;
            case 1:
                LabelAndLinkRowView.setLabelAndLinkRowContent$lambda$0$0((ViewActionDelegate) obj, view);
                break;
            case 2:
                LegacyCashCollectionFragment.onViewCreated$lambda$0((LegacyCashCollectionFragment) obj, view);
                break;
            case 3:
                ((BaseActivity) obj).lambda$setupMessageCenterIngressActionView$1(view);
                break;
            case 4:
                ((ScanditDebugActivity) obj).finish();
                break;
            default:
                ShowInvoiceReconciliationView.lambda$0$0((ShowInvoiceReconciliationView) obj, view);
                break;
        }
    }
}
