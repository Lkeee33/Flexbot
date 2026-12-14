package com.amazon.flex.scheduling.coachmarks;

import com.amazon.mobile.attestation.AttestationMetricValue;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import kotlin.Metadata;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: CoachmarkStore.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\nH&J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\nH&J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\nH&J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\nH&J\u0010\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\nH&J\b\u0010\u0013\u001a\u00020\fH&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/coachmarks/CoachmarkStore;", "", "changes", "Lkotlinx/coroutines/flow/StateFlow;", "", "getChanges", "()Lkotlinx/coroutines/flow/StateFlow;", "donations", "", ExecutionEventDaoConstants.COLUMN_EVENT_ID, "", "donate", "", "displayCount", "coachmarkId", "recordDisplay", "isInvalidated", "", "invalidate", AttestationMetricValue.FLOW_RESET, "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface CoachmarkStore {
    int displayCount(String coachmarkId);

    void donate(String eventId);

    int donations(String eventId);

    StateFlow<Long> getChanges();

    void invalidate(String coachmarkId);

    boolean isInvalidated(String coachmarkId);

    void recordDisplay(String coachmarkId);

    void reset();
}
