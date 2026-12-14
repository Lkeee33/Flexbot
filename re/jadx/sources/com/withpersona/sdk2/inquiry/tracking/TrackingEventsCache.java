package com.withpersona.sdk2.inquiry.tracking;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.geo.offline.ui.OfflineRegionFragment$$ExternalSyntheticLambda9;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.withpersona.sdk2.inquiry.tracking.model.TrackingEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: r8-map-id-f1f3cb9fd0b6ebe31cc80c1915ead8e2b4ae35a9d093a3007c151f066f974b29 */
/* JADX INFO: loaded from: classes19.dex */
@Singleton
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0001\u0018\u0000 \u00042\u00020\u0001:\u0002\u0005\u0004B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsCache;", "", "<init>", "()V", "Companion", "TrackingEventData", "tracking-events_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TrackingEventsCache {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private static volatile TrackingEventsCache INSTANCE;
    public static final int NO_FLUSH_TOKEN = 0;
    public final Mutex mutex = MutexKt.Mutex$default(false, 1, null);
    public final ArrayList events = new ArrayList();

    /* JADX INFO: compiled from: r8-map-id-f1f3cb9fd0b6ebe31cc80c1915ead8e2b4ae35a9d093a3007c151f066f974b29 */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsCache$Companion;", "", "<init>", "()V", "", "NO_FLUSH_TOKEN", "I", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsCache;", "INSTANCE", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsCache;", "tracking-events_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-f1f3cb9fd0b6ebe31cc80c1915ead8e2b4ae35a9d093a3007c151f066f974b29 */
    public static final class TrackingEventData {
        public final TrackingEvent event;
        public String flushToken;
        public final String loggerId;

        public TrackingEventData(String str, TrackingEvent trackingEvent, String str2) {
            str.getClass();
            trackingEvent.getClass();
            this.loggerId = str;
            this.event = trackingEvent;
            this.flushToken = str2;
        }

        public static TrackingEventData copy$default(TrackingEventData trackingEventData, String str, TrackingEvent trackingEvent, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = trackingEventData.loggerId;
            }
            if ((i2 & 2) != 0) {
                trackingEvent = trackingEventData.event;
            }
            if ((i2 & 4) != 0) {
                str2 = trackingEventData.flushToken;
            }
            trackingEventData.getClass();
            str.getClass();
            trackingEvent.getClass();
            return new TrackingEventData(str, trackingEvent, str2);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TrackingEventData)) {
                return false;
            }
            TrackingEventData trackingEventData = (TrackingEventData) obj;
            return Intrinsics.areEqual(this.loggerId, trackingEventData.loggerId) && Intrinsics.areEqual(this.event, trackingEventData.event) && Intrinsics.areEqual(this.flushToken, trackingEventData.flushToken);
        }

        public final int hashCode() {
            int iHashCode = (this.event.hashCode() + (this.loggerId.hashCode() * 31)) * 31;
            String str = this.flushToken;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public final String toString() {
            String str = this.flushToken;
            StringBuilder sb = new StringBuilder("TrackingEventData(loggerId=");
            sb.append(this.loggerId);
            sb.append(", event=");
            sb.append(this.event);
            sb.append(", flushToken=");
            return G$$ExternalSyntheticOutline0.m(sb, str, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.tracking.TrackingEventsCache$add$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-f1f3cb9fd0b6ebe31cc80c1915ead8e2b4ae35a9d093a3007c151f066f974b29 */
    @DebugMetadata(c = "com.withpersona.sdk2.inquiry.tracking.TrackingEventsCache", f = "TrackingEventsCache.kt", i = {0, 0, 0, 0}, l = {94}, m = "add", n = {"loggerId", "event", "$this$withLock_u24default$iv", "$i$f$withLock"}, s = {"L$0", "L$1", "L$2", "I$0"})
    public final class AnonymousClass1 extends ContinuationImpl {
        public String L$0;
        public TrackingEvent L$1;
        public Mutex L$2;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TrackingEventsCache.this.add(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.tracking.TrackingEventsCache$beginFlush$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-f1f3cb9fd0b6ebe31cc80c1915ead8e2b4ae35a9d093a3007c151f066f974b29 */
    @DebugMetadata(c = "com.withpersona.sdk2.inquiry.tracking.TrackingEventsCache", f = "TrackingEventsCache.kt", i = {0, 0, 0}, l = {94}, m = "beginFlush", n = {"loggerId", "$this$withLock_u24default$iv", "$i$f$withLock"}, s = {"L$0", "L$1", "I$0"})
    public final class C32681 extends ContinuationImpl {
        public String L$0;
        public Mutex L$1;
        public int label;
        public /* synthetic */ Object result;

        public C32681(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TrackingEventsCache.this.beginFlush(null, this);
        }
    }

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.tracking.TrackingEventsCache$currentCount$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-f1f3cb9fd0b6ebe31cc80c1915ead8e2b4ae35a9d093a3007c151f066f974b29 */
    @DebugMetadata(c = "com.withpersona.sdk2.inquiry.tracking.TrackingEventsCache", f = "TrackingEventsCache.kt", i = {0, 0}, l = {94}, m = "currentCount", n = {"$this$withLock_u24default$iv", "$i$f$withLock"}, s = {"L$0", "I$0"})
    public final class C32691 extends ContinuationImpl {
        public Mutex L$0;
        public int label;
        public /* synthetic */ Object result;

        public C32691(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TrackingEventsCache.this.currentCount(this);
        }
    }

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.tracking.TrackingEventsCache$onFlushFinished$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-f1f3cb9fd0b6ebe31cc80c1915ead8e2b4ae35a9d093a3007c151f066f974b29 */
    @DebugMetadata(c = "com.withpersona.sdk2.inquiry.tracking.TrackingEventsCache", f = "TrackingEventsCache.kt", i = {0, 0, 0, 0}, l = {94}, m = "onFlushFinished", n = {"flushToken", "$this$withLock_u24default$iv", "isSuccess", "$i$f$withLock"}, s = {"L$0", "L$1", "Z$0", "I$0"})
    public final class C32701 extends ContinuationImpl {
        public String L$0;
        public Mutex L$1;
        public boolean Z$0;
        public int label;
        public /* synthetic */ Object result;

        public C32701(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TrackingEventsCache.this.onFlushFinished(null, false, this);
        }
    }

    @Inject
    public TrackingEventsCache() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onFlushFinished$lambda$7$lambda$5(String str, TrackingEventData trackingEventData) {
        trackingEventData.getClass();
        return Intrinsics.areEqual(trackingEventData.flushToken, str);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object add(String str, TrackingEvent trackingEvent, ContinuationImpl continuationImpl) {
        AnonymousClass1 anonymousClass1;
        String str2;
        Mutex mutex;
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = anonymousClass1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            anonymousClass1.L$0 = str;
            anonymousClass1.L$1 = trackingEvent;
            Mutex mutex2 = this.mutex;
            anonymousClass1.L$2 = mutex2;
            anonymousClass1.label = 1;
            if (mutex2.lock(null, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            str2 = str;
            mutex = mutex2;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutex = anonymousClass1.L$2;
            trackingEvent = anonymousClass1.L$1;
            str2 = anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        try {
            this.events.add(new TrackingEventData(str2, trackingEvent, null));
            return Unit.INSTANCE;
        } finally {
            mutex.unlock(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object beginFlush(String str, ContinuationImpl continuationImpl) {
        C32681 c32681;
        String str2;
        Mutex mutex;
        if (continuationImpl instanceof C32681) {
            c32681 = (C32681) continuationImpl;
            int i2 = c32681.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c32681.label = i2 - Integer.MIN_VALUE;
            } else {
                c32681 = new C32681(continuationImpl);
            }
        } else {
            c32681 = new C32681(continuationImpl);
        }
        Object obj = c32681.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c32681.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            c32681.L$0 = str;
            Mutex mutex2 = this.mutex;
            c32681.L$1 = mutex2;
            c32681.label = 1;
            if (mutex2.lock(null, c32681) == coroutine_suspended) {
                return coroutine_suspended;
            }
            str2 = str;
            mutex = mutex2;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutex = c32681.L$1;
            str2 = c32681.L$0;
            ResultKt.throwOnFailure(obj);
        }
        try {
            String string = UUID.randomUUID().toString();
            string.getClass();
            List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
            for (TrackingEventData trackingEventData : this.events) {
                if (Intrinsics.areEqual(trackingEventData.loggerId, str2)) {
                    if (!(trackingEventData.flushToken != null)) {
                        trackingEventData.flushToken = string;
                        listCreateListBuilder.add(trackingEventData.event);
                    }
                }
            }
            return new TrackingEventFlushSession(CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder), string);
        } finally {
            mutex.unlock(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object currentCount(ContinuationImpl continuationImpl) {
        C32691 c32691;
        Mutex mutex;
        if (continuationImpl instanceof C32691) {
            c32691 = (C32691) continuationImpl;
            int i2 = c32691.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c32691.label = i2 - Integer.MIN_VALUE;
            } else {
                c32691 = new C32691(continuationImpl);
            }
        } else {
            c32691 = new C32691(continuationImpl);
        }
        Object obj = c32691.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c32691.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            Mutex mutex2 = this.mutex;
            c32691.L$0 = mutex2;
            c32691.label = 1;
            if (mutex2.lock(null, c32691) == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutex = mutex2;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutex = c32691.L$0;
            ResultKt.throwOnFailure(obj);
        }
        try {
            ArrayList arrayList = this.events;
            int i4 = 0;
            if (arrayList == null || !arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                int i5 = 0;
                while (it.hasNext()) {
                    if (!(((TrackingEventData) it.next()).flushToken != null) && (i5 = i5 + 1) < 0) {
                        CollectionsKt__CollectionsKt.throwCountOverflow();
                    }
                }
                i4 = i5;
            }
            return Boxing.boxInt(i4);
        } finally {
            mutex.unlock(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object onFlushFinished(String str, boolean z2, ContinuationImpl continuationImpl) {
        C32701 c32701;
        Mutex mutex;
        if (continuationImpl instanceof C32701) {
            c32701 = (C32701) continuationImpl;
            int i2 = c32701.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c32701.label = i2 - Integer.MIN_VALUE;
            } else {
                c32701 = new C32701(continuationImpl);
            }
        } else {
            c32701 = new C32701(continuationImpl);
        }
        Object obj = c32701.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c32701.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            c32701.L$0 = str;
            mutex = this.mutex;
            c32701.L$1 = mutex;
            c32701.Z$0 = z2;
            c32701.label = 1;
            if (mutex.lock(null, c32701) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z2 = c32701.Z$0;
            Mutex mutex2 = c32701.L$1;
            String str2 = c32701.L$0;
            ResultKt.throwOnFailure(obj);
            mutex = mutex2;
            str = str2;
        }
        ArrayList<TrackingEventData> arrayList = this.events;
        try {
            if (z2) {
                Boxing.boxBoolean(CollectionsKt__MutableCollectionsKt.removeAll((List) arrayList, (Function1) new OfflineRegionFragment$$ExternalSyntheticLambda9(str, 7)));
            } else {
                for (TrackingEventData trackingEventData : arrayList) {
                    if (Intrinsics.areEqual(trackingEventData.flushToken, str)) {
                        trackingEventData.flushToken = null;
                    }
                }
                Unit unit = Unit.INSTANCE;
            }
            mutex.unlock(null);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            mutex.unlock(null);
            throw th;
        }
    }
}
