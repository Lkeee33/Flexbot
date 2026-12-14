package com.amazon.rabbit.lux.publishers.minerva;

import androidx.compose.foundation.BasicTooltipKt$$ExternalSyntheticOutline1;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.text.TextInclusionStrategy$Companion$$ExternalSyntheticLambda0;
import androidx.datastore.DataStoreDelegateKt$$ExternalSyntheticOutline0;
import androidx.work.impl.model.Preference$$ExternalSyntheticOutline0;
import com.amazon.maps.engagement.viewmodel.ContextualFeedbackViewModel$$ExternalSyntheticLambda3;
import com.amazon.minerva.client.thirdparty.api.AggregatedMetricEvent;
import com.amazon.minerva.client.thirdparty.api.AmazonMinervaV2;
import com.amazon.minerva.client.thirdparty.api.MetricEvent;
import com.amazon.minerva.client.thirdparty.api.callback.MetricRecordCallback;
import com.amazon.minerva.client.thirdparty.api.callback.MetricRecordStatus;
import com.amazon.rabbit.lux.publishers.minerva.datasource.EventDroppedCallback;
import com.amazon.rabbit.lux.publishers.minerva.datasource.LuxMetricStore;
import com.amazon.rabbit.lux.publishers.minerva.datasource.MetricInput;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: LuxMinervaMetricsRepository.kt */
/* JADX INFO: loaded from: classes16.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B'\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0003H\u0016J*\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00182\u0018\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00130\u001aH\u0016J\b\u0010\u001c\u001a\u00020\u0013H\u0002J\u0010\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0003H\u0002J\u0018\u0010\u001e\u001a\u00020\u0013*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030 0\u001fH\u0002J\u0010\u0010!\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\u0003H\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/amazon/rabbit/lux/publishers/minerva/LuxMinervaMetricsRepositoryImpl;", "Lcom/amazon/rabbit/lux/publishers/minerva/LuxMinervaMetricsRepository;", "Lcom/amazon/rabbit/lux/publishers/minerva/datasource/EventDroppedCallback;", "Lcom/amazon/minerva/client/thirdparty/api/MetricEvent;", "metricStore", "Lcom/amazon/rabbit/lux/publishers/minerva/datasource/LuxMetricStore;", "metricClient", "Lcom/amazon/minerva/client/thirdparty/api/AmazonMinervaV2;", "dispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "<init>", "(Lcom/amazon/rabbit/lux/publishers/minerva/datasource/LuxMetricStore;Lcom/amazon/minerva/client/thirdparty/api/AmazonMinervaV2;Lkotlinx/coroutines/CoroutineDispatcher;)V", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "aggregatedMetrics", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lcom/amazon/minerva/client/thirdparty/api/AggregatedMetricEvent;", "uploadMetrics", "", "recordMetric", "data", "aggregateMetric", "aggEvent", "Lcom/amazon/rabbit/lux/publishers/minerva/AggEvent;", "aggregator", "Lkotlin/Function2;", "", "flushAggregatedMetrics", "retryThrottledRecordMetric", "flushMetrics", "", "Lcom/amazon/rabbit/lux/publishers/minerva/datasource/MetricInput;", "onEventDropped", "event", "RabbitAndroidLuxCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LuxMinervaMetricsRepositoryImpl implements LuxMinervaMetricsRepository, EventDroppedCallback<MetricEvent> {
    public static final int $stable = 8;
    private final ConcurrentHashMap<String, AggregatedMetricEvent> aggregatedMetrics;
    private final CoroutineScope coroutineScope;
    private final AmazonMinervaV2 metricClient;
    private final LuxMetricStore<MetricEvent> metricStore;

    /* JADX INFO: compiled from: LuxMinervaMetricsRepository.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MetricRecordStatus.values().length];
            try {
                iArr[MetricRecordStatus.THROTTLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MetricRecordStatus.INVALID_METRIC_EVENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.amazon.rabbit.lux.publishers.minerva.LuxMinervaMetricsRepositoryImpl$uploadMetrics$1, reason: invalid class name */
    /* JADX INFO: compiled from: LuxMinervaMetricsRepository.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.amazon.rabbit.lux.publishers.minerva.LuxMinervaMetricsRepositoryImpl$uploadMetrics$1", f = "LuxMinervaMetricsRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = LuxMinervaMetricsRepositoryImpl.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            LuxMinervaMetricsRepositoryImpl.this.flushAggregatedMetrics();
            LuxMinervaMetricsRepositoryImpl luxMinervaMetricsRepositoryImpl = LuxMinervaMetricsRepositoryImpl.this;
            luxMinervaMetricsRepositoryImpl.flushMetrics(luxMinervaMetricsRepositoryImpl.metricStore.receiveAvailableBatchedEvents());
            return Unit.INSTANCE;
        }
    }

    public LuxMinervaMetricsRepositoryImpl(LuxMetricStore<MetricEvent> metricStore, AmazonMinervaV2 metricClient, CoroutineDispatcher dispatcher) {
        Intrinsics.checkNotNullParameter(metricStore, "metricStore");
        Intrinsics.checkNotNullParameter(metricClient, "metricClient");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.metricStore = metricStore;
        this.metricClient = metricClient;
        this.coroutineScope = DataStoreDelegateKt$$ExternalSyntheticOutline0.m(null, 1, null, dispatcher);
        this.aggregatedMetrics = new ConcurrentHashMap<>();
    }

    public /* synthetic */ LuxMinervaMetricsRepositoryImpl(LuxMetricStore luxMetricStore, AmazonMinervaV2 amazonMinervaV2, CoroutineDispatcher coroutineDispatcher, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(luxMetricStore, amazonMinervaV2, (i2 & 4) != 0 ? Dispatchers.getIO() : coroutineDispatcher);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AggregatedMetricEvent aggregateMetric$lambda$0(AggEvent aggEvent, Function2 function2, String str, AggregatedMetricEvent aggregatedMetricEvent) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        AggregatedMetricEvent aggregatedMetricEvent2 = aggregatedMetricEvent == null ? new AggregatedMetricEvent(aggEvent.getGroupId(), aggEvent.getSchemaId()) : aggregatedMetricEvent;
        function2.invoke(aggregatedMetricEvent2, Boolean.valueOf(aggregatedMetricEvent != null));
        return aggregatedMetricEvent2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AggregatedMetricEvent aggregateMetric$lambda$1(Function2 function2, Object obj, Object obj2) {
        return (AggregatedMetricEvent) function2.invoke(obj, obj2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void flushAggregatedMetrics() {
        Enumeration<String> enumerationKeys = this.aggregatedMetrics.keys();
        Intrinsics.checkNotNullExpressionValue(enumerationKeys, "keys(...)");
        ArrayList list = Collections.list(enumerationKeys);
        Intrinsics.checkNotNullExpressionValue(list, "list(...)");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AggregatedMetricEvent aggregatedMetricEventRemove = this.aggregatedMetrics.remove((String) it.next());
            if (aggregatedMetricEventRemove != null) {
                this.metricStore.put(new MetricInput<>(aggregatedMetricEventRemove, false), this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void flushMetrics(final List<MetricInput<MetricEvent>> list) {
        List<MetricInput<MetricEvent>> list2 = list;
        final HashMap map = new HashMap();
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            MetricInput metricInput = (MetricInput) it.next();
            map.put(metricInput.getEvent(), metricInput);
        }
        MetricRecordCallback metricRecordCallback = new MetricRecordCallback() { // from class: com.amazon.rabbit.lux.publishers.minerva.LuxMinervaMetricsRepositoryImpl$$ExternalSyntheticLambda0
            @Override // com.amazon.minerva.client.thirdparty.api.callback.MetricRecordCallback
            public final void onError(MetricRecordStatus metricRecordStatus, MetricEvent metricEvent) {
                LuxMinervaMetricsRepositoryImpl.flushMetrics$lambda$1(map, this, list, metricRecordStatus, metricEvent);
            }
        };
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            this.metricClient.record((MetricEvent) ((MetricInput) it2.next()).getEvent(), metricRecordCallback);
        }
        this.metricClient.flush();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void flushMetrics$lambda$1(HashMap map, LuxMinervaMetricsRepositoryImpl luxMinervaMetricsRepositoryImpl, List list, MetricRecordStatus status, MetricEvent event) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(event, "event");
        int i2 = WhenMappings.$EnumSwitchMapping$0[status.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                return;
            }
            Preference$$ExternalSyntheticOutline0.m("metric event was invalid for the following schema: ", event.getSchemaId(), "List", null);
            return;
        }
        Object obj = map.get(event);
        Intrinsics.checkNotNull(obj);
        if (((MetricInput) obj).getThrottled()) {
            TextInclusionStrategy$Companion$$ExternalSyntheticLambda0.m("Event for schema: ", event.getSchemaId(), " was throttled and dropped because event was previously retried", (Throwable) null, "List");
        } else {
            luxMinervaMetricsRepositoryImpl.retryThrottledRecordMetric(event);
            BasicTooltipKt$$ExternalSyntheticOutline1.m("Event for schema: ", event.getSchemaId(), " was throttled and requeued", null, "List");
        }
    }

    private final void retryThrottledRecordMetric(MetricEvent data) {
        this.metricStore.put(new MetricInput<>(data, true), this);
    }

    @Override // com.amazon.rabbit.lux.publishers.minerva.LuxMinervaMetricsRepository
    public void aggregateMetric(final AggEvent aggEvent, final Function2<? super AggregatedMetricEvent, ? super Boolean, Unit> aggregator) {
        Intrinsics.checkNotNullParameter(aggEvent, "aggEvent");
        Intrinsics.checkNotNullParameter(aggregator, "aggregator");
        this.aggregatedMetrics.compute(aggEvent.getKey(), new ContextualFeedbackViewModel$$ExternalSyntheticLambda3(1, new Function2() { // from class: com.amazon.rabbit.lux.publishers.minerva.LuxMinervaMetricsRepositoryImpl$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return LuxMinervaMetricsRepositoryImpl.aggregateMetric$lambda$0(aggEvent, aggregator, (String) obj, (AggregatedMetricEvent) obj2);
            }
        }));
    }

    @Override // com.amazon.rabbit.lux.publishers.minerva.datasource.EventDroppedCallback
    public void onEventDropped(MetricEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        TextInclusionStrategy$Companion$$ExternalSyntheticLambda0.m("Event for schema: ", event.getSchemaId(), " was dropped because the metric store is completely full", (Throwable) null, "LuxMinervaMetricsRepositoryImpl");
    }

    @Override // com.amazon.rabbit.lux.publishers.minerva.LuxMinervaMetricsRepository
    public void recordMetric(MetricEvent data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.metricStore.put(new MetricInput<>(data, false), this);
    }

    @Override // com.amazon.rabbit.lux.publishers.minerva.LuxMinervaMetricsRepository
    public void uploadMetrics() {
        BuildersKt__Builders_commonKt.launch$default(this.coroutineScope, null, null, new AnonymousClass1(null), 3, null);
    }
}
