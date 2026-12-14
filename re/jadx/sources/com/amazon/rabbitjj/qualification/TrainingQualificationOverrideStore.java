package com.amazon.rabbitjj.qualification;

import kotlin.Metadata;

/* JADX INFO: compiled from: TrainingQualificationOverrideStore.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\b\bf\u0018\u00002\u00020\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u0004\u0018\u00010\tX¦\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u0004\u0018\u00010\tX¦\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\r¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbitjj/qualification/TrainingQualificationOverrideStore;", "", "status", "Lcom/amazon/rabbitjj/qualification/QualificationOverrideStatus;", "getStatus", "()Lcom/amazon/rabbitjj/qualification/QualificationOverrideStatus;", "setStatus", "(Lcom/amazon/rabbitjj/qualification/QualificationOverrideStatus;)V", "activeTtlMs", "", "getActiveTtlMs", "()Ljava/lang/Long;", "setActiveTtlMs", "(Ljava/lang/Long;)V", "nonActiveTtlMs", "getNonActiveTtlMs", "setNonActiveTtlMs", "impl_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface TrainingQualificationOverrideStore {
    Long getActiveTtlMs();

    Long getNonActiveTtlMs();

    QualificationOverrideStatus getStatus();

    void setActiveTtlMs(Long l2);

    void setNonActiveTtlMs(Long l2);

    void setStatus(QualificationOverrideStatus qualificationOverrideStatus);
}
