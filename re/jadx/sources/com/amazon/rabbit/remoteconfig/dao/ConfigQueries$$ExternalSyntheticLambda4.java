package com.amazon.rabbit.remoteconfig.dao;

import aws.smithy.kotlin.runtime.retries.StandardRetryStrategy;
import aws.smithy.kotlin.runtime.retries.delay.RetryTokenBucket;
import com.amazon.lastmile.mobile.http.HttpContentNegotiationComponent;
import io.ktor.client.HttpClientConfig;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes26.dex */
public final /* synthetic */ class ConfigQueries$$ExternalSyntheticLambda4 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ConfigQueries$$ExternalSyntheticLambda4(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return ConfigQueries.upsertFragment$lambda$1((Function1) obj);
            case 1:
                return StandardRetryStrategy.Config.Builder.tokenBucketProperty$lambda$1((RetryTokenBucket) obj);
            default:
                return HttpContentNegotiationComponent.provideContentNegotiationConfig$lambda$0((HttpClientConfig) obj);
        }
    }
}
