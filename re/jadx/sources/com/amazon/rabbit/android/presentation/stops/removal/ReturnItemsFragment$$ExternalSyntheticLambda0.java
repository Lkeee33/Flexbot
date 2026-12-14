package com.amazon.rabbit.android.presentation.stops.removal;

import android.view.View;
import com.amazon.rabbit.unifiedpickups.presentation.reviewsummary.PackageHeaderRow;
import com.amazon.rabbit.unifiedpickups.presentation.reviewsummary.PackageHeaderViewHolder;
import com.amazon.rds.modal.RDSModal;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class ReturnItemsFragment$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ ReturnItemsFragment$$ExternalSyntheticLambda0(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                ((ReturnItemsFragment) this.f$0).lambda$onCreateView$2((RDSModal) this.f$1, view);
                break;
            default:
                PackageHeaderViewHolder.doRender$lambda$0((PackageHeaderViewHolder) this.f$0, (PackageHeaderRow) this.f$1, view);
                break;
        }
    }
}
