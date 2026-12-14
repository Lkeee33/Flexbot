package com.amazon.rabbit.android.data.gateway;

import com.amazon.device.crashmanager.processor.JavaCrashArtifactProcessor$$ExternalSyntheticOutline0;
import com.amazon.rabbit.platform.properties.RabbitBuildProperties;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HeaderProviderImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/android/data/gateway/HeaderProviderImpl;", "Lcom/amazon/rabbit/android/data/gateway/HeaderProvider;", "rabbitBuildProperties", "Lcom/amazon/rabbit/platform/properties/RabbitBuildProperties;", "<init>", "(Lcom/amazon/rabbit/platform/properties/RabbitBuildProperties;)V", "rabbitAndroidUserAgent", "", "getUserAgent", "impl_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class HeaderProviderImpl implements HeaderProvider {
    private final String rabbitAndroidUserAgent;
    private final RabbitBuildProperties rabbitBuildProperties;

    @Inject
    public HeaderProviderImpl(RabbitBuildProperties rabbitBuildProperties) {
        Intrinsics.checkNotNullParameter(rabbitBuildProperties, "rabbitBuildProperties");
        this.rabbitBuildProperties = rabbitBuildProperties;
        this.rabbitAndroidUserAgent = JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(System.getProperty("http.agent"), " RabbitAndroid/");
    }

    @Override // com.amazon.rabbit.android.data.gateway.HeaderProvider
    public String getUserAgent() {
        return JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(this.rabbitAndroidUserAgent, this.rabbitBuildProperties.getBrazilPackageVersion());
    }
}
