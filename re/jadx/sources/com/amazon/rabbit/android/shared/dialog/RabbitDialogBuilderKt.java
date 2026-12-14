package com.amazon.rabbit.android.shared.dialog;

import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import kotlin.Metadata;

/* JADX INFO: compiled from: RabbitDialogBuilder.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"ACKNOWLEDGMENT_TYPE_POSITIVE", "", "ACKNOWLEDGMENT_TYPE_NEGATIVE", "userAcknowledgedDialogMetric", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/RabbitMetric;", "RabbitAndroidCommon_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class RabbitDialogBuilderKt {
    private static final int ACKNOWLEDGMENT_TYPE_NEGATIVE = 0;
    private static final int ACKNOWLEDGMENT_TYPE_POSITIVE = 1;
    private static RabbitMetric userAcknowledgedDialogMetric;
}
