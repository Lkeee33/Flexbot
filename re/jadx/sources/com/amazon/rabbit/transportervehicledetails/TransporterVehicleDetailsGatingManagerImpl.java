package com.amazon.rabbit.transportervehicledetails;

import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigFacade;
import com.amazon.rabbit.android.data.remoteconfig.RemoteFeature;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TransporterVehicleDetailsGatingManager.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/transportervehicledetails/TransporterVehicleDetailsGatingManagerImpl;", "Lcom/amazon/rabbit/transportervehicledetails/TransporterVehicleDetailsGatingManager;", "remoteConfigFacade", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigFacade;", "<init>", "(Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigFacade;)V", "isTransporterVehicleDetailsDisabled", "", "RabbitUTRGating-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TransporterVehicleDetailsGatingManagerImpl implements TransporterVehicleDetailsGatingManager {
    private final RemoteConfigFacade remoteConfigFacade;

    @Inject
    public TransporterVehicleDetailsGatingManagerImpl(RemoteConfigFacade remoteConfigFacade) {
        Intrinsics.checkNotNullParameter(remoteConfigFacade, "remoteConfigFacade");
        this.remoteConfigFacade = remoteConfigFacade;
    }

    @Override // com.amazon.rabbit.transportervehicledetails.TransporterVehicleDetailsGatingManager
    public boolean isTransporterVehicleDetailsDisabled() {
        return this.remoteConfigFacade.isFeatureEnabled(RemoteFeature.EWAY_BILL_ENFORCEMENT_DISABLED);
    }
}
