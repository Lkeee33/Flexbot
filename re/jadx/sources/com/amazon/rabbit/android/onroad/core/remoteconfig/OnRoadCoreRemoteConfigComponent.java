package com.amazon.rabbit.android.onroad.core.remoteconfig;

import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigId;
import kotlin.Metadata;

/* JADX INFO: compiled from: OnRoadCoreRemoteConfig.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0017J\b\u0010\u0004\u001a\u00020\u0003H\u0017J\b\u0010\u0005\u001a\u00020\u0003H\u0017J\b\u0010\u0006\u001a\u00020\u0003H\u0017¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/remoteconfig/OnRoadCoreRemoteConfigComponent;", "", "provideDynamoRedirect", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigId;", "provideQcBackendDrivenVisibility", "provideLhyScanDetailToggleOffByDefault", "provideJpTimeWindowEnhancement", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface OnRoadCoreRemoteConfigComponent {

    /* JADX INFO: compiled from: OnRoadCoreRemoteConfig.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static RemoteConfigId provideDynamoRedirect(OnRoadCoreRemoteConfigComponent onRoadCoreRemoteConfigComponent) {
            return OnRoadCoreRemoteConfigComponent.super.provideDynamoRedirect();
        }

        @Deprecated
        public static RemoteConfigId provideJpTimeWindowEnhancement(OnRoadCoreRemoteConfigComponent onRoadCoreRemoteConfigComponent) {
            return OnRoadCoreRemoteConfigComponent.super.provideJpTimeWindowEnhancement();
        }

        @Deprecated
        public static RemoteConfigId provideLhyScanDetailToggleOffByDefault(OnRoadCoreRemoteConfigComponent onRoadCoreRemoteConfigComponent) {
            return OnRoadCoreRemoteConfigComponent.super.provideLhyScanDetailToggleOffByDefault();
        }

        @Deprecated
        public static RemoteConfigId provideQcBackendDrivenVisibility(OnRoadCoreRemoteConfigComponent onRoadCoreRemoteConfigComponent) {
            return OnRoadCoreRemoteConfigComponent.super.provideQcBackendDrivenVisibility();
        }
    }

    default RemoteConfigId provideDynamoRedirect() {
        return OnRoadCoreRemoteConfig.INSTANCE.getDynamoRedirect();
    }

    default RemoteConfigId provideJpTimeWindowEnhancement() {
        return OnRoadCoreRemoteConfig.INSTANCE.getJpTimeWindowEnhancement();
    }

    default RemoteConfigId provideLhyScanDetailToggleOffByDefault() {
        return OnRoadCoreRemoteConfig.INSTANCE.getLhyScanDetailToggleOffByDefault();
    }

    default RemoteConfigId provideQcBackendDrivenVisibility() {
        return OnRoadCoreRemoteConfig.INSTANCE.getQcBackendDrivenVisibility();
    }
}
