package aws.smithy.kotlin.runtime.client;

import aws.smithy.kotlin.runtime.client.SdkClient;
import aws.smithy.kotlin.runtime.client.SdkClient.Builder;
import aws.smithy.kotlin.runtime.client.SdkClientConfig;
import aws.smithy.kotlin.runtime.client.SdkClientConfig.Builder;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SdkClientFactory.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface SdkClientFactory<TConfig extends SdkClientConfig, TConfigBuilder extends SdkClientConfig.Builder<TConfig>, TClient extends SdkClient, TClientBuilder extends SdkClient.Builder<TConfig, TConfigBuilder, ? extends TClient>> {
    static SdkClient access$invoke$jd(SdkClientFactory sdkClientFactory, Function1 block) {
        sdkClientFactory.getClass();
        Intrinsics.checkNotNullParameter(block, "block");
        SdkClient.Builder builder = sdkClientFactory.builder();
        block.invoke(builder.getConfig());
        return (SdkClient) builder.build();
    }

    TClientBuilder builder();
}
