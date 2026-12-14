package com.amazon.rabbit.doorstepservices.business.restrictcodpickups;

import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigFacade;
import com.amazon.rabbit.android.data.remoteconfig.RemoteFeature;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RestrictCODPickupGate.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/business/restrictcodpickups/RestrictCODPickupGate;", "", "remoteConfigFacade", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigFacade;", "<init>", "(Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigFacade;)V", "maxValueForCodPickups", "", "getMaxValueForCodPickups$RabbitAndroidDoorStepServices_release", "()D", "maxVolumeForCodPickups", "", "getMaxVolumeForCodPickups$RabbitAndroidDoorStepServices_release", "()I", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RestrictCODPickupGate {
    private final RemoteConfigFacade remoteConfigFacade;

    @Inject
    public RestrictCODPickupGate(RemoteConfigFacade remoteConfigFacade) {
        Intrinsics.checkNotNullParameter(remoteConfigFacade, "remoteConfigFacade");
        this.remoteConfigFacade = remoteConfigFacade;
    }

    public final double getMaxValueForCodPickups$RabbitAndroidDoorStepServices_release() {
        Double doubleValue = this.remoteConfigFacade.getDoubleValue(RemoteFeature.MAX_VALUE_FOR_COD_PICKUPS);
        if (doubleValue != null) {
            return doubleValue.doubleValue();
        }
        return 150000.0d;
    }

    public final int getMaxVolumeForCodPickups$RabbitAndroidDoorStepServices_release() {
        Double doubleValue = this.remoteConfigFacade.getDoubleValue(RemoteFeature.MAX_VOLUME_FOR_COD_PICKUPS);
        if (doubleValue != null) {
            return (int) doubleValue.doubleValue();
        }
        return 150;
    }
}
