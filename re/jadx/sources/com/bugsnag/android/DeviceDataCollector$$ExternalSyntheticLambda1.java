package com.bugsnag.android;

import com.amazon.rabbit.android.onroad.core.selectexceptionreason.handler.SelectExceptionReasonLoadDataCommandHandler;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes27.dex */
public final /* synthetic */ class DeviceDataCollector$$ExternalSyntheticLambda1 implements Callable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ DeviceDataCollector$$ExternalSyntheticLambda1(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                return DeviceDataCollector.calculateFreeDisk$lambda$6$lambda$5((DeviceDataCollector) obj);
            default:
                return SelectExceptionReasonLoadDataCommandHandler.handleCommand$lambda$0((SelectExceptionReasonLoadDataCommandHandler) obj);
        }
    }
}
