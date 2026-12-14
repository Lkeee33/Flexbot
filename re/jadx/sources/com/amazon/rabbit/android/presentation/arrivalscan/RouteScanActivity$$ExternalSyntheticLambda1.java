package com.amazon.rabbit.android.presentation.arrivalscan;

import androidx.lifecycle.Observer;
import com.amazon.flex.scheduling.offers.filterdetails.presentation.FilterDetailsFragment;
import com.amazon.flex.scheduling.offers.utils.OneTimeEvent;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class RouteScanActivity$$ExternalSyntheticLambda1 implements Observer {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ RouteScanActivity$$ExternalSyntheticLambda1(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        int i2 = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i2) {
            case 0:
                RouteScanActivity.onCreate$lambda$0((RouteScanActivity) obj2, (RouteScanViewState) obj);
                break;
            default:
                FilterDetailsFragment.subscribeToViewModelObservers$lambda$0((FilterDetailsFragment) obj2, (OneTimeEvent) obj);
                break;
        }
    }
}
