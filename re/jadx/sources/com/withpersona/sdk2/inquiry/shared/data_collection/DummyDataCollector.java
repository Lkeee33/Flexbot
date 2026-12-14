package com.withpersona.sdk2.inquiry.shared.data_collection;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DataCollector.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/inquiry/shared/data_collection/DummyDataCollector;", "Lcom/withpersona/sdk2/inquiry/shared/data_collection/DataCollector;", "<init>", "()V", "shared_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DummyDataCollector implements DataCollector {
    @Override // com.withpersona.sdk2.inquiry.shared.data_collection.DataCollector
    public final boolean isActive() {
        return false;
    }

    @Override // com.withpersona.sdk2.inquiry.shared.data_collection.DataCollector
    public final void submit(StepData stepData) {
        Intrinsics.checkNotNullParameter(stepData, "stepData");
    }
}
