package com.amazon.rabbit.android.pioneer.api;

import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigId;
import kotlin.Metadata;

/* JADX INFO: compiled from: PioneerRemoteConfig.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0017J\b\u0010\u0004\u001a\u00020\u0003H\u0017¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/pioneer/api/PioneerRemoteConfigComponent;", "", "provideDaHomeLaunchRemoteConfig", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigId;", "provideGlobalLaunchRemoteConfig", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PioneerRemoteConfigComponent {

    /* JADX INFO: compiled from: PioneerRemoteConfig.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static RemoteConfigId provideDaHomeLaunchRemoteConfig(PioneerRemoteConfigComponent pioneerRemoteConfigComponent) {
            return PioneerRemoteConfigComponent.super.provideDaHomeLaunchRemoteConfig();
        }

        @Deprecated
        public static RemoteConfigId provideGlobalLaunchRemoteConfig(PioneerRemoteConfigComponent pioneerRemoteConfigComponent) {
            return PioneerRemoteConfigComponent.super.provideGlobalLaunchRemoteConfig();
        }
    }

    default RemoteConfigId provideDaHomeLaunchRemoteConfig() {
        return PioneerRemoteConfig.INSTANCE.getDaHomeLaunch();
    }

    default RemoteConfigId provideGlobalLaunchRemoteConfig() {
        return PioneerRemoteConfig.INSTANCE.getGlobalLaunch();
    }
}
