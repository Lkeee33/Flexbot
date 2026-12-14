package aws.smithy.kotlin.runtime.client;

import aws.smithy.kotlin.runtime.client.SdkClient;
import aws.smithy.kotlin.runtime.client.SdkClient.Builder;
import aws.smithy.kotlin.runtime.client.SdkClientConfig;
import aws.smithy.kotlin.runtime.client.SdkClientConfig.Builder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AbstractSdkClientFactory.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\u000e\b\u0001\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00000\u0003*\b\b\u0002\u0010\u0006*\u00020\u0005*\u001a\b\u0003\u0010\b*\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00072\u001a\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\tB\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00028\u0003H\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ$\u0010\u0012\u001a\u00028\u00022\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\r0\u0010H\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Laws/smithy/kotlin/runtime/client/AbstractSdkClientFactory;", "Laws/smithy/kotlin/runtime/client/SdkClientConfig;", "TConfig", "Laws/smithy/kotlin/runtime/client/SdkClientConfig$Builder;", "TConfigBuilder", "Laws/smithy/kotlin/runtime/client/SdkClient;", "TClient", "Laws/smithy/kotlin/runtime/client/SdkClient$Builder;", "TClientBuilder", "Laws/smithy/kotlin/runtime/client/SdkClientFactory;", "<init>", "()V", "builder", "", "finalizeConfig", "(Laws/smithy/kotlin/runtime/client/SdkClient$Builder;)V", "Lkotlin/Function1;", "block", "invoke", "(Lkotlin/jvm/functions/Function1;)Laws/smithy/kotlin/runtime/client/SdkClient;", "smithy-client"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class AbstractSdkClientFactory<TConfig extends SdkClientConfig, TConfigBuilder extends SdkClientConfig.Builder<TConfig>, TClient extends SdkClient, TClientBuilder extends SdkClient.Builder<TConfig, TConfigBuilder, ? extends TClient>> implements SdkClientFactory<TConfig, TConfigBuilder, TClient, TClientBuilder> {
    public void finalizeConfig(TClientBuilder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
    }

    public TClient invoke(Function1<? super TConfigBuilder, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        TClientBuilder tclientbuilderBuilder = builder();
        block.invoke(tclientbuilderBuilder.getConfig());
        finalizeConfig(tclientbuilderBuilder);
        return (TClient) tclientbuilderBuilder.build();
    }
}
