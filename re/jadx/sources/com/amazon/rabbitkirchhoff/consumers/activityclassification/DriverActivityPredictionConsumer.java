package com.amazon.rabbitkirchhoff.consumers.activityclassification;

import com.amazon.kirchhoff.nodes.DataConsumer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.SharedFlow;

/* JADX INFO: compiled from: ActivityClassification.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbitkirchhoff/consumers/activityclassification/DriverActivityPredictionConsumer;", "Lcom/amazon/kirchhoff/nodes/DataConsumer;", "LastMileOnboardSensorML-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DriverActivityPredictionConsumer extends DataConsumer {

    /* JADX INFO: compiled from: ActivityClassification.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static <DataType> Object receiveFromInputFlow(DriverActivityPredictionConsumer driverActivityPredictionConsumer, SharedFlow<? extends DataType> sharedFlow, Function2<? super DataType, ? super Continuation<? super Unit>, ? extends Object> function2, Function2<? super Throwable, ? super Continuation<? super Unit>, ? extends Object> function3, Function2<? super Throwable, ? super Continuation<? super Unit>, ? extends Object> function4, Continuation<? super Unit> continuation) {
            return DriverActivityPredictionConsumer.super.receiveFromInputFlow(sharedFlow, function2, function3, function4, continuation);
        }
    }
}
