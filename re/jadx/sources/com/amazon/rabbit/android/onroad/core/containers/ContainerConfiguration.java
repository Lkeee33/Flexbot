package com.amazon.rabbit.android.onroad.core.containers;

import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigFacade;
import com.amazon.rabbit.android.data.remoteconfig.RemoteFeature;
import com.amazon.rabbit.android.onroad.core.config.OnRoadConfigurationProvider;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContainerConfiguration.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/containers/ContainerConfiguration;", "", "remoteConfigFacade", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigFacade;", "onRoadConfigurationProvider", "Lcom/amazon/rabbit/android/onroad/core/config/OnRoadConfigurationProvider;", "<init>", "(Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigFacade;Lcom/amazon/rabbit/android/onroad/core/config/OnRoadConfigurationProvider;)V", "fetchContainerInfoLevelForDeliveries", "Lcom/amazon/rabbit/android/onroad/core/containers/ContainerInfoLevel;", "isExpandableContainerInfo", "", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class ContainerConfiguration {
    private final OnRoadConfigurationProvider onRoadConfigurationProvider;
    private final RemoteConfigFacade remoteConfigFacade;

    @Inject
    public ContainerConfiguration(RemoteConfigFacade remoteConfigFacade, OnRoadConfigurationProvider onRoadConfigurationProvider) {
        Intrinsics.checkNotNullParameter(remoteConfigFacade, "remoteConfigFacade");
        Intrinsics.checkNotNullParameter(onRoadConfigurationProvider, "onRoadConfigurationProvider");
        this.remoteConfigFacade = remoteConfigFacade;
        this.onRoadConfigurationProvider = onRoadConfigurationProvider;
    }

    public static /* synthetic */ ContainerInfoLevel fetchContainerInfoLevelForDeliveries$default(ContainerConfiguration containerConfiguration, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchContainerInfoLevelForDeliveries");
        }
        if ((i2 & 1) != 0) {
            z2 = false;
        }
        return containerConfiguration.fetchContainerInfoLevelForDeliveries(z2);
    }

    public ContainerInfoLevel fetchContainerInfoLevelForDeliveries(boolean isExpandableContainerInfo) {
        if (!this.onRoadConfigurationProvider.getOnRoadConfiguration().getShowContainerInfoOnDelivery()) {
            return ContainerInfoLevel.NONE;
        }
        if (isExpandableContainerInfo) {
            return ContainerInfoLevel.EXPANDABLE_CONTAINERS;
        }
        return !this.remoteConfigFacade.isFeatureEnabled(RemoteFeature.SCAN_CONTAINER_COLOR) ? ContainerInfoLevel.CONTAINERS_WITHOUT_COLOR : ContainerInfoLevel.CONTAINERS;
    }
}
