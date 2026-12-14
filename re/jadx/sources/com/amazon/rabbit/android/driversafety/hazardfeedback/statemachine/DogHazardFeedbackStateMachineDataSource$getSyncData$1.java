package com.amazon.rabbit.android.driversafety.hazardfeedback.statemachine;

import com.amazon.rabbit.platform.data.StateMachineDataSource;
import java.io.ByteArrayInputStream;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: DogHazardFeedbackStateMachineDataSource.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\n\u0010\u0005\u001a\u00020\u0006H\u0096\u0082\u0004J\n\u0010\u0007\u001a\u00020\u0002H\u0096\u0082\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"com/amazon/rabbit/android/driversafety/hazardfeedback/statemachine/DogHazardFeedbackStateMachineDataSource$getSyncData$1", "", "Lcom/amazon/rabbit/platform/data/StateMachineDataSource;", "currentIndex", "", "hasNext", "", "next", "RabbitHazardFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DogHazardFeedbackStateMachineDataSource$getSyncData$1 implements Iterator<StateMachineDataSource>, KMappedMarker {
    private int currentIndex;
    final /* synthetic */ DogHazardFeedbackStateMachineDataSource this$0;

    public DogHazardFeedbackStateMachineDataSource$getSyncData$1(DogHazardFeedbackStateMachineDataSource dogHazardFeedbackStateMachineDataSource) {
        this.this$0 = dogHazardFeedbackStateMachineDataSource;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.currentIndex < DogHazardFeedbackStateMachineDataSource.stateMachineAssetNames.size();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.Iterator
    public StateMachineDataSource next() {
        ByteArrayInputStream byteArrayInputStream;
        List list = DogHazardFeedbackStateMachineDataSource.stateMachineAssetNames;
        int i2 = this.currentIndex;
        this.currentIndex = i2 + 1;
        DogHazardFeedbackStateMachineDataSource.RiseStateMachineBundle riseStateMachineBundle = (DogHazardFeedbackStateMachineDataSource.RiseStateMachineBundle) list.get(i2);
        String stateMachineName = riseStateMachineBundle.getStateMachineName();
        DogHazardFeedbackStateMachineDataSource dogHazardFeedbackStateMachineDataSource = this.this$0;
        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(dogHazardFeedbackStateMachineDataSource.getStateMachineStream(dogHazardFeedbackStateMachineDataSource.context, riseStateMachineBundle.getStateMachineName(), "statemachine"));
        if (riseStateMachineBundle.getAspectDocumentId() != null) {
            DogHazardFeedbackStateMachineDataSource dogHazardFeedbackStateMachineDataSource2 = this.this$0;
            byteArrayInputStream = new ByteArrayInputStream(dogHazardFeedbackStateMachineDataSource2.getStateMachineStream(dogHazardFeedbackStateMachineDataSource2.context, riseStateMachineBundle.getStateMachineName(), "aspects"));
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
