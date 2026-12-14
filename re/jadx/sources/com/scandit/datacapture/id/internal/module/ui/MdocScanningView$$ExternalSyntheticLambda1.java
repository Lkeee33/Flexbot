package com.scandit.datacapture.id.internal.module.ui;

import android.view.View;
import com.amazon.rabbit.android.onroad.presentation.unabletodeliverreasonselection.UnableToDeliverReasonSelectionView;
import com.amazon.rabbit.android.presentation.debug.sreconoverrides.EditSreconOverridesFragment;
import com.amazon.rabbit.android.presentation.workschedule.view.ScheduledDayDetailView;
import com.amazon.rabbit.returns.business.instationscan.InStationScanView;
import com.scandit.datacapture.barcode.internal.module.count.ui.viewholders.J0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class MdocScanningView$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ MdocScanningView$$ExternalSyntheticLambda1(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                MdocScanningView.setUpCancelListener$lambda$1((MdocScanningView) obj, view);
                break;
            case 1:
                ((Function0) obj).invoke();
                break;
            case 2:
                UnableToDeliverReasonSelectionView._init_$lambda$0((UnableToDeliverReasonSelectionView) obj, view);
                break;
            case 3:
                EditSreconOverridesFragment.onCreateView$lambda$0$0((EditSreconOverridesFragment) obj, view);
                break;
            case 4:
                ((ScheduledDayDetailView) obj).lambda$onSubstituteClicked$2(view);
                break;
            case 5:
                InStationScanView.showConnectivityModal$lambda$1$0((InStationScanView) obj, view);
                break;
            default:
                J0.b((J0) obj, view);
                break;
        }
    }
}
