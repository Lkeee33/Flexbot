package com.amazon.geospatial.offline.elcamino;

import com.amazon.geo.client.navigation.Http;
import com.amazon.geo.mapsv2.texmex.IConfigManager;
import com.amazon.geo.mapsv2.util.PlatformExtensionsKt;
import com.amazon.majixplatform.log.MLog;
import com.amazon.majixplatform.texmex.MapsConfigConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HttpFactory.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\t\u001a\u00020\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amazon/geospatial/offline/elcamino/HttpFactory;", "", "configManager", "Lcom/amazon/geo/mapsv2/texmex/IConfigManager;", "okHttpClient", "Lcom/amazon/geo/client/navigation/Http;", "volleyHttp", "<init>", "(Lcom/amazon/geo/mapsv2/texmex/IConfigManager;Lcom/amazon/geo/client/navigation/Http;Lcom/amazon/geo/client/navigation/Http;)V", "getHttpClient", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class HttpFactory {
    private final IConfigManager configManager;
    private final Http okHttpClient;
    private final Http volleyHttp;

    public HttpFactory(IConfigManager configManager, Http okHttpClient, Http volleyHttp) {
        Intrinsics.checkNotNullParameter(configManager, "configManager");
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        Intrinsics.checkNotNullParameter(volleyHttp, "volleyHttp");
        this.configManager = configManager;
        this.okHttpClient = okHttpClient;
        this.volleyHttp = volleyHttp;
    }

    public final Http getHttpClient() {
        if (this.configManager.getClientConfigFeatureFlag(MapsConfigConstants.NEW_HTTP_CLIENT_ENABLE, false)) {
            MLog.i$default(MLog.INSTANCE, PlatformExtensionsKt.getLOG_TAG(this), "getHttpClient: okHttpClient", null, null, 12, null);
            return this.okHttpClient;
        }
        MLog.i$default(MLog.INSTANCE, PlatformExtensionsKt.getLOG_TAG(this), "getHttpClient: volley Client", null, null, 12, null);
        return this.volleyHttp;
    }
}
