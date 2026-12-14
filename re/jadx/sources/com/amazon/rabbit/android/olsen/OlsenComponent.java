package com.amazon.rabbit.android.olsen;

import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigFacade;
import com.amazon.rabbit.android.data.remoteconfig.RemoteFeature;
import com.amazon.rabbit.olsen.ConnectionConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OlsenComponent.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0017¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/olsen/OlsenComponent;", "", "providesConnectionConfig", "Lcom/amazon/rabbit/olsen/ConnectionConfig;", "remoteConfigFacade", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigFacade;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface OlsenComponent {

    /* JADX INFO: compiled from: OlsenComponent.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static ConnectionConfig providesConnectionConfig(OlsenComponent olsenComponent, RemoteConfigFacade remoteConfigFacade) {
            Intrinsics.checkNotNullParameter(remoteConfigFacade, "remoteConfigFacade");
            return OlsenComponent.super.providesConnectionConfig(remoteConfigFacade);
        }
    }

    default ConnectionConfig providesConnectionConfig(RemoteConfigFacade remoteConfigFacade) {
        Intrinsics.checkNotNullParameter(remoteConfigFacade, "remoteConfigFacade");
        String string = remoteConfigFacade.getString(RemoteFeature.OLSEN_WEBSOCKET_ENDPOINT);
        if (string == null) {
            string = "";
        }
        return new ConnectionConfig(string, 0L, 0L, 0L, 0, 30, null);
    }
}
