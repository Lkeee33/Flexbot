package com.amazon.rabbit.platform.metrics.ttcf;

import com.amazon.android.dagger.DaggerAndroid;
import com.amazon.rabbit.android.metrics.IRabbitEventClient;
import com.amazon.rabbit.platform.context.ResourceProvider;
import com.amazon.rabbit.platform.context.ResourceProviderFactory;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TTCFResourceProvider.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\n\u001a\u00020\u000bH\u0016R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/platform/metrics/ttcf/TTCFResourceProviderFactory;", "Lcom/amazon/rabbit/platform/context/ResourceProviderFactory;", "<init>", "()V", "eventClient", "Lcom/amazon/rabbit/android/metrics/IRabbitEventClient;", "getEventClient", "()Lcom/amazon/rabbit/android/metrics/IRabbitEventClient;", "setEventClient", "(Lcom/amazon/rabbit/android/metrics/IRabbitEventClient;)V", "create", "Lcom/amazon/rabbit/platform/context/ResourceProvider;", "RabbitPlatformIntegration-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TTCFResourceProviderFactory implements ResourceProviderFactory {

    @Inject
    public IRabbitEventClient eventClient;

    public TTCFResourceProviderFactory() {
        DaggerAndroid.inject(this);
    }

    @Override // com.amazon.rabbit.platform.context.ResourceProviderFactory
    public ResourceProvider create() {
        return new TTCFResourceProvider(getEventClient());
    }

    public final IRabbitEventClient getEventClient() {
        IRabbitEventClient iRabbitEventClient = this.eventClient;
        if (iRabbitEventClient != null) {
            return iRabbitEventClient;
        }
        Intrinsics.throwUninitializedPropertyAccessException("eventClient");
        return null;
    }

    public final void setEventClient(IRabbitEventClient iRabbitEventClient) {
        Intrinsics.checkNotNullParameter(iRabbitEventClient, "<set-?>");
        this.eventClient = iRabbitEventClient;
    }
}
