package com.amazon.rabbit.android.business.itinerary;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.business.weblabs.Weblab;
import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StopExecutionGate.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 0)
@Singleton
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\b\u001a\u00020\u0007J\b\u0010\t\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/business/itinerary/StopExecutionGate;", "", "weblabManager", "Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;", "<init>", "(Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;)V", "isComminglingEnabled", "", "isAmazonLockerShadowModeEnabled", "isAttendedDeliveryFulfillmentsEnabled", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class StopExecutionGate {
    public static final int $stable = 8;
    private final WeblabManager weblabManager;

    @Inject
    public StopExecutionGate(WeblabManager weblabManager) {
        Intrinsics.checkNotNullParameter(weblabManager, "weblabManager");
        this.weblabManager = weblabManager;
    }

    public final boolean isAmazonLockerShadowModeEnabled() {
        return false;
    }

    public boolean isAttendedDeliveryFulfillmentsEnabled() {
        return this.weblabManager.isTreatment(WeblabManager.Scope.SESSION, Weblab.RABBIT_ANDROID_ATTENDED_DELIVERY_FULFILLMENT_ITINERARY, new String[0]);
    }

    public final boolean isComminglingEnabled() {
        return this.weblabManager.isTreatment(Weblab.COMMINGLED_STOP, new String[0]);
    }
}
