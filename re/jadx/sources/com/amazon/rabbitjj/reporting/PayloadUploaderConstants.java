package com.amazon.rabbitjj.reporting;

import kotlin.Metadata;

/* JADX INFO: compiled from: PayloadUploaderConstants.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbitjj/reporting/PayloadUploaderConstants;", "", "<init>", "()V", "JJ_TOPIC_NAME_PROD", "", "JJ_TOPIC_NAME_BETA", "RABBIT_JJ_TOPIC_NAME_PROD", "RABBIT_JJ_TOPIC_NAME_BETA", "PLATFORM_METRICS_TOPIC_NAME_PROD", "PLATFORM_METRICS_TOPIC_NAME_BETA", "impl_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PayloadUploaderConstants {
    public static final PayloadUploaderConstants INSTANCE = new PayloadUploaderConstants();
    public static final String JJ_TOPIC_NAME_BETA = "JackJackMetricOffloadingBeta";
    public static final String JJ_TOPIC_NAME_PROD = "JackJackMetricOffloading";
    public static final String PLATFORM_METRICS_TOPIC_NAME_BETA = "AmeliaPlatformMetricOffloadingBeta";
    public static final String PLATFORM_METRICS_TOPIC_NAME_PROD = "AmeliaPlatformMetricOffloading";
    public static final String RABBIT_JJ_TOPIC_NAME_BETA = "RabbitJJAndroidMetricOffloadingBeta";
    public static final String RABBIT_JJ_TOPIC_NAME_PROD = "RabbitJJAndroidMetricOffloading";

    private PayloadUploaderConstants() {
    }
}
