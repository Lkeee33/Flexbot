package com.amazon.rabbit.android.pioneer.internal.di;

import com.amazon.rabbit.android.pioneer.api.PioneerEnvironment;
import com.amazon.rabbit.platform.properties.AppProperties;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PioneerEnvironmentProvider.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0017¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/pioneer/internal/di/PioneerEnvironmentProvider;", "", "providePioneerEnvironment", "Lcom/amazon/rabbit/android/pioneer/api/PioneerEnvironment;", "appProperties", "Lcom/amazon/rabbit/platform/properties/AppProperties;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PioneerEnvironmentProvider {

    /* JADX INFO: compiled from: PioneerEnvironmentProvider.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static PioneerEnvironment providePioneerEnvironment(PioneerEnvironmentProvider pioneerEnvironmentProvider, AppProperties appProperties) {
            Intrinsics.checkNotNullParameter(appProperties, "appProperties");
            return PioneerEnvironmentProvider.super.providePioneerEnvironment(appProperties);
        }
    }

    default PioneerEnvironment providePioneerEnvironment(AppProperties appProperties) {
        Intrinsics.checkNotNullParameter(appProperties, "appProperties");
        if (Intrinsics.areEqual(appProperties.getFlavorDimPermission(), "DeviceFarm")) {
            return PioneerEnvironment.DEV;
        }
        return appProperties.getSupportsDebugOptions() ? PioneerEnvironment.GAMMA : PioneerEnvironment.PROD;
    }
}
