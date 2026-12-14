package com.amazon.rabbit.dvic.kmp.impl.metrics;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: DvicMetricsReporter.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J)\u0010\u0006\u001a\u0002H\u0007\"\u0004\b\u0000\u0010\u00072\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00070\tH&¢\u0006\u0002\u0010\nJ:\u0010\u000b\u001a\u0002H\u0007\"\u0004\b\u0000\u0010\u00072\u0006\u0010\u0004\u001a\u00020\u00052\u001c\u0010\b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00070\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\fH¦@¢\u0006\u0002\u0010\u000e¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricsReporter;", "", "report", "", "event", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent;", "reportTimed", ExifInterface.GPS_DIRECTION_TRUE, "operation", "Lkotlin/Function0;", "(Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "reportTimedSuspend", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Lcom/amazon/rabbit/dvic/kmp/impl/metrics/DvicMetricEvent;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dvic-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DvicMetricsReporter {
    void report(DvicMetricEvent event);

    <T> T reportTimed(DvicMetricEvent event, Function0<? extends T> operation);

    <T> Object reportTimedSuspend(DvicMetricEvent dvicMetricEvent, Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super T> continuation);
}
