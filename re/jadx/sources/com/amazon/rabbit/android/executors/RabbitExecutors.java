package com.amazon.rabbit.android.executors;

import android.os.Looper;
import androidx.camera.camera2.internal.Camera2CapturePipeline$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.meridian.compose.button.PreviewsKt$$ExternalSyntheticLambda10;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.util.Arrays;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import org.webrtc.SurfaceTextureHelper$$ExternalSyntheticLambda2;

/* JADX INFO: compiled from: RabbitExecutors.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0007J\b\u0010\u001c\u001a\u00020\u0016H\u0007J\b\u0010\u001d\u001a\u00020\u000eH\u0007J\u0010\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020 H\u0007J\u0014\u0010\u001e\u001a\u00020\u00192\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00190!J\u0016\u0010\"\u001a\u00020\u00192\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00190!H\u0007J\b\u0010#\u001a\u00020\u0016H\u0007J\b\u0010$\u001a\u00020\u0016H\u0002J\b\u0010%\u001a\u00020\u0016H\u0002J\u001a\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u00052\b\b\u0002\u0010)\u001a\u00020\u001bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/amazon/rabbit/android/executors/RabbitExecutors;", "", "<init>", "()V", "TAG", "", "THREAD_POOL_SIZE", "", "MAX_THREAD_POOL_SIZE", "OPTIMIZED_CORE_POOL_SIZE", "KEEP_ALIVE_SECONDS", "", "threadPoolTemplateName", "overflowExecutor", "Ljava/util/concurrent/Executor;", "getOverflowExecutor", "()Ljava/util/concurrent/Executor;", "overflowExecutor$delegate", "Lkotlin/Lazy;", "overflowRejectionHandler", "Ljava/util/concurrent/RejectedExecutionHandler;", "cachedThreadPool", "Ljava/util/concurrent/ThreadPoolExecutor;", "mainThreadExecutor", "initOptimizedPool", "", "useOptimizedPool", "", "getCachedThreadPool", "getMainThreadExecutor", "execute", "task", "Ljava/lang/Runnable;", "Lkotlin/Function0;", "runOnMainThread", "getNewFixedThreadPool", "createLegacyPool", "createOptimizedPool", "getThreadFactory", "Ljava/util/concurrent/ThreadFactory;", "name", "isDaemonThread", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RabbitExecutors {
    public static final int $stable;
    public static final RabbitExecutors INSTANCE;
    private static final long KEEP_ALIVE_SECONDS;
    private static final int MAX_THREAD_POOL_SIZE;
    private static final int OPTIMIZED_CORE_POOL_SIZE = 5;
    private static final String TAG = "RabbitExecutors";
    private static final int THREAD_POOL_SIZE;
    private static volatile ThreadPoolExecutor cachedThreadPool;
    private static final Executor mainThreadExecutor;

    /* JADX INFO: renamed from: overflowExecutor$delegate, reason: from kotlin metadata */
    private static final Lazy overflowExecutor;
    private static final RejectedExecutionHandler overflowRejectionHandler;
    private static final String threadPoolTemplateName;

    /* JADX INFO: renamed from: com.amazon.rabbit.android.executors.RabbitExecutors$runOnMainThread$1, reason: invalid class name */
    /* JADX INFO: compiled from: RabbitExecutors.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.amazon.rabbit.android.executors.RabbitExecutors$runOnMainThread$1", f = "RabbitExecutors.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $task;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Function0<Unit> function0, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$task = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$task, continuation);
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
            this.$task.invoke();
            return Unit.INSTANCE;
        }
    }

    static {
        RabbitExecutors rabbitExecutors = new RabbitExecutors();
        INSTANCE = rabbitExecutors;
        THREAD_POOL_SIZE = 5;
        MAX_THREAD_POOL_SIZE = 64;
        KEEP_ALIVE_SECONDS = 30L;
        threadPoolTemplateName = "Rabbit%sThreadPool";
        overflowExecutor = LazyKt.lazy(new PreviewsKt$$ExternalSyntheticLambda10(5));
        overflowRejectionHandler = new RabbitExecutors$$ExternalSyntheticLambda2();
        cachedThreadPool = rabbitExecutors.createLegacyPool();
        mainThreadExecutor = new MainThreadExecutor();
        $stable = 8;
    }

    private RabbitExecutors() {
    }

    private final ThreadPoolExecutor createLegacyPool() {
        int i2 = MAX_THREAD_POOL_SIZE;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(i2, i2, KEEP_ALIVE_SECONDS, TimeUnit.SECONDS, new LinkedBlockingQueue(), getThreadFactory("Cached", true));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    private final ThreadPoolExecutor createOptimizedPool() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(5, MAX_THREAD_POOL_SIZE, KEEP_ALIVE_SECONDS, TimeUnit.SECONDS, new SynchronousQueue(), getThreadFactory("Cached", true), overflowRejectionHandler);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    @JvmStatic
    public static final void execute(Runnable task) {
        Intrinsics.checkNotNullParameter(task, "task");
        cachedThreadPool.execute(task);
    }

    @JvmStatic
    public static final ThreadPoolExecutor getCachedThreadPool() {
        return cachedThreadPool;
    }

    @JvmStatic
    public static final Executor getMainThreadExecutor() {
        return mainThreadExecutor;
    }

    @JvmStatic
    public static final ThreadPoolExecutor getNewFixedThreadPool() {
        int i2 = THREAD_POOL_SIZE;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(i2, i2, KEEP_ALIVE_SECONDS, TimeUnit.SECONDS, new LinkedBlockingQueue(), getThreadFactory$default(INSTANCE, "Fixed", false, 2, null));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    private final Executor getOverflowExecutor() {
        Object value = overflowExecutor.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Executor) value;
    }

    private final ThreadFactory getThreadFactory(String name, boolean isDaemonThread) {
        ThreadFactoryBuilder threadFactoryBuilder = new ThreadFactoryBuilder();
        String str = String.format(threadPoolTemplateName, Arrays.copyOf(new Object[]{name}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        threadFactoryBuilder.setNameFormat(str.concat("-%d"));
        threadFactoryBuilder.daemon = Boolean.valueOf(isDaemonThread);
        ThreadFactory threadFactoryBuild = threadFactoryBuilder.build();
        Intrinsics.checkNotNullExpressionValue(threadFactoryBuild, "build(...)");
        return threadFactoryBuild;
    }

    public static /* synthetic */ ThreadFactory getThreadFactory$default(RabbitExecutors rabbitExecutors, String str, boolean z2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        return rabbitExecutors.getThreadFactory(str, z2);
    }

    @JvmStatic
    public static final void initOptimizedPool(boolean useOptimizedPool) {
        if (!useOptimizedPool) {
            RLog.i(TAG, "Thread pool optimization: CONTROL — keeping legacy pool (core=" + MAX_THREAD_POOL_SIZE + CrashDetailKeys.CLOSED_PARENTHESIS);
            return;
        }
        cachedThreadPool = INSTANCE.createOptimizedPool();
        RLog.i(TAG, "Thread pool optimization: TREATMENT — using optimized pool (core=5, max=" + MAX_THREAD_POOL_SIZE + ", SynchronousQueue)");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExecutorService overflowExecutor_delegate$lambda$0() {
        return Executors.newSingleThreadExecutor(INSTANCE.getThreadFactory("CachedOverflow", true));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void overflowRejectionHandler$lambda$0(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
        int activeCount = threadPoolExecutor.getActiveCount();
        int poolSize = threadPoolExecutor.getPoolSize();
        int size = threadPoolExecutor.getQueue().size();
        StringBuilder sbM = Camera2CapturePipeline$$ExternalSyntheticOutline0.m("Task rejected from optimized pool (active=", activeCount, ", poolSize=", poolSize, ", queue=");
        sbM.append(size);
        sbM.append("). Routing to overflow executor.");
        RLog.w(TAG, sbM.toString());
        INSTANCE.getOverflowExecutor().execute(runnable);
    }

    @JvmStatic
    public static final void runOnMainThread(Function0<Unit> task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (Intrinsics.areEqual(Looper.getMainLooper(), Looper.myLooper())) {
            task.invoke();
        } else {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, RabbitDispatchers.getMain(), null, new AnonymousClass1(task, null), 2, null);
        }
    }

    public final void execute(Function0<Unit> task) {
        Intrinsics.checkNotNullParameter(task, "task");
        cachedThreadPool.execute(new SurfaceTextureHelper$$ExternalSyntheticLambda2(task, 2));
    }
}
