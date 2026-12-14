package com.withpersona.sdk2.inquiry.sna;

import android.content.Context;
import com.squareup.workflow1.Worker;
import com.withpersona.sdk2.inquiry.workflows.WorkflowWorker;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: SilentNetworkAuthWorker.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001\u0004¨\u0006\u0005"}, d2 = {"Lcom/withpersona/sdk2/inquiry/sna/SilentNetworkAuthWorker;", "Lcom/squareup/workflow1/Worker;", "Lcom/withpersona/sdk2/inquiry/sna/SnaClient$Response;", "Lcom/withpersona/sdk2/inquiry/workflows/WorkflowWorker;", "Factory", "sna_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SilentNetworkAuthWorker implements Worker<SnaClient.Response>, WorkflowWorker<SnaClient.Response> {
    public final SnaClient snaClient;
    public final int timeoutSeconds;

    /* JADX INFO: compiled from: SilentNetworkAuthWorker.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/inquiry/sna/SilentNetworkAuthWorker$Factory;", "", "<init>", "()V", "sna_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Factory {
        @Inject
        public Factory() {
        }

        public static SilentNetworkAuthWorker create(Context context, SilentNetworkAuthConfig config, int i2) {
            Class<?> cls;
            Intrinsics.checkNotNullParameter(context, "applicationContext");
            Intrinsics.checkNotNullParameter(config, "config");
            SnaUtils.INSTANCE.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(config, "config");
            SnaClient snaClientCreate = null;
            try {
                try {
                    cls = Class.forName("com.withpersona.sdk2.inquiry.sna.impl.VonageSnaClientFactory");
                } catch (ClassNotFoundException unused) {
                    cls = null;
                }
                if (cls != null) {
                    Object objNewInstance = cls.newInstance();
                    Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.sna.SnaClient.Factory");
                    snaClientCreate = ((SnaClient.Factory) objNewInstance).create();
                }
            } catch (Exception unused2) {
            }
            return new SilentNetworkAuthWorker(snaClientCreate, i2);
        }

        public static /* synthetic */ SilentNetworkAuthWorker create$default(Factory factory, Context context, SilentNetworkAuthConfig silentNetworkAuthConfig, int i2, int i3, Object obj) {
            if ((i3 & 4) != 0) {
                i2 = 10;
            }
            factory.getClass();
            return create(context, silentNetworkAuthConfig, i2);
        }
    }

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.sna.SilentNetworkAuthWorker$run$1, reason: invalid class name */
    /* JADX INFO: compiled from: SilentNetworkAuthWorker.kt */
    @DebugMetadata(c = "com.withpersona.sdk2.inquiry.sna.SilentNetworkAuthWorker$run$1", f = "SilentNetworkAuthWorker.kt", i = {0, 0, 1, 1, 2, 2, 2}, l = {29, 38, 44}, m = "invokeSuspend", n = {"$this$flow", "client", "$this$flow", "client", "$this$flow", "client", "response"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<FlowCollector<? super SnaClient.Response>, Continuation<? super Unit>, Object> {
        public /* synthetic */ Object L$0;
        public Object L$1;
        public Object L$2;
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = SilentNetworkAuthWorker.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super SnaClient.Response> flowCollector, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:24:0x008f  */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0066, code lost:
        
            if (r0.emit(r12, r11) == r1) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x00be, code lost:
        
            if (r0.emit(r12, r11) == r1) goto L27;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = r11.L$0
                kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r11.label
                r3 = 3
                r4 = 2
                r5 = 1
                com.withpersona.sdk2.inquiry.sna.SilentNetworkAuthWorker r6 = com.withpersona.sdk2.inquiry.sna.SilentNetworkAuthWorker.this
                if (r2 == 0) goto L3c
                if (r2 == r5) goto L34
                if (r2 == r4) goto L2c
                if (r2 != r3) goto L24
                java.lang.Object r0 = r11.L$2
                com.withpersona.sdk2.inquiry.sna.SnaClient$Response r0 = (com.withpersona.sdk2.inquiry.sna.SnaClient.Response) r0
                java.lang.Object r11 = r11.L$1
                com.withpersona.sdk2.inquiry.sna.SnaClient r11 = (com.withpersona.sdk2.inquiry.sna.SnaClient) r11
                kotlin.ResultKt.throwOnFailure(r12)
                goto Lc1
            L24:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L2c:
                java.lang.Object r2 = r11.L$1
                com.withpersona.sdk2.inquiry.sna.SnaClient r2 = (com.withpersona.sdk2.inquiry.sna.SnaClient) r2
                kotlin.ResultKt.throwOnFailure(r12)
                goto L8b
            L34:
                java.lang.Object r11 = r11.L$1
                com.withpersona.sdk2.inquiry.sna.SnaClient r11 = (com.withpersona.sdk2.inquiry.sna.SnaClient) r11
                kotlin.ResultKt.throwOnFailure(r12)
                goto L69
            L3c:
                kotlin.ResultKt.throwOnFailure(r12)
                com.withpersona.sdk2.inquiry.sna.SnaClient r2 = com.withpersona.sdk2.inquiry.sna.SilentNetworkAuthWorker.access$getSnaClient$p(r6)
                if (r2 != 0) goto L6c
                com.withpersona.sdk2.inquiry.sna.SnaClient$Response$Error r12 = new com.withpersona.sdk2.inquiry.sna.SnaClient$Response$Error
                com.withpersona.sdk2.inquiry.sna.SnaErrorType r3 = com.withpersona.sdk2.inquiry.sna.SnaErrorType.IntegrationError
                java.lang.String r4 = r3.getKey()
                java.lang.String r3 = r3.getMessage()
                r12.<init>(r4, r3)
                java.lang.Object r3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r11.L$0 = r3
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
                r11.L$1 = r2
                r11.label = r5
                java.lang.Object r11 = r0.emit(r12, r11)
                if (r11 != r1) goto L69
                goto Lc0
            L69:
                kotlin.Unit r11 = kotlin.Unit.INSTANCE
                return r11
            L6c:
                int r12 = com.withpersona.sdk2.inquiry.sna.SilentNetworkAuthWorker.access$getTimeoutSeconds$p(r6)
                long r7 = (long) r12
                r9 = 1000(0x3e8, double:4.94E-321)
                long r7 = r7 * r9
                com.withpersona.sdk2.inquiry.sna.SilentNetworkAuthWorker$run$1$response$1 r12 = new com.withpersona.sdk2.inquiry.sna.SilentNetworkAuthWorker$run$1$response$1
                r5 = 0
                r12.<init>(r2, r5)
                r11.L$0 = r0
                java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
                r11.L$1 = r5
                r11.label = r4
                java.lang.Object r12 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(r7, r12, r11)
                if (r12 != r1) goto L8b
                goto Lc0
            L8b:
                com.withpersona.sdk2.inquiry.sna.SnaClient$Response r12 = (com.withpersona.sdk2.inquiry.sna.SnaClient.Response) r12
                if (r12 != 0) goto La6
                com.withpersona.sdk2.inquiry.sna.SnaClient$Response$Error r12 = new com.withpersona.sdk2.inquiry.sna.SnaClient$Response$Error
                com.withpersona.sdk2.inquiry.sna.SnaErrorType r4 = com.withpersona.sdk2.inquiry.sna.SnaErrorType.TimeoutError
                java.lang.String r4 = r4.getKey()
                int r5 = com.withpersona.sdk2.inquiry.sna.SilentNetworkAuthWorker.access$getTimeoutSeconds$p(r6)
                java.lang.String r6 = "SNA timed out after "
                java.lang.String r7 = "s"
                java.lang.String r5 = androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2.m(r5, r6, r7)
                r12.<init>(r4, r5)
            La6:
                java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r11.L$0 = r4
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
                r11.L$1 = r2
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r12)
                r11.L$2 = r2
                r11.label = r3
                java.lang.Object r11 = r0.emit(r12, r11)
                if (r11 != r1) goto Lc1
            Lc0:
                return r1
            Lc1:
                kotlin.Unit r11 = kotlin.Unit.INSTANCE
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.withpersona.sdk2.inquiry.sna.SilentNetworkAuthWorker.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public SilentNetworkAuthWorker(SnaClient snaClient, int i2) {
        this.snaClient = snaClient;
        this.timeoutSeconds = i2;
    }

    @Override // com.squareup.workflow1.Worker
    public final boolean doesSameWorkAs(Worker<?> otherWorker) {
        Intrinsics.checkNotNullParameter(otherWorker, "otherWorker");
        return otherWorker instanceof SilentNetworkAuthWorker;
    }

    @Override // com.withpersona.sdk2.inquiry.workflows.WorkflowWorker
    public final boolean doesSameWorkAs(WorkflowWorker<?> otherWorker) {
        Intrinsics.checkNotNullParameter(otherWorker, "otherWorker");
        return otherWorker instanceof SilentNetworkAuthWorker;
    }

    @Override // com.withpersona.sdk2.inquiry.workflows.WorkflowWorker
    public final boolean isOneShot() {
        return true;
    }

    @Override // com.withpersona.sdk2.inquiry.workflows.WorkflowWorker
    public final boolean isSameWorkerAs(WorkflowWorker<?> otherWorker) {
        Intrinsics.checkNotNullParameter(otherWorker, "otherWorker");
        return Intrinsics.areEqual(this, otherWorker);
    }

    @Override // com.squareup.workflow1.Worker
    public final Flow<SnaClient.Response> run() {
        return FlowKt.flowOn(FlowKt.flow(new AnonymousClass1(null)), Dispatchers.getDefault());
    }
}
