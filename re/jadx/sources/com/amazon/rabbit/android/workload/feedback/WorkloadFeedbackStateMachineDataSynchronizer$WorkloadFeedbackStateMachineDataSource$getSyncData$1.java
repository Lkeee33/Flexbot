package com.amazon.rabbit.android.workload.feedback;

import com.amazon.rabbit.platform.data.StateMachineDataSource;
import java.io.ByteArrayInputStream;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: WorkloadFeedbackStateMachineDataSynchronizer.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\n\u0010\u0005\u001a\u00020\u0006H\u0096\u0082\u0004J\n\u0010\u0007\u001a\u00020\u0002H\u0096\u0082\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"com/amazon/rabbit/android/workload/feedback/WorkloadFeedbackStateMachineDataSynchronizer$WorkloadFeedbackStateMachineDataSource$getSyncData$1", "", "Lcom/amazon/rabbit/platform/data/StateMachineDataSource;", "currentIndex", "", "hasNext", "", "next", "RabbitWorkloadFeedback-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkloadFeedbackStateMachineDataSynchronizer$WorkloadFeedbackStateMachineDataSource$getSyncData$1 implements Iterator<StateMachineDataSource>, KMappedMarker {
    private int currentIndex;
    final /* synthetic */ WorkloadFeedbackStateMachineDataSynchronizer.WorkloadFeedbackStateMachineDataSource this$0;

    public WorkloadFeedbackStateMachineDataSynchronizer$WorkloadFeedbackStateMachineDataSource$getSyncData$1(WorkloadFeedbackStateMachineDataSynchronizer.WorkloadFeedbackStateMachineDataSource workloadFeedbackStateMachineDataSource) {
        this.this$0 = workloadFeedbackStateMachineDataSource;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.currentIndex < WorkloadFeedbackStateMachineDataSynchronizer.WorkloadFeedbackStateMachineDataSource.stateMachineAssetNames.size();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.Iterator
    public StateMachineDataSource next() {
        ByteArrayInputStream byteArrayInputStream;
        List list = WorkloadFeedbackStateMachineDataSynchronizer.WorkloadFeedbackStateMachineDataSource.stateMachineAssetNames;
        int i2 = this.currentIndex;
        this.currentIndex = i2 + 1;
        WorkloadFeedbackStateMachineDataSynchronizer.WorkloadFeedbackStateMachineDataSource.RiseStateMachineBundle riseStateMachineBundle = (WorkloadFeedbackStateMachineDataSynchronizer.WorkloadFeedbackStateMachineDataSource.RiseStateMachineBundle) list.get(i2);
        String stateMachineName = riseStateMachineBundle.getStateMachineName();
        WorkloadFeedbackStateMachineDataSynchronizer.WorkloadFeedbackStateMachineDataSource workloadFeedbackStateMachineDataSource = this.this$0;
        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(workloadFeedbackStateMachineDataSource.getStateMachineStreamAsync(workloadFeedbackStateMachineDataSource.context, riseStateMachineBundle.getStateMachineName(), "statemachine"));
        if (riseStateMachineBundle.getAspectDocumentId() != null) {
            WorkloadFeedbackStateMachineDataSynchronizer.WorkloadFeedbackStateMachineDataSource workloadFeedbackStateMachineDataSource2 = this.this$0;
            byteArrayInputStream = new ByteArrayInputStream(workloadFeedbackStateMachineDataSource2.getStateMachineStreamAsync(workloadFeedbackStateMachineDataSource2.context, riseStateMachineBundle.getStateMachineName(), "aspects"));
        } else {
            byteArrayInputStream = null;
        }
        return new StateMachineDataSource(stateMachineName, byteArrayInputStream2, byteArrayInputStream, null, 8, null);
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
