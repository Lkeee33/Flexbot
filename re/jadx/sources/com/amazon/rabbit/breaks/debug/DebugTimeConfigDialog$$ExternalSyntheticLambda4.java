package com.amazon.rabbit.breaks.debug;

import android.view.View;
import com.amazon.flex.scheduling.offers.filterdetails.FilterDetailsView;
import com.amazon.flex.scheduling.vegas.presentation.views.FilterHeaderView;
import com.amazon.flex.scheduling.vegas.presentation.views.card.ViewActionDelegate;
import com.amazon.rabbit.android.keyforbusiness.lockbox.genericdialog.GenericDialogView;
import com.amazon.rabbit.android.presentation.delivery.group.row.AddDeliveriesButtonRow;
import com.amazon.rabbit.android.presentation.permissions.RequestPermissionsView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes26.dex */
public final /* synthetic */ class DebugTimeConfigDialog$$ExternalSyntheticLambda4 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ DebugTimeConfigDialog$$ExternalSyntheticLambda4(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((DebugTimeConfigDialog) obj).showDatePicker();
                break;
            case 1:
                FilterDetailsView.setOnItemClickListenerForTimeFilters$lambda$1((FilterDetailsView) obj, view);
                break;
            case 2:
                FilterHeaderView.setupHeader$lambda$1((ViewActionDelegate) obj, view);
                break;
            case 3:
                GenericDialogView.getButtonLayout$lambda$0$1((GenericDialogView) obj, view);
                break;
            case 4:
                ((AddDeliveriesButtonRow) obj).lambda$getView$0(view);
                break;
            default:
                RequestPermissionsView.render$lambda$1((RequestPermissionsView) obj, view);
                break;
        }
    }
}
