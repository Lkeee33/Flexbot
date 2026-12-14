package com.amazonaws.metrics.internal;

import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import com.amazon.switchyard.logging.util.LogConstants;
import com.amazonaws.Request;
import com.amazonaws.metrics.AwsSdkMetrics;
import com.amazonaws.metrics.SimpleThroughputMetricType;
import com.amazonaws.metrics.ThroughputMetricType;
import com.amazonaws.services.s3.BuildConfig;

/* JADX INFO: loaded from: classes18.dex */
public enum ServiceMetricTypeGuesser {
    ;

    public static ThroughputMetricType guessThroughputMetricType(Request<?> request, String str, String str2) {
        if (AwsSdkMetrics.isMetricsEnabled() && request.getOriginalRequest().getClass().getName().startsWith(BuildConfig.LIBRARY_PACKAGE_NAME)) {
            return new SimpleThroughputMetricType(TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m(LogConstants.S3, str), request.getServiceName(), TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m(LogConstants.S3, str2));
        }
        return null;
    }
}
