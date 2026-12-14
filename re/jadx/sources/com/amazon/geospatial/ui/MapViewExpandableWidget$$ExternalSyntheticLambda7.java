package com.amazon.geospatial.ui;

import android.view.View;
import com.amazon.flex.scheduling.offers.msc.TransferOfferActivity;
import com.amazon.rabbit.android.presentation.dialog.CarouselDialog;
import com.amazon.rds.modal.RDSModal;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class MapViewExpandableWidget$$ExternalSyntheticLambda7 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ MapViewExpandableWidget$$ExternalSyntheticLambda7(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((MapViewExpandableWidget) obj).onStepClicked(2);
                break;
            case 1:
                ((TransferOfferActivity) obj).onBackPressed();
                break;
            case 2:
                CarouselDialog.onViewCreated$lambda$0((CarouselDialog) obj, view);
                break;
            default:
                ((RDSModal) obj).dismiss();
                break;
        }
    }
}
