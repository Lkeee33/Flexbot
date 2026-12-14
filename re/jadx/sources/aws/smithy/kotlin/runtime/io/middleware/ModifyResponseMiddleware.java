package aws.smithy.kotlin.runtime.io.middleware;

import aws.smithy.kotlin.runtime.io.Handler;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;

/* JADX INFO: compiled from: ModifyResponse.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class ModifyResponseMiddleware<Request, Response> implements Middleware<Request, Response> {

    /* JADX INFO: renamed from: aws.smithy.kotlin.runtime.io.middleware.ModifyResponseMiddleware$handle$1, reason: invalid class name */
    /* JADX INFO: compiled from: ModifyResponse.kt */
    @DebugMetadata(c = "aws.smithy.kotlin.runtime.io.middleware.ModifyResponseMiddleware", f = "ModifyResponse.kt", i = {0, 0, 1, 1, 1}, l = {26, 27}, m = "handle", n = {"request", "next", "request", "next", "resp"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"})
    public final class AnonymousClass1<H extends Handler<Object, Object>> extends ContinuationImpl {
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ModifyResponseMiddleware.this.handle(null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // aws.smithy.kotlin.runtime.io.middleware.Middleware
    public final Object handle(Object obj, Handler handler, ContinuationImpl continuationImpl) {
        AnonymousClass1 anonymousClass1;
        if (continuationImpl instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuationImpl;
            int i2 = anonymousClass1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i2 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuationImpl);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuationImpl);
        }
        Object objCall = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = anonymousClass1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objCall);
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(handler);
            anonymousClass1.label = 1;
            objCall = handler.call(obj, anonymousClass1);
            if (objCall == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objCall);
                return objCall;
            }
            handler = (Handler) anonymousClass1.L$1;
            obj = anonymousClass1.L$0;
            ResultKt.throwOnFailure(objCall);
        }
        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(handler);
        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(objCall);
        anonymousClass1.label = 2;
        throw null;
    }
}
