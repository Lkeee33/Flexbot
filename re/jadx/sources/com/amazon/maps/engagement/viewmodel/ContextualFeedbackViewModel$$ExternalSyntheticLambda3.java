package com.amazon.maps.engagement.viewmodel;

import androidx.compose.ui.text.SaversKt$$ExternalSyntheticLambda27;
import com.amazon.rabbit.lux.publishers.minerva.LuxMinervaMetricsRepositoryImpl;
import com.amazon.rabbit.lux.publishers.minerva.LuxMinervaMetricsRepositoryImpl$$ExternalSyntheticLambda1;
import java.util.function.BiFunction;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class ContextualFeedbackViewModel$$ExternalSyntheticLambda3 implements BiFunction {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Function2 f$0;

    public /* synthetic */ ContextualFeedbackViewModel$$ExternalSyntheticLambda3(int i2, Function2 function2) {
        this.$r8$classId = i2;
        this.f$0 = function2;
    }

    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        int i2 = this.$r8$classId;
        Function2 function2 = this.f$0;
        switch (i2) {
            case 0:
                return ContextualFeedbackViewModel.clearMediaResponses$lambda$1((SaversKt$$ExternalSyntheticLambda27) function2, obj, obj2);
            default:
                return LuxMinervaMetricsRepositoryImpl.aggregateMetric$lambda$1((LuxMinervaMetricsRepositoryImpl$$ExternalSyntheticLambda1) function2, obj, obj2);
        }
    }
}
