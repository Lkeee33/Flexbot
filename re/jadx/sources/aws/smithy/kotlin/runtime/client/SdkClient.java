package aws.smithy.kotlin.runtime.client;

import aws.smithy.kotlin.runtime.util.Buildable;
import java.io.Closeable;

/* JADX INFO: compiled from: SdkClient.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface SdkClient extends Closeable {

    /* JADX INFO: compiled from: SdkClient.kt */
    public interface Builder<TConfig extends SdkClientConfig, TConfigBuilder extends SdkClientConfig.Builder<TConfig>, TClient extends SdkClient> extends Buildable<TClient> {
        TConfigBuilder getConfig();
    }
}
