package com.amazon.flex.scheduling.analytics.metrics;

import androidx.exifinterface.media.ExifInterface;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazonaws.auth.policy.internal.JsonDocumentFields;
import kotlin.Metadata;

/* JADX INFO: compiled from: RabbitMetricsFactory.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\u001a\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u0003\u0012\u0004\u0012\u00020\u00050\u0004¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/analytics/metrics/RabbitMetricsFactory;", "Element", JsonDocumentFields.ACTION, ExifInterface.TAG_MODEL, "Lcom/amazon/flex/scheduling/analytics/metrics/SchedulingMetricsFactory;", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/RabbitMetric;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RabbitMetricsFactory<Element, Action, Model> extends SchedulingMetricsFactory<Element, Action, Model, RabbitMetric> {
}
