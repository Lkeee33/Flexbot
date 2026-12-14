package com.amazon.android.quality;

import com.amazon.rabbit.android.log.RLog;
import defpackage.GalleryPresenter$Model$Show$$ExternalSyntheticOutline0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt___MapsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* JADX INFO: compiled from: ThreadStats.kt */
/* JADX INFO: loaded from: classes.dex */
@Singleton
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0002H\u0016J\b\u0010\u0010\u001a\u00020\u0002H\u0016J\b\u0010\u0011\u001a\u00020\u0002H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0002X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/amazon/android/quality/ThreadStats;", "Lcom/amazon/android/quality/QualityStats;", "Lcom/amazon/android/quality/ThreadMetrics;", "<init>", "()V", "cachedThreadCount", "Ljava/util/concurrent/atomic/AtomicInteger;", "cachedTopThreadCounts", "", "Lkotlin/Pair;", "", "", "maxThreadMetrics", "collectStatSample", "", "getQualityMetric", "getAvgQualityMetric", "getMaxQualityMetric", "AppQualityStatsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class ThreadStats implements QualityStats<ThreadMetrics> {
    private AtomicInteger cachedThreadCount = new AtomicInteger(0);
    private final List<Pair<String, Integer>> cachedTopThreadCounts = new ArrayList();
    private ThreadMetrics maxThreadMetrics = new ThreadMetrics(0, CollectionsKt__CollectionsKt.emptyList());

    @Inject
    public ThreadStats() {
    }

    @Override // com.amazon.android.quality.QualityStats
    public void collectStatSample() throws IOException {
        Map<Thread, StackTraceElement[]> allStackTraces = Thread.getAllStackTraces();
        this.cachedThreadCount.set(allStackTraces.size());
        RLog.i("ThreadStats", "Total thread count:  " + this.cachedThreadCount, (Throwable) null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Regex regex = new Regex("[- _#]+");
        Intrinsics.checkNotNull(allStackTraces);
        Iterator<Map.Entry<Thread, StackTraceElement[]>> it = allStackTraces.entrySet().iterator();
        while (it.hasNext()) {
            String name = it.next().getKey().getName();
            Intrinsics.checkNotNull(name);
            List listSplit = regex.split(0, name);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listSplit) {
                if (StringsKt__StringNumberConversionsKt.toIntOrNull((String) obj) == null) {
                    arrayList.add(obj);
                }
            }
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, "-", null, null, 0, null, null, 62, null);
            if (linkedHashMap.containsKey(strJoinToString$default)) {
                Object obj2 = linkedHashMap.get(strJoinToString$default);
                Intrinsics.checkNotNull(obj2);
                linkedHashMap.put(strJoinToString$default, Integer.valueOf(((Number) obj2).intValue() + 1));
            } else {
                linkedHashMap.put(strJoinToString$default, 1);
            }
        }
        RLog.i("ThreadStats", GalleryPresenter$Model$Show$$ExternalSyntheticOutline0.m(this.cachedThreadCount.get(), "Current total thread number: ", " with similar thread counts: ", CollectionsKt___CollectionsKt.joinToString$default(linkedHashMap.entrySet(), null, null, null, 0, null, null, 63, null)), (Throwable) null);
        synchronized (this) {
            this.cachedTopThreadCounts.clear();
            this.cachedTopThreadCounts.addAll(CollectionsKt___CollectionsKt.take(CollectionsKt___CollectionsKt.sortedWith(MapsKt___MapsKt.toList(linkedHashMap), new Comparator() { // from class: com.amazon.android.quality.ThreadStats$collectStatSample$lambda$3$$inlined$sortedByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t2, T t3) {
                    return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((Number) ((Pair) t3).second).intValue()), Integer.valueOf(((Number) ((Pair) t2).second).intValue()));
                }
            }), 5));
            this.maxThreadMetrics = this.maxThreadMetrics.max(new ThreadMetrics(this.cachedThreadCount.get(), this.cachedTopThreadCounts));
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.amazon.android.quality.QualityStats
    public ThreadMetrics getAvgQualityMetric() {
        return new ThreadMetrics(this.cachedThreadCount.get(), this.cachedTopThreadCounts);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.amazon.android.quality.QualityStats
    /* JADX INFO: renamed from: getMaxQualityMetric, reason: from getter */
    public ThreadMetrics getMaxMemoryMetrics() {
        return this.maxThreadMetrics;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.amazon.android.quality.QualityStats
    public ThreadMetrics getQualityMetric() {
        return new ThreadMetrics(this.cachedThreadCount.get(), this.cachedTopThreadCounts);
    }
}
