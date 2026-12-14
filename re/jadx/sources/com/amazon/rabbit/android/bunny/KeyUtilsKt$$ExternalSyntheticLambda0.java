package com.amazon.rabbit.android.bunny;

import android.app.Activity;
import com.amazon.lux.internal.SessionRepositoryImpl;
import com.amazon.rabbit.android.eis.BatteryMetric;
import com.amazon.rabbit.android.eis.LifecycleStateHandler;
import com.amazon.rabbit.android.presentation.homescreen.HomescreenComponent;
import com.amazon.rabbit.android.presentation.itinerary.summary.StopSummaryListFragment;
import com.withpersona.sdk2.inquiry.device.RealDeviceVendorIDProvider;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes28.dex */
public final /* synthetic */ class KeyUtilsKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ KeyUtilsKt$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return KeyUtilsKt.hashedForLogging$lambda$0(((Byte) obj).byteValue());
            case 1:
                return Boolean.valueOf(SessionRepositoryImpl.clearSubSessionIds$lambda$0((String) obj));
            case 2:
                return LifecycleStateHandler.createActivityEnergyMetric$lambda$5((BatteryMetric) obj);
            case 3:
                return HomescreenComponent.provideFaq$lambda$0((Activity) obj);
            case 4:
                return StopSummaryListFragment.lambda$onCreateView$0(obj);
            default:
                return RealDeviceVendorIDProvider.getAndroidId$lambda$3(((Byte) obj).byteValue());
        }
    }
}
