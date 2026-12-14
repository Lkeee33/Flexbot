package com.amazon.rabbit.platform.messagequeue;

import com.amazon.lastmile.logger.LogExtensionsKt;
import com.amazon.lastmile.logger.LogLevel;
import com.amazon.lastmile.logger.Logger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: Semaphore.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0012\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0000\u001a\u0006\u0010\u0004\u001a\u00020\u0001\u001a\n\u0010\u0005\u001a\u00020\u0001*\u00020\u0003¨\u0006\u0006"}, d2 = {"semaphore", "Lcom/amazon/rabbit/platform/messagequeue/Semaphore;", "lock", "Lkotlinx/coroutines/sync/Mutex;", "Semaphore", "condition", "MessageQueue-Android_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class SemaphoreKt {

    /* JADX INFO: renamed from: com.amazon.rabbit.platform.messagequeue.SemaphoreKt$semaphore$1, reason: invalid class name */
    /* JADX INFO: compiled from: Semaphore.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000e\u0010\f\u001a\u00020\u0005H\u0096@¢\u0006\u0002\u0010\rJ\b\u0010\u000e\u001a\u00020\u0005H\u0016RJ\u0010\u0002\u001a>\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0005 \u0006*\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00040\u0004 \u0006*\u001e\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0005 \u0006*\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00040\u0004\u0018\u00010\u00070\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u000f"}, d2 = {"com/amazon/rabbit/platform/messagequeue/SemaphoreKt$semaphore$1", "Lcom/amazon/rabbit/platform/messagequeue/Semaphore;", "continuations", "", "Lkotlin/coroutines/Continuation;", "", "kotlin.jvm.PlatformType", "", "count", "", "getCount", "()I", "await", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signalAll", "MessageQueue-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class AnonymousClass1 implements Semaphore {
        final /* synthetic */ Mutex $lock;
        private final List<Continuation<Unit>> continuations = Collections.synchronizedList(new ArrayList());

        public AnonymousClass1(Mutex mutex) {
            this.$lock = mutex;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x0075, code lost:
        
            if (kotlinx.coroutines.sync.Mutex.DefaultImpls.lock$default(r7, null, r0, 1, null) == r1) goto L28;
         */
        @Override // com.amazon.rabbit.platform.messagequeue.Semaphore
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object await(kotlin.coroutines.Continuation<? super kotlin.Unit> r8) throws java.lang.Throwable {
            /*
                r7 = this;
                boolean r0 = r8 instanceof com.amazon.rabbit.platform.messagequeue.SemaphoreKt$semaphore$1$await$1
                if (r0 == 0) goto L13
                r0 = r8
                com.amazon.rabbit.platform.messagequeue.SemaphoreKt$semaphore$1$await$1 r0 = (com.amazon.rabbit.platform.messagequeue.SemaphoreKt$semaphore$1$await$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.amazon.rabbit.platform.messagequeue.SemaphoreKt$semaphore$1$await$1 r0 = new com.amazon.rabbit.platform.messagequeue.SemaphoreKt$semaphore$1$await$1
                r0.<init>(r7, r8)
            L18:
                java.lang.Object r8 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 2
                r4 = 1
                r5 = 0
                if (r2 == 0) goto L3d
                if (r2 == r4) goto L35
                if (r2 != r3) goto L2d
                kotlin.ResultKt.throwOnFailure(r8)
                goto L78
            L2d:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L35:
                java.lang.Object r2 = r0.L$0
                kotlinx.coroutines.sync.Mutex r2 = (kotlinx.coroutines.sync.Mutex) r2
                kotlin.ResultKt.throwOnFailure(r8)
                goto L69
            L3d:
                kotlin.ResultKt.throwOnFailure(r8)
                kotlinx.coroutines.sync.Mutex r8 = r7.$lock
                r0.L$0 = r8
                r0.label = r4
                kotlin.coroutines.SafeContinuation r2 = new kotlin.coroutines.SafeContinuation
                kotlin.coroutines.Continuation r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r0)
                r2.<init>(r6)
                java.util.List<kotlin.coroutines.Continuation<kotlin.Unit>> r6 = r7.continuations
                r6.add(r2)
                if (r8 == 0) goto L59
                kotlinx.coroutines.sync.Mutex.DefaultImpls.unlock$default(r8, r5, r4, r5)
            L59:
                java.lang.Object r8 = r2.getOrThrow()
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                if (r8 != r2) goto L66
                kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r0)
            L66:
                if (r8 != r1) goto L69
                goto L77
            L69:
                kotlinx.coroutines.sync.Mutex r7 = r7.$lock
                if (r7 == 0) goto L7b
                r0.L$0 = r5
                r0.label = r3
                java.lang.Object r7 = kotlinx.coroutines.sync.Mutex.DefaultImpls.lock$default(r7, r5, r0, r4, r5)
                if (r7 != r1) goto L78
            L77:
                return r1
            L78:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            L7b:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.amazon.rabbit.platform.messagequeue.SemaphoreKt.AnonymousClass1.await(kotlin.coroutines.Continuation):java.lang.Object");
        }

        @Override // com.amazon.rabbit.platform.messagequeue.Semaphore
        public int getCount() {
            return this.continuations.size();
        }

        @Override // com.amazon.rabbit.platform.messagequeue.Semaphore
        public void signalAll() {
            List<Continuation<Unit>> continuations = this.continuations;
            Intrinsics.checkNotNullExpressionValue(continuations, "continuations");
            synchronized (continuations) {
                for (Continuation<Unit> continuation : this.continuations) {
                    try {
                        Intrinsics.checkNotNullExpressionValue(continuation, "next(...)");
                        continuation.resumeWith(Result.m21538constructorimpl(Unit.INSTANCE));
                    } catch (Exception e2) {
                        String logger = LogExtensionsKt.getLogger(this);
                        LogLevel logLevel = LogLevel.WARN;
                        int level = logLevel.getLevel();
                        Logger.Companion companion = Logger.INSTANCE;
                        if (level >= companion.getMinLevel().getLevel()) {
                            companion.getLoggingStrategy().logMessage(logLevel, logger, "Exception while resuming continuation", e2);
                        }
                    }
                }
                this.continuations.clear();
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public static final Semaphore Semaphore() {
        return semaphore(null);
    }

    public static final Semaphore condition(Mutex mutex) {
        Intrinsics.checkNotNullParameter(mutex, "<this>");
        return semaphore(mutex);
    }

    public static final Semaphore semaphore(Mutex mutex) {
        return new AnonymousClass1(mutex);
    }
}
