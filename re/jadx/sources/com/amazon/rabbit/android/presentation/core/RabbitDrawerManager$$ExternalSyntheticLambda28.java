package com.amazon.rabbit.android.presentation.core;

import android.view.View;
import com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.scancontainer.ScanContainerView;
import com.amazon.rabbit.android.presentation.avd.AVDManualEntryFragment;
import com.amazon.rabbit.android.presentation.feedback.BusinessHoursOverviewFragment;
import com.amazon.rabbit.android.securedelivery.performsecuredeliverystep.PerformSecureDeliveryStepView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class RabbitDrawerManager$$ExternalSyntheticLambda28 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ RabbitDrawerManager$$ExternalSyntheticLambda28(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((RabbitDrawerManager) obj).onDumpHeap();
                break;
            case 1:
                ScanContainerView._init_$lambda$0((ScanContainerView) obj, view);
                break;
            case 2:
                ((AVDManualEntryFragment) obj).lambda$onViewCreated$0(view);
                break;
            case 3:
                ((BusinessHoursOverviewFragment) obj).lambda$onCreateView$1(view);
                break;
            default:
                PerformSecureDeliveryStepView._init_$lambda$0((PerformSecureDeliveryStepView) obj, view);
                break;
        }
    }
}
