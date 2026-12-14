package com.amazon.rabbit.android.onroad.core.packages;

import com.amazon.rabbit.android.error.ErrorCode;
import com.amazon.rabbit.android.onroad.core.containers.ContainerConfiguration;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PackageTreeConfiguration.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0016\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u0007H\u0016J\b\u0010\u000b\u001a\u00020\u0007H\u0016J\b\u0010\f\u001a\u00020\u0007H\u0016J\b\u0010\r\u001a\u00020\u0007H\u0016J\b\u0010\u000e\u001a\u00020\u0007H\u0016J\b\u0010\u000f\u001a\u00020\u0007H\u0016J\b\u0010\u0010\u001a\u00020\u0007H\u0016J\b\u0010\u0011\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/packages/PackageTreeConfigurationProvider;", "", "containerConfiguration", "Lcom/amazon/rabbit/android/onroad/core/containers/ContainerConfiguration;", "<init>", "(Lcom/amazon/rabbit/android/onroad/core/containers/ContainerConfiguration;)V", "getStopOverviewConfiguration", "Lcom/amazon/rabbit/android/onroad/core/packages/PackageTreeConfiguration;", "isExpandableContainerInfo", "", "getSubstopSelectionConfiguration", "getScanConfiguration", "getFulfillmentPackageListConfiguration", "getLockerConfiguration", "getCounterConfiguration", "getStopSummaryConfiguration", "getSecureDeliveryConfiguration", "getGatherPackageConfiguration", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class PackageTreeConfigurationProvider {
    private final ContainerConfiguration containerConfiguration;

    @Inject
    public PackageTreeConfigurationProvider(ContainerConfiguration containerConfiguration) {
        Intrinsics.checkNotNullParameter(containerConfiguration, "containerConfiguration");
        this.containerConfiguration = containerConfiguration;
    }

    public static /* synthetic */ PackageTreeConfiguration getStopOverviewConfiguration$default(PackageTreeConfigurationProvider packageTreeConfigurationProvider, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getStopOverviewConfiguration");
        }
        if ((i2 & 1) != 0) {
            z2 = false;
        }
        return packageTreeConfigurationProvider.getStopOverviewConfiguration(z2);
    }

    public PackageTreeConfiguration getCounterConfiguration() {
        return new PackageTreeConfiguration(null, false, false, false, false, false, false, false, 255, null);
    }

    public PackageTreeConfiguration getFulfillmentPackageListConfiguration() {
        return new PackageTreeConfiguration(null, false, false, false, false, false, false, false, 255, null);
    }

    public PackageTreeConfiguration getGatherPackageConfiguration() {
        return new PackageTreeConfiguration(ContainerConfiguration.fetchContainerInfoLevelForDeliveries$default(this.containerConfiguration, false, 1, null), false, false, true, false, true, false, false, ErrorCode.TE_FETCH_OPERATIONAL_SERVICE_AREAS, null);
    }

    public PackageTreeConfiguration getLockerConfiguration() {
        return new PackageTreeConfiguration(null, false, false, false, false, false, false, false, 251, null);
    }

    public PackageTreeConfiguration getScanConfiguration() {
        return new PackageTreeConfiguration(ContainerConfiguration.fetchContainerInfoLevelForDeliveries$default(this.containerConfiguration, false, 1, null), false, false, false, false, false, false, false, ErrorCode.TE_GET_EARNINGS_ITEMIZED_GENERIC, null);
    }

    public PackageTreeConfiguration getSecureDeliveryConfiguration() {
        return new PackageTreeConfiguration(null, false, false, false, false, false, false, false, 251, null);
    }

    public PackageTreeConfiguration getStopOverviewConfiguration(boolean isExpandableContainerInfo) {
        return new PackageTreeConfiguration(this.containerConfiguration.fetchContainerInfoLevelForDeliveries(isExpandableContainerInfo), false, false, false, false, false, false, false, 254, null);
    }

    public PackageTreeConfiguration getStopSummaryConfiguration() {
        return new PackageTreeConfiguration(null, false, true, false, false, false, false, false, 251, null);
    }

    public PackageTreeConfiguration getSubstopSelectionConfiguration() {
        return new PackageTreeConfiguration(ContainerConfiguration.fetchContainerInfoLevelForDeliveries$default(this.containerConfiguration, false, 1, null), false, false, false, false, false, false, false, 254, null);
    }
}
