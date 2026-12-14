package com.amazon.flex.scheduling.offers.offerdetails.data.datasource;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.map.models.SchedulingMapCoverage;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: DeliveryAreaMapLocalDataSource.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\n\b\u0001\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\r\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010\u000fJ\u001e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010\u0013J\u0016\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010\u000fJ\u000e\u0010\u0015\u001a\u00020\u0011H\u0096@¢\u0006\u0002\u0010\u0016J\b\u0010\u0017\u001a\u00020\u0011H\u0002J\u0010\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u000bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\b\u001a\u001e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tj\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b`\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/amazon/flex/scheduling/offers/offerdetails/data/datasource/DeliveryAreaMapLocalDataSourceImpl;", "Lcom/amazon/flex/scheduling/offers/offerdetails/data/datasource/DeliveryAreaMapLocalDataSource;", "<init>", "()V", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "currentSizeBytes", "", "cache", "Ljava/util/LinkedHashMap;", "", "Lcom/amazon/flex/scheduling/map/models/SchedulingMapCoverage;", "Lkotlin/collections/LinkedHashMap;", "get", "key", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "set", "", "value", "(Ljava/lang/String;Lcom/amazon/flex/scheduling/map/models/SchedulingMapCoverage;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "remove", "clear", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "trimToSize", "estimateSize", "coverage", "Companion", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Singleton
public final class DeliveryAreaMapLocalDataSourceImpl implements DeliveryAreaMapLocalDataSource {
    private static final long BYTES_PER_POINT = 48;
    private static final long ENTRY_OVERHEAD_BYTES = 256;
    public static final long MAX_CACHE_SIZE_BYTES = 1048576;
    private long currentSizeBytes;
    public static final int $stable = 8;
    private final Mutex mutex = MutexKt.Mutex$default(false, 1, null);
    private final LinkedHashMap<String, SchedulingMapCoverage> cache = new LinkedHashMap<>(16, 0.75f, false);

    /* JADX INFO: renamed from: com.amazon.flex.scheduling.offers.offerdetails.data.datasource.DeliveryAreaMapLocalDataSourceImpl$clear$1, reason: invalid class name */
    /* JADX INFO: compiled from: DeliveryAreaMapLocalDataSource.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.amazon.flex.scheduling.offers.offerdetails.data.datasource.DeliveryAreaMapLocalDataSourceImpl", f = "DeliveryAreaMapLocalDataSource.kt", i = {0, 0}, l = {92}, m = "clear", n = {"$this$withLock_u24default$iv", "$i$f$withLock"}, nl = {93}, s = {"L$0", "I$0"}, v = 2)
    public static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DeliveryAreaMapLocalDataSourceImpl.this.clear(this);
        }
    }

    /* JADX INFO: renamed from: com.amazon.flex.scheduling.offers.offerdetails.data.datasource.DeliveryAreaMapLocalDataSourceImpl$get$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DeliveryAreaMapLocalDataSource.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.amazon.flex.scheduling.offers.offerdetails.data.datasource.DeliveryAreaMapLocalDataSourceImpl", f = "DeliveryAreaMapLocalDataSource.kt", i = {0, 0, 0}, l = {92}, m = "get", n = {"key", "$this$withLock_u24default$iv", "$i$f$withLock"}, nl = {93}, s = {"L$0", "L$1", "I$0"}, v = 2)
    public static final class C13411 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C13411(Continuation<? super C13411> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DeliveryAreaMapLocalDataSourceImpl.this.get((String) null, (Continuation<? super SchedulingMapCoverage>) this);
        }
    }

    /* JADX INFO: renamed from: com.amazon.flex.scheduling.offers.offerdetails.data.datasource.DeliveryAreaMapLocalDataSourceImpl$remove$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DeliveryAreaMapLocalDataSource.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.amazon.flex.scheduling.offers.offerdetails.data.datasource.DeliveryAreaMapLocalDataSourceImpl", f = "DeliveryAreaMapLocalDataSource.kt", i = {0, 0, 0}, l = {92}, m = "remove", n = {"key", "$this$withLock_u24default$iv", "$i$f$withLock"}, nl = {93}, s = {"L$0", "L$1", "I$0"}, v = 2)
    public static final class C13421 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C13421(Continuation<? super C13421> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DeliveryAreaMapLocalDataSourceImpl.this.remove2((String) null, (Continuation<? super Unit>) this);
        }
    }

    /* JADX INFO: renamed from: com.amazon.flex.scheduling.offers.offerdetails.data.datasource.DeliveryAreaMapLocalDataSourceImpl$set$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DeliveryAreaMapLocalDataSource.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.amazon.flex.scheduling.offers.offerdetails.data.datasource.DeliveryAreaMapLocalDataSourceImpl", f = "DeliveryAreaMapLocalDataSource.kt", i = {0, 0, 0, 0}, l = {92}, m = "set", n = {"key", "value", "$this$withLock_u24default$iv", "$i$f$withLock"}, nl = {93}, s = {"L$0", "L$1", "L$2", "I$0"}, v = 2)
    public static final class C13431 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C13431(Continuation<? super C13431> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DeliveryAreaMapLocalDataSourceImpl.this.set2((String) null, (SchedulingMapCoverage) null, (Continuation<? super Unit>) this);
        }
    }

    @Inject
    public DeliveryAreaMapLocalDataSourceImpl() {
    }

    private final long estimateSize(SchedulingMapCoverage coverage) {
        return (((long) coverage.getPoints().size()) * BYTES_PER_POINT) + 256;
    }

    private final void trimToSize() {
        Iterator<Map.Entry<String, SchedulingMapCoverage>> it = this.cache.entrySet().iterator();
        while (this.currentSizeBytes > 1048576 && it.hasNext()) {
            Map.Entry<String, SchedulingMapCoverage> next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            long j2 = this.currentSizeBytes;
            SchedulingMapCoverage value = next.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
            this.currentSizeBytes = j2 - estimateSize(value);
            it.remove();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.amazon.flex.scheduling.data.repository.LocalDataSource
    public Object clear(Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        Mutex mutex;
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = anonymousClass1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            Mutex mutex2 = this.mutex;
            anonymousClass1.L$0 = mutex2;
            anonymousClass1.I$0 = 0;
            anonymousClass1.label = 1;
            if (mutex2.lock(null, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutex = mutex2;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutex = (Mutex) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        try {
            this.cache.clear();
            this.currentSizeBytes = 0L;
            Unit unit = Unit.INSTANCE;
            return Unit.INSTANCE;
        } finally {
            mutex.unlock(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.amazon.flex.scheduling.data.repository.LocalDataSource
    public Object get(String str, Continuation<? super SchedulingMapCoverage> continuation) {
        C13411 c13411;
        Mutex mutex;
        if (continuation instanceof C13411) {
            c13411 = (C13411) continuation;
            int i2 = c13411.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c13411.label = i2 - Integer.MIN_VALUE;
            } else {
                c13411 = new C13411(continuation);
            }
        } else {
            c13411 = new C13411(continuation);
        }
        Object obj = c13411.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c13411.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            mutex = this.mutex;
            c13411.L$0 = str;
            c13411.L$1 = mutex;
            c13411.I$0 = 0;
            c13411.label = 1;
            if (mutex.lock(null, c13411) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Mutex mutex2 = (Mutex) c13411.L$1;
            String str2 = (String) c13411.L$0;
            ResultKt.throwOnFailure(obj);
            mutex = mutex2;
            str = str2;
        }
        try {
            return this.cache.get(str);
        } finally {
            mutex.unlock(null);
        }
    }

    @Override // com.amazon.flex.scheduling.data.repository.LocalDataSource
    public /* bridge */ /* synthetic */ Object remove(String str, Continuation continuation) {
        return remove2(str, (Continuation<? super Unit>) continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: remove, reason: avoid collision after fix types in other method */
    public Object remove2(String str, Continuation<? super Unit> continuation) {
        C13421 c13421;
        Mutex mutex;
        if (continuation instanceof C13421) {
            c13421 = (C13421) continuation;
            int i2 = c13421.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c13421.label = i2 - Integer.MIN_VALUE;
            } else {
                c13421 = new C13421(continuation);
            }
        } else {
            c13421 = new C13421(continuation);
        }
        Object obj = c13421.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c13421.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            mutex = this.mutex;
            c13421.L$0 = str;
            c13421.L$1 = mutex;
            c13421.I$0 = 0;
            c13421.label = 1;
            if (mutex.lock(null, c13421) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Mutex mutex2 = (Mutex) c13421.L$1;
            String str2 = (String) c13421.L$0;
            ResultKt.throwOnFailure(obj);
            mutex = mutex2;
            str = str2;
        }
        try {
            SchedulingMapCoverage schedulingMapCoverage = this.cache.get(str);
            if (schedulingMapCoverage != null) {
                this.currentSizeBytes -= estimateSize(schedulingMapCoverage);
                this.cache.remove(str);
            }
            return Unit.INSTANCE;
        } finally {
            mutex.unlock(null);
        }
    }

    @Override // com.amazon.flex.scheduling.data.repository.LocalDataSource
    public /* bridge */ /* synthetic */ Object set(String str, SchedulingMapCoverage schedulingMapCoverage, Continuation continuation) {
        return set2(str, schedulingMapCoverage, (Continuation<? super Unit>) continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: set, reason: avoid collision after fix types in other method */
    public Object set2(String str, SchedulingMapCoverage schedulingMapCoverage, Continuation<? super Unit> continuation) {
        C13431 c13431;
        Mutex mutex;
        if (continuation instanceof C13431) {
            c13431 = (C13431) continuation;
            int i2 = c13431.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c13431.label = i2 - Integer.MIN_VALUE;
            } else {
                c13431 = new C13431(continuation);
            }
        } else {
            c13431 = new C13431(continuation);
        }
        Object obj = c13431.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c13431.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            mutex = this.mutex;
            c13431.L$0 = str;
            c13431.L$1 = schedulingMapCoverage;
            c13431.L$2 = mutex;
            c13431.I$0 = 0;
            c13431.label = 1;
            if (mutex.lock(null, c13431) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Mutex mutex2 = (Mutex) c13431.L$2;
            schedulingMapCoverage = (SchedulingMapCoverage) c13431.L$1;
            String str2 = (String) c13431.L$0;
            ResultKt.throwOnFailure(obj);
            mutex = mutex2;
            str = str2;
        }
        try {
            SchedulingMapCoverage schedulingMapCoverage2 = this.cache.get(str);
            if (schedulingMapCoverage2 != null) {
                this.currentSizeBytes -= estimateSize(schedulingMapCoverage2);
            }
            this.cache.put(str, schedulingMapCoverage);
            this.currentSizeBytes += estimateSize(schedulingMapCoverage);
            trimToSize();
            RLog.i("DeliveryAreaMapLocalDataSourceImpl", "DeliveryAreaMapLocalDataSource: cached region " + str + " (size: " + this.currentSizeBytes + " bytes, entries: " + this.cache.size() + CrashDetailKeys.CLOSED_PARENTHESIS, (Throwable) null);
            Unit unit = Unit.INSTANCE;
            return Unit.INSTANCE;
        } finally {
            mutex.unlock(null);
        }
    }
}
