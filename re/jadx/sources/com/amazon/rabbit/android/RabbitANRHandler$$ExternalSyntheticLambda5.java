package com.amazon.rabbit.android;

import com.amazon.bivisandroidkeyattestationsource.AuthorizationList;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import java.time.LocalDate;
import java.util.function.Consumer;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes27.dex */
public final /* synthetic */ class RabbitANRHandler$$ExternalSyntheticLambda5 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ RabbitANRHandler$$ExternalSyntheticLambda5(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i2 = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i2) {
            case 0:
                RabbitANRHandler.onAppNotResponding$lambda$6((RabbitMetric) obj2, (String) obj);
                break;
            default:
                ((AuthorizationList.Builder) obj2).setBootPatchLevel((LocalDate) obj);
                break;
        }
    }
}
