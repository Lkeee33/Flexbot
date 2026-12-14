package com.amazon.rabbit.android.accessinformation.repository;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.accessinformation.api.repository.SecureAccessPreferences;
import com.amazon.rabbit.android.data.preferences.Scope;
import com.amazon.rabbit.android.keyforbusiness.lockbox.common.HandleDeliveryExceptionTask;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: SecureAccessToastAlertShownStore.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 0)
@Singleton
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\u000eJ\u001d\u0010\u000f\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\u0011J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0010H\u0016R&\u0010\u0004\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\b0\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/repository/SecureAccessToastAlertShownStore;", "Lcom/amazon/rabbit/android/accessinformation/api/repository/SecureAccessPreferences;", "<init>", "()V", "stopsWhereToastAlertWasShown", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "", "", "wasAlertShownForStopOnIngress", "Lkotlinx/coroutines/flow/Flow;", "", "stopId", HandleDeliveryExceptionTask.KEY_INGRESS_POINT, "wasAlertShownForStopOnIngress$RabbitAndroidAccessInformation_release", "recordAlertShownForStopOnIngress", "", "recordAlertShownForStopOnIngress$RabbitAndroidAccessInformation_release", "getScope", "Lcom/amazon/rabbit/android/data/preferences/Scope;", "clear", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SecureAccessToastAlertShownStore implements SecureAccessPreferences {
    public static final int $stable = 8;
    private final MutableStateFlow<Map<String, Set<String>>> stopsWhereToastAlertWasShown = StateFlowKt.MutableStateFlow(MapsKt__MapsKt.emptyMap());

    @Inject
    public SecureAccessToastAlertShownStore() {
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public void clear() {
        MutableStateFlow<Map<String, Set<String>>> mutableStateFlow = this.stopsWhereToastAlertWasShown;
        while (!mutableStateFlow.compareAndSet(mutableStateFlow.getValue(), MapsKt__MapsKt.emptyMap())) {
        }
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public Scope getScope() {
        return Scope.DEVICE;
    }

    public final void recordAlertShownForStopOnIngress$RabbitAndroidAccessInformation_release(String stopId, String ingressPoint) {
        Map<String, Set<String>> value;
        Map<String, Set<String>> mutableMap;
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(ingressPoint, "ingressPoint");
        MutableStateFlow<Map<String, Set<String>>> mutableStateFlow = this.stopsWhereToastAlertWasShown;
        do {
            value = mutableStateFlow.getValue();
            Map<String, Set<String>> map = value;
            mutableMap = MapsKt__MapsKt.toMutableMap(map);
            Set<String> mutableSet = CollectionsKt___CollectionsKt.toMutableSet(map.getOrDefault(stopId, SetsKt__SetsKt.emptySet()));
            mutableSet.add(ingressPoint);
            mutableMap.put(stopId, mutableSet);
        } while (!mutableStateFlow.compareAndSet(value, mutableMap));
    }

    public final Flow<Boolean> wasAlertShownForStopOnIngress$RabbitAndroidAccessInformation_release(final String stopId, final String ingressPoint) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(ingressPoint, "ingressPoint");
        final MutableStateFlow<Map<String, Set<String>>> mutableStateFlow = this.stopsWhereToastAlertWasShown;
        return new Flow<Boolean>() { // from class: com.amazon.rabbit.android.accessinformation.repository.SecureAccessToastAlertShownStore$wasAlertShownForStopOnIngress$$inlined$map$1

            /* JADX INFO: renamed from: com.amazon.rabbit.android.accessinformation.repository.SecureAccessToastAlertShownStore$wasAlertShownForStopOnIngress$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ String $ingressPoint$inlined;
                final /* synthetic */ String $stopId$inlined;
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.amazon.rabbit.android.accessinformation.repository.SecureAccessToastAlertShownStore$wasAlertShownForStopOnIngress$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.amazon.rabbit.android.accessinformation.repository.SecureAccessToastAlertShownStore$wasAlertShownForStopOnIngress$$inlined$map$1$2", f = "SecureAccessToastAlertShownStore.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector, String str, String str2) {
                    this.$this_unsafeFlow = flowCollector;
                    this.$stopId$inlined = str;
                    this.$ingressPoint$inlined = str2;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i2 = anonymousClass1.label;
                        if ((i2 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i2 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i3 = anonymousClass1.label;
                    if (i3 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        Set set = (Set) ((Map) obj).get(this.$stopId$inlined);
                        Boolean boolBoxBoolean = Boxing.boxBoolean(set != null ? set.contains(this.$ingressPoint$inlined) : false);
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                        anonymousClass1.I$0 = 0;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(boolBoxBoolean, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i3 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Boolean> flowCollector, Continuation continuation) {
                Object objCollect = mutableStateFlow.collect(new AnonymousClass2(flowCollector, stopId, ingressPoint), continuation);
                return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
    }
}
