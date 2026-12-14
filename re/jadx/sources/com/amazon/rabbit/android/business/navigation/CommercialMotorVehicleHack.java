package com.amazon.rabbit.android.business.navigation;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.ptrs.model.TransportRequest;
import com.amazon.rabbit.android.onroad.core.config.OnRoadConfigurationProvider;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CommercialMotorVehicleHack.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 0)
@Singleton
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tJ\b\u0010\u000b\u001a\u00020\u0007H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/business/navigation/CommercialMotorVehicleHack;", "", "onRoadConfigurationProvider", "Lcom/amazon/rabbit/android/onroad/core/config/OnRoadConfigurationProvider;", "<init>", "(Lcom/amazon/rabbit/android/onroad/core/config/OnRoadConfigurationProvider;)V", "isDrivingCmv", "", "trs", "", "Lcom/amazon/rabbit/android/data/ptrs/model/TransportRequest;", "isNavigationDisclaimerConfigEnabled", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CommercialMotorVehicleHack {
    public static final int $stable = 8;
    private final OnRoadConfigurationProvider onRoadConfigurationProvider;

    @Inject
    public CommercialMotorVehicleHack(OnRoadConfigurationProvider onRoadConfigurationProvider) {
        Intrinsics.checkNotNullParameter(onRoadConfigurationProvider, "onRoadConfigurationProvider");
        this.onRoadConfigurationProvider = onRoadConfigurationProvider;
    }

    private final boolean isNavigationDisclaimerConfigEnabled() {
        return this.onRoadConfigurationProvider.getOnRoadConfiguration().isShowNavigationDisclaimer();
    }

    public final boolean isDrivingCmv(Iterable<TransportRequest> trs) {
        Intrinsics.checkNotNullParameter(trs, "trs");
        return isNavigationDisclaimerConfigEnabled() || TransportRequest.INSTANCE.containsAnyHeavyBulkyTrs(trs);
    }
}
