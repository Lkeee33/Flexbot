package com.withpersona.sdk2.inquiry.shared.data_collection;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: loaded from: classes19.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class DataCollectorModule_DataCollectorFactory implements Factory<DataCollector> {
    public final DataCollectorModule module;

    public DataCollectorModule_DataCollectorFactory(DataCollectorModule dataCollectorModule) {
        this.module = dataCollectorModule;
    }

    public static DataCollectorModule_DataCollectorFactory create(DataCollectorModule dataCollectorModule) {
        return new DataCollectorModule_DataCollectorFactory(dataCollectorModule);
    }

    public static DataCollector dataCollector(DataCollectorModule dataCollectorModule) {
        return (DataCollector) Preconditions.checkNotNullFromProvides(dataCollectorModule.dataCollector());
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return dataCollector(this.module);
    }
}
