package aws.smithy.kotlin.runtime.util;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: LazyAsyncValue.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class LazyAsyncValueImpl<T> implements LazyAsyncValue<T> {
    public Function1<? super Continuation<? super T>, ? extends Object> initializer;
    public final Mutex mu;
    public Object value;

    /* JADX INFO: renamed from: aws.smithy.kotlin.runtime.util.LazyAsyncValueImpl$get$1, reason: invalid class name */
    /* JADX INFO: compiled from: LazyAsyncValue.kt */
    @DebugMetadata(c = "aws.smithy.kotlin.runtime.util.LazyAsyncValueImpl", f = "LazyAsyncValue.kt", i = {0, 0, 1, 1, 1}, l = {61, 48}, m = "get", n = {"$this$withLock_u24default$iv", "$i$f$withLock", "$this$withLock_u24default$iv", "$i$f$withLock", "$i$a$-withLock$default-LazyAsyncValueImpl$get$2"}, s = {"L$0", "I$0", "L$0", "I$0", "I$1"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        public int I$0;
        public Mutex L$0;
        public LazyAsyncValueImpl L$1;
        public int label;
        public /* synthetic */ Object result;
        public final /* synthetic */ LazyAsyncValueImpl<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(LazyAsyncValueImpl<? extends T> lazyAsyncValueImpl, Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
            this.this$0 = lazyAsyncValueImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.get(this);
        }
    }

    public LazyAsyncValueImpl(Function1<? super Continuation<? super T>, ? extends Object> initializer) {
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        this.mu = MutexKt.Mutex$default(false, 1, null);
        this.initializer = initializer;
        this.value = UNINITIALIZED_VALUE.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // aws.smithy.kotlin.runtime.util.LazyAsyncValue
    public final Object get(Continuation<? super T> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        Mutex mutex;
        int i2;
        Mutex mutex2;
        LazyAsyncValueImpl<T> lazyAsyncValueImpl;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i3 = anonymousClass1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i3 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(this, continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(this, continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = anonymousClass1.label;
        try {
            if (i4 == 0) {
                ResultKt.throwOnFailure(obj);
                mutex = this.mu;
                anonymousClass1.L$0 = mutex;
                i2 = 0;
                anonymousClass1.I$0 = 0;
                anonymousClass1.label = 1;
                if (mutex.lock(null, anonymousClass1) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i4 != 1) {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                lazyAsyncValueImpl = anonymousClass1.L$1;
                mutex2 = anonymousClass1.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    lazyAsyncValueImpl.value = obj;
                    this.initializer = null;
                    Object obj2 = this.value;
                    mutex2.unlock(null);
                    return obj2;
                } catch (Throwable th) {
                    th = th;
                    mutex2.unlock(null);
                    throw th;
                }
            }
            i2 = anonymousClass1.I$0;
            Mutex mutex3 = anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            mutex = mutex3;
            if (this.value == UNINITIALIZED_VALUE.INSTANCE) {
                Function1<? super Continuation<? super T>, ? extends Object> function1 = this.initializer;
                Intrinsics.checkNotNull(function1);
                anonymousClass1.L$0 = mutex;
                anonymousClass1.L$1 = this;
                anonymousClass1.I$0 = i2;
                anonymousClass1.label = 2;
                Object objInvoke = function1.invoke(anonymousClass1);
                if (objInvoke != coroutine_suspended) {
                    mutex2 = mutex;
                    obj = objInvoke;
                    lazyAsyncValueImpl = this;
                    lazyAsyncValueImpl.value = obj;
                    this.initializer = null;
                }
                return coroutine_suspended;
            }
            mutex2 = mutex;
            Object obj3 = this.value;
            mutex2.unlock(null);
            return obj3;
        } catch (Throwable th2) {
            th = th2;
            mutex2 = mutex;
            mutex2.unlock(null);
            throw th;
        }
    }
}
