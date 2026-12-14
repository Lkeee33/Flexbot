package com.amazon.rds.toolbar;

import android.view.View;
import com.amazon.flex.scheduling.offers.filterdetails.FilterDetailsView;
import com.amazon.rabbit.android.communication.brics.selectmessage.SelectMessageView;
import com.amazon.rabbit.android.keyforbusiness.lockbox.genericdialog.GenericDialogView;
import com.amazon.rabbit.android.payments.presentation.paymentsummary.ReviewPaymentSummaryView;
import com.amazon.rabbit.android.presentation.permissions.RequestPermissionsView;
import com.amazon.rabbit.pickup.routeoverview.RouteOverviewView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes18.dex */
public final /* synthetic */ class RDSToolbar$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ RDSToolbar$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((Function1) obj).invoke(view);
                break;
            case 1:
                FilterDetailsView.setOnItemClickListenerForTimeFilters$lambda$0((FilterDetailsView) obj, view);
                break;
            case 2:
                SelectMessageView.setup$lambda$0((SelectMessageView) obj, view);
                break;
            case 3:
                GenericDialogView.getButtonLayout$lambda$0$0((GenericDialogView) obj, view);
                break;
            case 4:
                ReviewPaymentSummaryView.showContent$lambda$0((ReviewPaymentSummaryView) obj, view);
                break;
            case 5:
                RequestPermissionsView.render$lambda$0((RequestPermissionsView) obj, view);
                break;
            case 6:
                ((Function0) obj).invoke();
                break;
            default:
                RouteOverviewView.renderContent$lambda$3$2((RouteOverviewView) obj, view);
                break;
        }
    }
}
