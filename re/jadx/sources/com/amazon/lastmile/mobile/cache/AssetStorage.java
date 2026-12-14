package com.amazon.lastmile.mobile.cache;

import com.amazon.rabbit.android.metrics.CorrelationIdMetricsHelper;
import kotlin.Metadata;
import kotlinx.io.Sink;
import kotlinx.io.Source;

/* JADX INFO: compiled from: AssetStorage.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\n\u001a\u00020\tH&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/cache/AssetStorage;", "", "sink", "Lkotlinx/io/Sink;", "id", "", "source", "Lkotlinx/io/Source;", CorrelationIdMetricsHelper.ATTRIBUTE_DELETE, "", "deleteAll", "impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface AssetStorage {
    void delete(String id);

    void deleteAll();

    Sink sink(String id);

    Source source(String id);
}
