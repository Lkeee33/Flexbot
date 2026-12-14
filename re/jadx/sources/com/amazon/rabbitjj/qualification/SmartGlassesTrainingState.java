package com.amazon.rabbitjj.qualification;

import kotlin.Metadata;
import kotlin.Unit;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: SmartGlassesTrainingState.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\bH&J\b\u0010\u000e\u001a\u00020\nH&J\b\u0010\u000f\u001a\u00020\nH&J\b\u0010\u0014\u001a\u00020\nH&J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u0018H&J \u0010\u0019\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001cH&J\b\u0010\u001d\u001a\u00020\nH&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0006R\u0018\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0006R\u0018\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\u0011X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001eÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbitjj/qualification/SmartGlassesTrainingState;", "", "qualificationStatus", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/amazon/rabbitjj/qualification/TrainingQualificationStatus;", "getQualificationStatus", "()Lkotlinx/coroutines/flow/StateFlow;", "isDeviceUseBlocked", "", "setDeviceUseBlocked", "", "blocked", "wasUnpairedForTraining", "getWasUnpairedForTraining", "setUnpairedForTraining", "acknowledgeUnpairedForTraining", "refreshRequests", "Lkotlinx/coroutines/flow/SharedFlow;", "getRefreshRequests", "()Lkotlinx/coroutines/flow/SharedFlow;", "requestRefresh", "restoreFor", "Lcom/amazon/rabbitjj/qualification/CachedTrainingQualification;", "transporterId", "", "setQualification", "status", "fetchedAtEpochMs", "", "clearInMemory", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SmartGlassesTrainingState {
    void acknowledgeUnpairedForTraining();

    void clearInMemory();

    StateFlow<TrainingQualificationStatus> getQualificationStatus();

    SharedFlow<Unit> getRefreshRequests();

    StateFlow<Boolean> getWasUnpairedForTraining();

    StateFlow<Boolean> isDeviceUseBlocked();

    void requestRefresh();

    CachedTrainingQualification restoreFor(String transporterId);

    void setDeviceUseBlocked(boolean blocked);

    void setQualification(String transporterId, TrainingQualificationStatus status, long fetchedAtEpochMs);

    void setUnpairedForTraining();
}
