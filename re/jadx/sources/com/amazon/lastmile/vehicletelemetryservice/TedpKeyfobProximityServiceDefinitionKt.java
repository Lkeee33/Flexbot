package com.amazon.lastmile.vehicletelemetryservice;

import com.amazon.lastmile.mobile.services.ServiceDefinition;
import com.amazon.lastmile.mobile.services.rpc.RpcChannel;
import com.amazon.lastmile.mobile.services.rpc.RpcMethod;
import com.amazon.lastmile.mobile.services.rpc.RpcMethod3;
import com.amazon.lastmile.vehicletelemetryservice.models.KeyfobProximity;
import com.amazon.lastmile.vehicletelemetryservice.models.TelemetryEventRequest;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.serialization.BinaryFormat;

/* JADX INFO: compiled from: TedpKeyfobProximityServiceDefinition.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"name", "", "TedpKeyfobProximityServiceDefinition", "Lcom/amazon/lastmile/mobile/services/ServiceDefinition;", "Lcom/amazon/lastmile/vehicletelemetryservice/TedpKeyfobProximityService;", "getTedpKeyfobProximityServiceDefinition", "()Lcom/amazon/lastmile/mobile/services/ServiceDefinition;", "vehicle-telemetry-service-internal.release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class TedpKeyfobProximityServiceDefinitionKt {
    private static final ServiceDefinition<TedpKeyfobProximityService> TedpKeyfobProximityServiceDefinition;
    private static final String name = "com.amazon.lastmile.vehicletelemetryservice.TedpKeyfobProximityService";

    static {
        RpcMethod.Companion companion = RpcMethod.INSTANCE;
        TedpKeyfobProximityServiceDefinition = new ServiceDefinition<>(name, 1, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("subscribeKeyfobProximity", new RpcMethod3(Reflection.typeOf(TelemetryEventRequest.class), Reflection.typeOf(KeyfobProximity.class), new Function3<TedpKeyfobProximityService, BinaryFormat, byte[], Flow<? extends byte[]>>() { // from class: com.amazon.lastmile.vehicletelemetryservice.TedpKeyfobProximityServiceDefinitionKt$special$$inlined$create3$1
            @Override // kotlin.jvm.functions.Function3
            public final Flow<byte[]> invoke(TedpKeyfobProximityService tedpKeyfobProximityService, final BinaryFormat format, byte[] input) {
                Intrinsics.checkNotNullParameter(format, "format");
                Intrinsics.checkNotNullParameter(input, "input");
                format.getClass();
                final Flow<KeyfobProximity> flowSubscribeKeyfobProximity = tedpKeyfobProximityService.subscribeKeyfobProximity((TelemetryEventRequest) format.decodeFromByteArray(TelemetryEventRequest.INSTANCE.serializer(), input));
                return new Flow<byte[]>() { // from class: com.amazon.lastmile.vehicletelemetryservice.TedpKeyfobProximityServiceDefinitionKt$special$$inlined$create3$1.1

                    /* JADX INFO: renamed from: com.amazon.lastmile.vehicletelemetryservice.TedpKeyfobProximityServiceDefinitionKt$special$$inlined$create3$1$1$2, reason: invalid class name */
                    /* JADX INFO: compiled from: Emitters.kt */
                    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                    public static final class AnonymousClass2<T> implements FlowCollector {
                        final /* synthetic */ FlowCollector $this_unsafeFlow;
                        final /* synthetic */ BinaryFormat receiver$inlined;

                        /* JADX INFO: renamed from: com.amazon.lastmile.vehicletelemetryservice.TedpKeyfobProximityServiceDefinitionKt$special$$inlined$create3$1$1$2$1, reason: invalid class name and collision with other inner class name */
                        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                        @DebugMetadata(c = "com.amazon.lastmile.vehicletelemetryservice.TedpKeyfobProximityServiceDefinitionKt$special$$inlined$create3$1$1$2", f = "TedpKeyfobProximityServiceDefinition.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
                        public static final class C02761 extends ContinuationImpl {
                            int I$0;
                            Object L$0;
                            Object L$1;
                            Object L$2;
                            Object L$3;
                            int label;
                            /* synthetic */ Object result;

                            public C02761(Continuation continuation) {
                                super(continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                this.result = obj;
                                this.label |= Integer.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(FlowCollector flowCollector, BinaryFormat binaryFormat) {
                            this.$this_unsafeFlow = flowCollector;
                            this.receiver$inlined = binaryFormat;
                        }

                        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                        /* JADX WARN: Type inference fix 'apply assigned field type' failed
                        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
                        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                         */
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj, Continuation continuation) {
                            C02761 c02761;
                            if (continuation instanceof C02761) {
                                c02761 = (C02761) continuation;
                                int i2 = c02761.label;
                                if ((i2 & Integer.MIN_VALUE) != 0) {
                                    c02761.label = i2 - Integer.MIN_VALUE;
                                } else {
                                    c02761 = new C02761(continuation);
                                }
                            } else {
                                c02761 = new C02761(continuation);
                            }
                            Object obj2 = c02761.result;
                            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            int i3 = c02761.label;
                            if (i3 == 0) {
                                ResultKt.throwOnFailure(obj2);
                                FlowCollector flowCollector = this.$this_unsafeFlow;
                                BinaryFormat binaryFormat = this.receiver$inlined;
                                binaryFormat.getClass();
                                byte[] bArrEncodeToByteArray = binaryFormat.encodeToByteArray(KeyfobProximity.INSTANCE.serializer(), obj);
                                c02761.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                                c02761.L$1 = SpillingKt.nullOutSpilledVariable(c02761);
                                c02761.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                                c02761.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                                c02761.I$0 = 0;
                                c02761.label = 1;
                                if (flowCollector.emit(bArrEncodeToByteArray, c02761) == coroutine_suspended) {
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
                    public Object collect(FlowCollector<? super byte[]> flowCollector, Continuation continuation) {
                        Object objCollect = flowSubscribeKeyfobProximity.collect(new AnonymousClass2(flowCollector, format), continuation);
                        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                    }
                };
            }
        }))), new TedpKeyfobProximityServiceDefinitionKt$$ExternalSyntheticLambda0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TedpKeyfobProximityService TedpKeyfobProximityServiceDefinition$lambda$0(final RpcChannel channel, Integer num) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        return new TedpKeyfobProximityService() { // from class: com.amazon.lastmile.vehicletelemetryservice.TedpKeyfobProximityServiceDefinitionKt$TedpKeyfobProximityServiceDefinition$2$1
            @Override // com.amazon.lastmile.vehicletelemetryservice.TedpKeyfobProximityService
            public Flow<KeyfobProximity> subscribeKeyfobProximity(TelemetryEventRequest request) {
                Intrinsics.checkNotNullParameter(request, "request");
                RpcChannel rpcChannel = channel;
                BinaryFormat format = rpcChannel.getFormat();
                format.getClass();
                final Flow<byte[]> flow_call3 = rpcChannel._call3("com.amazon.lastmile.vehicletelemetryservice.TedpKeyfobProximityService/subscribeKeyfobProximity", format.encodeToByteArray(TelemetryEventRequest.INSTANCE.serializer(), request));
                final BinaryFormat format2 = rpcChannel.getFormat();
                return new Flow<KeyfobProximity>() { // from class: com.amazon.lastmile.vehicletelemetryservice.TedpKeyfobProximityServiceDefinitionKt$TedpKeyfobProximityServiceDefinition$2$1$subscribeKeyfobProximity$$inlined$call3$1

                    /* JADX INFO: renamed from: com.amazon.lastmile.vehicletelemetryservice.TedpKeyfobProximityServiceDefinitionKt$TedpKeyfobProximityServiceDefinition$2$1$subscribeKeyfobProximity$$inlined$call3$1$2, reason: invalid class name */
                    /* JADX INFO: compiled from: Emitters.kt */
                    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                    public static final class AnonymousClass2<T> implements FlowCollector {
                        final /* synthetic */ FlowCollector $this_unsafeFlow;
                        final /* synthetic */ BinaryFormat receiver$inlined;

                        /* JADX INFO: renamed from: com.amazon.lastmile.vehicletelemetryservice.TedpKeyfobProximityServiceDefinitionKt$TedpKeyfobProximityServiceDefinition$2$1$subscribeKeyfobProximity$$inlined$call3$1$2$1, reason: invalid class name */
                        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                        @DebugMetadata(c = "com.amazon.lastmile.vehicletelemetryservice.TedpKeyfobProximityServiceDefinitionKt$TedpKeyfobProximityServiceDefinition$2$1$subscribeKeyfobProximity$$inlined$call3$1$2", f = "TedpKeyfobProximityServiceDefinition.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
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

                        public AnonymousClass2(FlowCollector flowCollector, BinaryFormat binaryFormat) {
                            this.$this_unsafeFlow = flowCollector;
                            this.receiver$inlined = binaryFormat;
                        }

                        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                        /* JADX WARN: Multi-variable type inference failed */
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
                                BinaryFormat binaryFormat = this.receiver$inlined;
                                binaryFormat.getClass();
                                Object objDecodeFromByteArray = binaryFormat.decodeFromByteArray(KeyfobProximity.INSTANCE.serializer(), (byte[]) obj);
                                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                                anonymousClass1.I$0 = 0;
                                anonymousClass1.label = 1;
                                if (flowCollector.emit(objDecodeFromByteArray, anonymousClass1) == coroutine_suspended) {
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
                    public Object collect(FlowCollector<? super KeyfobProximity> flowCollector, Continuation continuation) {
                        Object objCollect = flow_call3.collect(new AnonymousClass2(flowCollector, format2), continuation);
                        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                    }
                };
            }
        };
    }

    public static final ServiceDefinition<TedpKeyfobProximityService> getTedpKeyfobProximityServiceDefinition() {
        return TedpKeyfobProximityServiceDefinition;
    }
}
