package com.amazon.android.quality;

import androidx.exifinterface.media.ExifInterface;
import com.amazon.android.quality.QualityMetrics;
import kotlin.Metadata;

/* JADX INFO: compiled from: QualityMetrics.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\bf\u0018\u0000*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u00002\u00020\u0002J\u0015\u0010\u0003\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0005J\u0015\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0005¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/android/quality/QualityMetrics;", ExifInterface.GPS_DIRECTION_TRUE, "", "sum", "other", "(Lcom/amazon/android/quality/QualityMetrics;)Lcom/amazon/android/quality/QualityMetrics;", "max", "AppQualityStatsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface QualityMetrics<T extends QualityMetrics<T>> {
    T max(T other);

    T sum(T other);
}
