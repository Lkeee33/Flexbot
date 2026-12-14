package com.amazon.kirchhoff.nodes;

import com.amazon.mobile.attestation.AttestationMetricFlag;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;

/* JADX INFO: compiled from: DataConsumer.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H¦@¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H¦@¢\u0006\u0004\b\u0007\u0010\u0005J \u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH¦@¢\u0006\u0004\b\u000e\u0010\u000fJ \u0010\u0012\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010H¦@¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0014\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH¦@¢\u0006\u0004\b\u0014\u0010\u0015J\u0092\u0001\u0010 \u001a\u00020\r\"\u0004\b\u0000\u0010\u00162\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u00172\"\u0010\u001c\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u00192$\u0010\u001e\u001a \b\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u00192\"\u0010\u001f\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u001d\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u0019H\u0096@¢\u0006\u0004\b \u0010!R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020#0\"8&X¦\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006'À\u0006\u0003"}, d2 = {"Lcom/amazon/kirchhoff/nodes/DataConsumer;", "Lcom/amazon/kirchhoff/nodes/DataNode;", "Lkotlin/Result;", "", "startProcessing-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startProcessing", "stopProcessing-IoAF18A", "stopProcessing", "Lcom/amazon/kirchhoff/nodes/DataProducer;", "producer", "", "flowName", "", "willAddAsConsumerOfProducer", "(Lcom/amazon/kirchhoff/nodes/DataProducer;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/amazon/kirchhoff/nodes/DataConsumerOptions;", "options", "didAddAsConsumerOfProducer", "(Lcom/amazon/kirchhoff/nodes/DataProducer;Lcom/amazon/kirchhoff/nodes/DataConsumerOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "willRemoveAsConsumerOfProducer", "(Lcom/amazon/kirchhoff/nodes/DataProducer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "DataType", "Lkotlinx/coroutines/flow/SharedFlow;", AttestationMetricFlag.FLOW, "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "dataHandler", "", "completionHandler", "exceptionHandler", "receiveFromInputFlow", "(Lkotlinx/coroutines/flow/SharedFlow;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/util/concurrent/atomic/AtomicReference;", "Lcom/amazon/kirchhoff/nodes/ConsumerState;", "getConsumerState", "()Ljava/util/concurrent/atomic/AtomicReference;", "consumerState", "Kirchhoff-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DataConsumer extends DataNode {

    /* JADX INFO: compiled from: DataConsumer.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static <DataType> Object receiveFromInputFlow(DataConsumer dataConsumer, SharedFlow<? extends DataType> sharedFlow, Function2<? super DataType, ? super Continuation<? super Unit>, ? extends Object> function2, Function2<? super Throwable, ? super Continuation<? super Unit>, ? extends Object> function3, Function2<? super Throwable, ? super Continuation<? super Unit>, ? extends Object> function4, Continuation<? super Unit> continuation) {
            return DataConsumer.super.receiveFromInputFlow(sharedFlow, function2, function3, function4, continuation);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [DataType] */
    /* JADX INFO: renamed from: com.amazon.kirchhoff.nodes.DataConsumer$receiveFromInputFlow$2, reason: invalid class name */
    /* JADX INFO: compiled from: DataConsumer.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\n"}, d2 = {"<anonymous>", "", "DataType", "it"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.amazon.kirchhoff.nodes.DataConsumer$receiveFromInputFlow$2", f = "DataConsumer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass2<DataType> extends SuspendLambda implements Function2<DataType, Continuation<? super Boolean>, Object> {
        int label;

        /* JADX INFO: renamed from: com.amazon.kirchhoff.nodes.DataConsumer$receiveFromInputFlow$2$WhenMappings */
        /* JADX INFO: compiled from: DataConsumer.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ConsumerState.values().length];
                try {
                    iArr[ConsumerState.Enabled.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ConsumerState.Stopped.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ConsumerState.Stopping.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[ConsumerState.Paused.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DataConsumer.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(DataType datatype, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass2) create(datatype, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ConsumerState consumerState = DataConsumer.this.getConsumerState().get();
            int i2 = consumerState == null ? -1 : WhenMappings.$EnumSwitchMapping$0[consumerState.ordinal()];
            boolean z2 = false;
            if (i2 != -1) {
                if (i2 == 1) {
                    z2 = true;
                } else if (i2 != 2 && i2 != 3 && i2 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            return Boxing.boxBoolean(z2);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [DataType] */
    /* JADX INFO: renamed from: com.amazon.kirchhoff.nodes.DataConsumer$receiveFromInputFlow$3, reason: invalid class name */
    /* JADX INFO: compiled from: DataConsumer.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\n"}, d2 = {"<anonymous>", "", "DataType", "data"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.amazon.kirchhoff.nodes.DataConsumer$receiveFromInputFlow$3", f = "DataConsumer.kt", i = {0}, l = {107}, m = "invokeSuspend", n = {"data"}, nl = {108}, s = {"L$0"}, v = 2)
    public static final class AnonymousClass3<DataType> extends SuspendLambda implements Function2<DataType, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2<DataType, Continuation<? super Unit>, Object> $dataHandler;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass3(Function2<? super DataType, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$dataHandler = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$dataHandler, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(DataType datatype, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(datatype, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to com.amazon.kirchhoff.nodes.DataConsumer$receiveFromInputFlow$3<DataType> for r4v4 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = r4.L$0
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r4.label
                r3 = 1
                if (r2 == 0) goto L19
                if (r2 != r3) goto L11
                kotlin.ResultKt.throwOnFailure(r5)
                goto L2d
            L11:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L19:
                kotlin.ResultKt.throwOnFailure(r5)
                kotlin.jvm.functions.Function2<DataType, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r5 = r4.$dataHandler
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r4.L$0 = r2
                r4.label = r3
                java.lang.Object r4 = r5.invoke(r0, r4)
                if (r4 != r1) goto L2d
                return r1
            L2d:
                kotlin.Unit r4 = kotlin.Unit.INSTANCE
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.amazon.kirchhoff.nodes.DataConsumer.AnonymousClass3.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Add missing generic type declarations: [DataType] */
    /* JADX INFO: renamed from: com.amazon.kirchhoff.nodes.DataConsumer$receiveFromInputFlow$4, reason: invalid class name */
    /* JADX INFO: compiled from: DataConsumer.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n"}, d2 = {"<anonymous>", "", "DataType", "Lkotlinx/coroutines/flow/FlowCollector;", "cause", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.amazon.kirchhoff.nodes.DataConsumer$receiveFromInputFlow$4", f = "DataConsumer.kt", i = {0}, l = {109}, m = "invokeSuspend", n = {"cause"}, nl = {110}, s = {"L$0"}, v = 2)
    public static final class AnonymousClass4<DataType> extends SuspendLambda implements Function3<FlowCollector<? super DataType>, Throwable, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2<Throwable, Continuation<? super Unit>, Object> $completionHandler;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass4(Function2<? super Throwable, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super AnonymousClass4> continuation) {
            super(3, continuation);
            this.$completionHandler = function2;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(FlowCollector<? super DataType> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(this.$completionHandler, continuation);
            anonymousClass4.L$0 = th;
            return anonymousClass4.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Throwable th = (Throwable) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                Function2<Throwable, Continuation<? super Unit>, Object> function2 = this.$completionHandler;
                this.L$0 = SpillingKt.nullOutSpilledVariable(th);
                this.label = 1;
                if (function2.invoke(th, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [DataType] */
    /* JADX INFO: renamed from: com.amazon.kirchhoff.nodes.DataConsumer$receiveFromInputFlow$5, reason: invalid class name */
    /* JADX INFO: compiled from: DataConsumer.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "DataType", "Lkotlinx/coroutines/flow/FlowCollector;", "exception", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.amazon.kirchhoff.nodes.DataConsumer$receiveFromInputFlow$5", f = "DataConsumer.kt", i = {0}, l = {111}, m = "invokeSuspend", n = {"exception"}, nl = {112}, s = {"L$0"}, v = 2)
    public static final class AnonymousClass5<DataType> extends SuspendLambda implements Function3<FlowCollector<? super DataType>, Throwable, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2<Throwable, Continuation<? super Unit>, Object> $exceptionHandler;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass5(Function2<? super Throwable, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super AnonymousClass5> continuation) {
            super(3, continuation);
            this.$exceptionHandler = function2;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(FlowCollector<? super DataType> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            AnonymousClass5 anonymousClass5 = new AnonymousClass5(this.$exceptionHandler, continuation);
            anonymousClass5.L$0 = th;
            return anonymousClass5.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Throwable th = (Throwable) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                Function2<Throwable, Continuation<? super Unit>, Object> function2 = this.$exceptionHandler;
                this.L$0 = SpillingKt.nullOutSpilledVariable(th);
                this.label = 1;
                if (function2.invoke(th, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    static /* synthetic */ <DataType> Object receiveFromInputFlow$suspendImpl(DataConsumer dataConsumer, SharedFlow<? extends DataType> sharedFlow, Function2<? super DataType, ? super Continuation<? super Unit>, ? extends Object> function2, Function2<? super Throwable, ? super Continuation<? super Unit>, ? extends Object> function3, Function2<? super Throwable, ? super Continuation<? super Unit>, ? extends Object> function4, Continuation<? super Unit> continuation) {
        Object objCollect = FlowKt.collect(FlowKt.m22912catch(FlowKt.onCompletion(FlowKt.onEach(FlowKt.takeWhile(sharedFlow, dataConsumer.new AnonymousClass2(null)), new AnonymousClass3(function2, null)), new AnonymousClass4(function3, null)), new AnonymousClass5(function4, null)), continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    Object didAddAsConsumerOfProducer(DataProducer dataProducer, DataConsumerOptions dataConsumerOptions, Continuation<? super Unit> continuation);

    AtomicReference<ConsumerState> getConsumerState();

    default <DataType> Object receiveFromInputFlow(SharedFlow<? extends DataType> sharedFlow, Function2<? super DataType, ? super Continuation<? super Unit>, ? extends Object> function2, Function2<? super Throwable, ? super Continuation<? super Unit>, ? extends Object> function3, Function2<? super Throwable, ? super Continuation<? super Unit>, ? extends Object> function4, Continuation<? super Unit> continuation) {
        return receiveFromInputFlow$suspendImpl(this, sharedFlow, function2, function3, function4, continuation);
    }

    /* JADX INFO: renamed from: startProcessing-IoAF18A, reason: not valid java name */
    Object mo13063startProcessingIoAF18A(Continuation<? super Result<Boolean>> continuation);

    /* JADX INFO: renamed from: stopProcessing-IoAF18A, reason: not valid java name */
    Object mo13064stopProcessingIoAF18A(Continuation<? super Result<Boolean>> continuation);

    Object willAddAsConsumerOfProducer(DataProducer dataProducer, String str, Continuation<? super Unit> continuation);

    Object willRemoveAsConsumerOfProducer(DataProducer dataProducer, Continuation<? super Unit> continuation);
}
