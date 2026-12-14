package com.amazon.flex.scheduling.shared.ui;

import android.view.View;
import com.amazon.flex.scheduling.offers.offerlist.presentation.list.RequestHistoryBannerView;
import com.amazon.rabbit.android.presentation.itinerary.RouteOverviewActivity;
import com.amazon.rabbit.android.presentation.stops.lockers.ManualLockerCheckoutEntryDialog;
import com.amazon.rabbit.android.presentation.widget.tree.ItemViewHolderFactory;
import com.amazon.rabbit.android.presentation.widget.tree.PackageItem;
import com.scandit.datacapture.barcode.internal.module.spark.ui.minipreview.z;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class FlexSchedulingModal$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ FlexSchedulingModal$$ExternalSyntheticLambda1(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                FlexSchedulingModal.initializeModalFooter$lambda$0$1((FlexSchedulingModal) obj, view);
                break;
            case 1:
                RequestHistoryBannerView._init_$lambda$0((RequestHistoryBannerView) obj, view);
                break;
            case 2:
                ((RouteOverviewActivity) obj).lambda$onCreate$1(view);
                break;
            case 3:
                ManualLockerCheckoutEntryDialog.onViewCreated$lambda$0((ManualLockerCheckoutEntryDialog) obj, view);
                break;
            case 4:
                ItemViewHolderFactory.CartScanPickupPackageViewHolder.lambda$bind$0((PackageItem) obj, view);
                break;
            default:
                z.a((z) obj, view);
                break;
        }
    }
}
