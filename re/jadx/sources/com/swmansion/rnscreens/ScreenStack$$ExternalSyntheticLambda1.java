package com.swmansion.rnscreens;

import com.amazon.flex.scheduling.data.offer.model.PaymentDisclaimer;
import com.amazon.flex.scheduling.reservations.metrics.ReservationsMetricsHelper;
import com.amazon.rabbit.lasthundredyards.models.PickupJob;
import com.amazon.rabbit.lasthundredyards.models.StopExtensionsKt;
import com.amplifyframework.predictions.aws.service.AWSPollyService;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class ScreenStack$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ScreenStack$$ExternalSyntheticLambda1(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return Boolean.valueOf(ScreenStack.onUpdate$lambda$1((ScreenFragmentWrapper) obj));
            case 1:
                return ReservationsMetricsHelper.makeAppHasLoadedAssignment$lambda$0$1((PaymentDisclaimer) obj);
            case 2:
                return StopExtensionsKt.hasPickupJobMethod$lambda$1((PickupJob) obj);
            default:
                return AWSPollyService.synthesizeSpeech$lambda$1((Throwable) obj);
        }
    }
}
