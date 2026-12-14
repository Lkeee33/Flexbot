package com.amazon.rabbit.android.eis;

import com.amazon.flex.scheduling.offers.replacement.ui.ReplacementOfferScreenKt;
import com.amazon.flex.scheduling.vegas.presentation.VegasViewEvent;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class EnergyMetricsProvider$$ExternalSyntheticLambda3 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Function1 f$0;

    public /* synthetic */ EnergyMetricsProvider$$ExternalSyntheticLambda3(Function1 function1, int i2) {
        this.$r8$classId = i2;
        this.f$0 = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.$r8$classId;
        Function1 function1 = this.f$0;
        switch (i2) {
            case 0:
                return EnergyMetricsProvider.fetchPowerMonitorReadings$lambda$0$0(function1, (Map) obj);
            default:
                return ReplacementOfferScreenKt.ReplacementOfferCard$lambda$0$1$3$0(function1, (VegasViewEvent) obj);
        }
    }
}
