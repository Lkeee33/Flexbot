package com.bugsnag.android;

import com.amazon.rabbit.android.presentation.pickup.UnpickupableActivity;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes27.dex */
public final /* synthetic */ class DeviceDataCollector$$ExternalSyntheticLambda0 implements Callable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ DeviceDataCollector$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                return DeviceDataCollector.retrieveTotalDeviceMemory$lambda$9((DeviceDataCollector) obj);
            default:
                return ((UnpickupableActivity) obj).lambda$resolveStopThenRun$9();
        }
    }
}
