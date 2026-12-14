package com.amazon.rabbit.returns.business.revy.adolselection.refresh;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.returns.business.revy.adolselection.data.ADOLLocationUiModel;
import java.util.HashMap;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ADOLLocationsCache.kt */
/* JADX INFO: loaded from: classes17.dex */
@Singleton
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001aB\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0006J\u001c\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010J\u000e\u0010\u0012\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\tJ\u001e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0015J\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u000e\u001a\u00020\t¢\u0006\u0002\u0010\u0017J\u000e\u0010\u0018\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\tJ\u0010\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bj\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/returns/business/revy/adolselection/refresh/ADOLLocationsCache;", "", "clock", "Lcom/amazon/rabbit/returns/business/revy/adolselection/refresh/RefreshClock;", "<init>", "(Lcom/amazon/rabbit/returns/business/revy/adolselection/refresh/RefreshClock;)V", "()V", "entries", "Ljava/util/HashMap;", "Lcom/amazon/rabbit/returns/business/revy/adolselection/refresh/CacheKey;", "Lcom/amazon/rabbit/returns/business/revy/adolselection/refresh/ADOLLocationsCache$Entry;", "Lkotlin/collections/HashMap;", "put", "", "key", "locations", "", "Lcom/amazon/rabbit/returns/business/revy/adolselection/data/ADOLLocationUiModel;", "markCalled", "get", "ttlMillis", "", "lastCalledElapsed", "(Lcom/amazon/rabbit/returns/business/revy/adolselection/refresh/CacheKey;)Ljava/lang/Long;", "clear", "nextStamp", "Entry", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ADOLLocationsCache {
    private final RefreshClock clock;
    private final HashMap<CacheKey, Entry> entries;

    /* JADX INFO: compiled from: ADOLLocationsCache.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/returns/business/revy/adolselection/refresh/ADOLLocationsCache$Entry;", "", "locations", "", "Lcom/amazon/rabbit/returns/business/revy/adolselection/data/ADOLLocationUiModel;", "lastCalled", "", "<init>", "(Ljava/util/List;J)V", "getLocations", "()Ljava/util/List;", "getLastCalled", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Entry {
        private final long lastCalled;
        private final List<ADOLLocationUiModel> locations;

        public Entry(List<ADOLLocationUiModel> list, long j2) {
            this.locations = list;
            this.lastCalled = j2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Entry copy$default(Entry entry, List list, long j2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = entry.locations;
            }
            if ((i2 & 2) != 0) {
                j2 = entry.lastCalled;
            }
            return entry.copy(list, j2);
        }

        public final List<ADOLLocationUiModel> component1() {
            return this.locations;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getLastCalled() {
            return this.lastCalled;
        }

        public final Entry copy(List<ADOLLocationUiModel> locations, long lastCalled) {
            return new Entry(locations, lastCalled);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Entry)) {
                return false;
            }
            Entry entry = (Entry) other;
            return Intrinsics.areEqual(this.locations, entry.locations) && this.lastCalled == entry.lastCalled;
        }

        public final long getLastCalled() {
            return this.lastCalled;
        }

        public final List<ADOLLocationUiModel> getLocations() {
            return this.locations;
        }

        public int hashCode() {
            List<ADOLLocationUiModel> list = this.locations;
            return Long.hashCode(this.lastCalled) + ((list == null ? 0 : list.hashCode()) * 31);
        }

        public String toString() {
            return "Entry(locations=" + this.locations + ", lastCalled=" + this.lastCalled + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    public ADOLLocationsCache() {
        this(RefreshClock.INSTANCE.getSYSTEM());
    }

    @Inject
    public ADOLLocationsCache(RefreshClock clock) {
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.clock = clock;
        this.entries = new HashMap<>();
    }

    private final long nextStamp(CacheKey key) {
        long jElapsedRealtimeMillis = this.clock.elapsedRealtimeMillis();
        Entry entry = this.entries.get(key);
        return entry != null ? Math.max(jElapsedRealtimeMillis, entry.getLastCalled()) : jElapsedRealtimeMillis;
    }

    public final synchronized void clear(CacheKey key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.entries.remove(key);
    }

    public final synchronized List<ADOLLocationUiModel> get(CacheKey key, long ttlMillis) {
        Intrinsics.checkNotNullParameter(key, "key");
        Entry entry = this.entries.get(key);
        if (entry == null) {
            return null;
        }
        List<ADOLLocationUiModel> locations = entry.getLocations();
        if (locations == null) {
            return null;
        }
        return this.clock.elapsedRealtimeMillis() - entry.getLastCalled() < ttlMillis ? locations : null;
    }

    public final synchronized Long lastCalledElapsed(CacheKey key) {
        Entry entry;
        Intrinsics.checkNotNullParameter(key, "key");
        entry = this.entries.get(key);
        return entry != null ? Long.valueOf(entry.getLastCalled()) : null;
    }

    public final synchronized void markCalled(CacheKey key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.entries.put(key, new Entry(null, nextStamp(key)));
    }

    public final synchronized void put(CacheKey key, List<ADOLLocationUiModel> locations) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(locations, "locations");
        if (locations.isEmpty()) {
            throw new IllegalArgumentException("put requires a non-empty locations list; use markCalled for empty/error outcomes");
        }
        this.entries.put(key, new Entry(locations, nextStamp(key)));
    }
}
