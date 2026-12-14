package aws.smithy.kotlin.runtime.client;

import aws.smithy.kotlin.runtime.util.Buildable;

/* JADX INFO: compiled from: SdkClientConfig.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface SdkClientConfig {

    /* JADX INFO: compiled from: SdkClientConfig.kt */
    public interface Builder<TConfig extends SdkClientConfig> extends Buildable<TConfig> {
        LogMode getLogMode();

        void setLogMode(LogMode logMode);
    }
}
