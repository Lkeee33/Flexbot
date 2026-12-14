package com.amazon.rabbit.android.eis;

import android.app.Activity;
import androidx.compose.foundation.gestures.TargetedFlingBehaviorKt;
import com.amazon.lastmile.itinerary.models.ItineraryQueries;
import com.amazon.rabbit.android.accessinformation.repository.StopSecureAccessUnlockClickStoreImpl;
import com.amazon.rabbit.android.presentation.homescreen.HomescreenComponent;
import com.amazon.rabbit.android.stopdetail.deliveryproof.DeliveryProofUtil;
import com.amazon.rabbit.lasthundredyards.models.JobConstraint;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class LifecycleStateHandler$$ExternalSyntheticLambda4 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ LifecycleStateHandler$$ExternalSyntheticLambda4(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return LifecycleStateHandler.createActivityEnergyMetric$lambda$4((BatteryMetric) obj);
            case 1:
                return TargetedFlingBehaviorKt.NoOnReport$lambda$0(((Float) obj).floatValue());
            case 2:
                return ItineraryQueries.updateSubstop$lambda$1((Function1) obj);
            case 3:
                return StopSecureAccessUnlockClickStoreImpl.setButtonWasClicked$lambda$0((String) obj);
            case 4:
                return HomescreenComponent.provideNewsfeedReadMore$lambda$0((Activity) obj);
            default:
                return DeliveryProofUtil.evaluateSubstops$lambda$2((JobConstraint) obj);
        }
    }
}
