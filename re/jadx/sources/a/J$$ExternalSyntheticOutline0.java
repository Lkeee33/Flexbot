package a;

import aws.sdk.kotlin.runtime.http.middleware.AwsRetryHeaderMiddleware;
import aws.sdk.kotlin.services.comprehend.ComprehendClient;
import aws.sdk.kotlin.services.comprehend.DefaultComprehendClient;
import aws.smithy.kotlin.runtime.auth.awssigning.AwsSigningAttributes;
import aws.smithy.kotlin.runtime.awsprotocol.AwsAttributes;
import aws.smithy.kotlin.runtime.client.SdkClientOption;
import aws.smithy.kotlin.runtime.collections.AttributeKey;
import aws.smithy.kotlin.runtime.collections.AttributesKt;
import aws.smithy.kotlin.runtime.http.operation.HttpOperationContext;
import aws.smithy.kotlin.runtime.http.operation.SdkHttpOperation;
import aws.smithy.kotlin.runtime.operation.ExecutionContext;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazon.rabbitmobilemetrics.keys.EventMetrics;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class J$$ExternalSyntheticOutline0 {
    public static int m(int i2, int i3, boolean z2) {
        return (Boolean.hashCode(z2) + i2) * i3;
    }

    public static void m(int i2, RabbitMetric rabbitMetric, EventMetrics eventMetrics, MobileAnalyticsHelper mobileAnalyticsHelper, RabbitMetric rabbitMetric2) {
        rabbitMetric.addMetric(eventMetrics, (Number) Integer.valueOf(i2));
        mobileAnalyticsHelper.record(rabbitMetric2);
    }

    public static void m(DefaultComprehendClient defaultComprehendClient, ExecutionContext executionContext, String str, SdkHttpOperation sdkHttpOperation) {
        defaultComprehendClient.getClass();
        HttpOperationContext.INSTANCE.getClass();
        AttributeKey attemptTimeout = HttpOperationContext.getAttemptTimeout();
        ComprehendClient.Config config = defaultComprehendClient.config;
        config.getClass();
        AttributesKt.putIfAbsentNotNull(executionContext, attemptTimeout, null);
        AttributesKt.putIfAbsentNotNull(executionContext, HttpOperationContext.getCallTimeout(), null);
        SdkClientOption.INSTANCE.getClass();
        AttributesKt.putIfAbsent(executionContext, SdkClientOption.getClientName(), config.clientName);
        AttributesKt.putIfAbsent(executionContext, SdkClientOption.getLogMode(), config.logMode);
        AttributesKt.putIfAbsentNotNull(executionContext, SdkClientOption.getIdempotencyTokenProvider(), config.idempotencyTokenProvider);
        AwsAttributes.INSTANCE.getClass();
        AttributeKey region = AwsAttributes.getRegion();
        String str2 = config.region;
        AttributesKt.putIfAbsentNotNull(executionContext, region, str2);
        AwsSigningAttributes.INSTANCE.getClass();
        AttributesKt.putIfAbsentNotNull(executionContext, AwsSigningAttributes.getSigningRegion(), str2);
        AttributesKt.putIfAbsent(executionContext, AwsSigningAttributes.getSigningService(), "comprehend");
        AttributesKt.putIfAbsent(executionContext, AwsSigningAttributes.getCredentialsProvider(), config.credentialsProvider);
        AwsRetryHeaderMiddleware awsRetryHeaderMiddleware = new AwsRetryHeaderMiddleware();
        Intrinsics.checkNotNullParameter(awsRetryHeaderMiddleware, str);
        awsRetryHeaderMiddleware.install(sdkHttpOperation);
    }
}
