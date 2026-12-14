package com.amazon.android.quality;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;

/* JADX INFO: compiled from: QualityStats.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002J\b\u0010\u0003\u001a\u00020\u0004H&J\r\u0010\u0005\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0006J\r\u0010\u0007\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0006J\r\u0010\b\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0006¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/android/quality/QualityStats;", ExifInterface.GPS_DIRECTION_TRUE, "", "collectStatSample", "", "getQualityMetric", "()Ljava/lang/Object;", "getAvgQualityMetric", "getMaxQualityMetric", "AppQualityStatsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface QualityStats<T> {
    void collectStatSample();

    T getAvgQualityMetric();

    T getMaxQualityMetric();

    T getQualityMetric();
}
