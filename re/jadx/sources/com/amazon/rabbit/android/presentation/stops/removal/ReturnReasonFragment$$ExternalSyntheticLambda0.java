package com.amazon.rabbit.android.presentation.stops.removal;

import android.view.View;
import com.amazon.rabbit.returns.business.returnissuepackageselection.adapter.RemovePackageSelectionListAdapter;
import com.amazon.rabbit.returns.business.returnsprovider.ReturnablesListItem;
import com.amazon.rds.modal.RDSModal;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class ReturnReasonFragment$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ ReturnReasonFragment$$ExternalSyntheticLambda0(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                ((ReturnReasonFragment) this.f$0).lambda$onFinishButtonSwipe$1((RDSModal) this.f$1, view);
                break;
            default:
                RemovePackageSelectionListAdapter.onBindViewHolder$lambda$0$0((RemovePackageSelectionListAdapter) this.f$0, (ReturnablesListItem) this.f$1, view);
                break;
        }
    }
}
