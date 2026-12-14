package com.amazon.flex.scheduling.coachmarks;

import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazon.rabbit.android.presentation.core.BaseActivityWithHelpOptions;
import com.amazon.rabbit.android.react.IndigoWidgetVisibilityRegistrar;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes23.dex */
public final /* synthetic */ class InMemoryCoachmarkStore$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ InMemoryCoachmarkStore$$ExternalSyntheticLambda0(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return InMemoryCoachmarkStore.donate$lambda$0((InMemoryCoachmarkStore) this.f$0, (String) this.f$1);
            case 1:
                return ((BaseActivityWithHelpOptions) this.f$0).lambda$showHelpOptions$2((RabbitMetric) this.f$1);
            default:
                return Boolean.valueOf(IndigoWidgetVisibilityRegistrar.register$lambda$9((IndigoWidgetVisibilityRegistrar) this.f$0, (AtomicReference) this.f$1));
        }
    }
}
