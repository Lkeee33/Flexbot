package com.amazon.rabbitkirchhoff.locationcadence;

import com.amazon.rabbit.android.metrics.CorrelationIdMetricsHelper;
import kotlin.Metadata;

/* JADX INFO: compiled from: LocationCadenceStore.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\u0007\u001a\u00020\u0003H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbitkirchhoff/locationcadence/LocationCadenceStore;", "", CorrelationIdMetricsHelper.ATTRIBUTE_SAVE, "", "state", "Lcom/amazon/rabbitkirchhoff/locationcadence/BoostState;", "load", "clear", "LastMileOnboardSensorML-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface LocationCadenceStore {
    void clear();

    BoostState load();

    void save(BoostState state);
}
