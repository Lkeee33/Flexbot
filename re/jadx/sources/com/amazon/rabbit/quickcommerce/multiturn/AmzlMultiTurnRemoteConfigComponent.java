package com.amazon.rabbit.quickcommerce.multiturn;

import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigId;
import kotlin.Metadata;

/* JADX INFO: compiled from: AmzlMultiTurnRemoteConfig.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0017¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/quickcommerce/multiturn/AmzlMultiTurnRemoteConfigComponent;", "", "provideEnableMmlcFirstLegForMultiTurn", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigId;", "RabbitUTRGating-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface AmzlMultiTurnRemoteConfigComponent {

    /* JADX INFO: compiled from: AmzlMultiTurnRemoteConfig.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static RemoteConfigId provideEnableMmlcFirstLegForMultiTurn(AmzlMultiTurnRemoteConfigComponent amzlMultiTurnRemoteConfigComponent) {
            return AmzlMultiTurnRemoteConfigComponent.super.provideEnableMmlcFirstLegForMultiTurn();
        }
    }

    default RemoteConfigId provideEnableMmlcFirstLegForMultiTurn() {
        return AmzlMultiTurnRemoteConfig.INSTANCE.getEnableMmlcFirstLegForMultiTurn();
    }
}
