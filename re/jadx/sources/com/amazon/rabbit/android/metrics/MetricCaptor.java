package com.amazon.rabbit.android.metrics;

import androidx.exifinterface.media.ExifInterface;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazon.rabbit.android.metrics.Stat;
import kotlin.Metadata;

/* JADX INFO: compiled from: MetricCaptor.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003J\u0015\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00020\u0006H&¢\u0006\u0002\u0010\u0007J\u001d\u0010\b\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00028\u0000H&¢\u0006\u0002\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/metrics/MetricCaptor;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/amazon/rabbit/android/metrics/Stat;", "", "start", "rabbitEvent", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/RabbitMetric;", "(Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/RabbitMetric;)Lcom/amazon/rabbit/android/metrics/Stat;", "stop", "", "(Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/RabbitMetric;Lcom/amazon/rabbit/android/metrics/Stat;)V", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface MetricCaptor<T extends Stat> {
    T start(RabbitMetric rabbitEvent);

    void stop(RabbitMetric rabbitEvent, T start);
}
