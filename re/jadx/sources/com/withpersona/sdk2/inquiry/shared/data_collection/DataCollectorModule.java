package com.withpersona.sdk2.inquiry.shared.data_collection;

import dagger.Module;
import dagger.Provides;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DataCollectorModule.kt */
/* JADX INFO: loaded from: classes19.dex */
@Module
public final class DataCollectorModule {
    public final DataCollector dataCollector;

    public DataCollectorModule(DataCollector dataCollector) {
        Intrinsics.checkNotNullParameter(dataCollector, "dataCollector");
        this.dataCollector = dataCollector;
    }

    @Provides
    public final DataCollector dataCollector() {
        return this.dataCollector;
    }
}
