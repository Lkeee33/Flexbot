package com.amazon.rabbit.android.deeplink.impl;

import android.net.Uri;
import com.amazon.rabbit.android.deeplink.activity.DeepLinkMetricsRecorder;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventNames;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeepLinkMetricsRecorderImpl.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/deeplink/impl/DeepLinkMetricsRecorderImpl;", "Lcom/amazon/rabbit/android/deeplink/activity/DeepLinkMetricsRecorder;", "mobileAnalyticsHelper", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;", "<init>", "(Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;)V", "recordLinkReceived", "", "uri", "Landroid/net/Uri;", "success", "", "RabbitDeepLinking-Android-Impl_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DeepLinkMetricsRecorderImpl implements DeepLinkMetricsRecorder {
    private final MobileAnalyticsHelper mobileAnalyticsHelper;

    @Inject
    public DeepLinkMetricsRecorderImpl(MobileAnalyticsHelper mobileAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(mobileAnalyticsHelper, "mobileAnalyticsHelper");
        this.mobileAnalyticsHelper = mobileAnalyticsHelper;
    }

    @Override // com.amazon.rabbit.android.deeplink.activity.DeepLinkMetricsRecorder
    public void recordLinkReceived(Uri uri, boolean success) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.mobileAnalyticsHelper.record(new RabbitMetric(EventNames.APP_RECEIVED_UNIVERSAL_LINK).addAttribute(EventAttributes.URL, uri.toString()).addSuccessMetric(success));
    }
}
