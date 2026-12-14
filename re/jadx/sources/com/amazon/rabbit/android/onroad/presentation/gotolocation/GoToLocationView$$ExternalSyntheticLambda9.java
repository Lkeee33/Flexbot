package com.amazon.rabbit.android.onroad.presentation.gotolocation;

import android.view.View;
import com.amazon.rabbit.lmp.earnings.presentation.common.model.ProviderEarningsBillerInternal;
import com.amazon.rabbit.lmp.earnings.presentation.common.viewholder.earningslist.CurrentBalanceWidgetViewHolder;
import com.amazon.rds.modal.RDSModal;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class GoToLocationView$$ExternalSyntheticLambda9 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ GoToLocationView$$ExternalSyntheticLambda9(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                GoToLocationView.showSkipStopsDialog$lambda$1((GoToLocationView) this.f$0, (RDSModal) this.f$1, view);
                break;
            default:
                CurrentBalanceWidgetViewHolder.renderCashoutButton$lambda$1((CurrentBalanceWidgetViewHolder) this.f$0, (ProviderEarningsBillerInternal) this.f$1, view);
                break;
        }
    }
}
