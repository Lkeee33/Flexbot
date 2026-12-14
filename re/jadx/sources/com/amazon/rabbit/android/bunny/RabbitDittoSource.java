package com.amazon.rabbit.android.bunny;

import com.amazon.bivis.connectivity.ditto.DittoSource;
import com.amazon.rabbit.geostudio.models.RabbitGeoStudioLaunchContext;
import kotlin.Metadata;

/* JADX INFO: compiled from: RabbitDittoSource.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/bunny/RabbitDittoSource;", "Lcom/amazon/bivis/connectivity/ditto/DittoSource;", "<init>", "()V", RabbitGeoStudioLaunchContext.MEDIA_BACKEND_HOST, "Lcom/amazon/bivis/connectivity/ditto/DittoSource$Host;", "getHost", "()Lcom/amazon/bivis/connectivity/ditto/DittoSource$Host;", "RabbitBunnyIntegration-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RabbitDittoSource implements DittoSource {
    private final DittoSource.Host host = DittoSource.Host.RABBIT;

    @Override // com.amazon.bivis.connectivity.ditto.DittoSource
    public DittoSource.Host getHost() {
        return this.host;
    }
}
