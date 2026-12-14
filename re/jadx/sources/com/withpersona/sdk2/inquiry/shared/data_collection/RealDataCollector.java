package com.withpersona.sdk2.inquiry.shared.data_collection;

import androidx.lifecycle.SavedStateHandle;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DataCollector.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class RealDataCollector implements DataCollector {
    private static final String COLLECTED_DATA_KEY = "com.withpersona.sdk2.inquiry.shared.data_collection.RealDataCollector.collectedData";
    public static final Companion Companion = new Companion(0);
    public final ArrayList<StepData> collectedData;
    public final boolean isActive;
    public final SavedStateHandle savedStateHandle;

    /* JADX INFO: compiled from: DataCollector.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/withpersona/sdk2/inquiry/shared/data_collection/RealDataCollector$Companion;", "", "<init>", "()V", "COLLECTED_DATA_KEY", "", "shared_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public RealDataCollector(SavedStateHandle savedStateHandle) {
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        this.savedStateHandle = savedStateHandle;
        ArrayList<StepData> arrayList = (ArrayList) savedStateHandle.get(COLLECTED_DATA_KEY);
        this.collectedData = arrayList == null ? new ArrayList<>() : arrayList;
        this.isActive = true;
    }

    @Override // com.withpersona.sdk2.inquiry.shared.data_collection.DataCollector
    public final boolean isActive() {
        return this.isActive;
    }

    @Override // com.withpersona.sdk2.inquiry.shared.data_collection.DataCollector
    public final void submit(StepData stepData) {
        Intrinsics.checkNotNullParameter(stepData, "stepData");
        ArrayList<StepData> arrayList = this.collectedData;
        arrayList.add(stepData);
        this.savedStateHandle.set(COLLECTED_DATA_KEY, arrayList);
    }
}
