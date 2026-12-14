package com.amazon.flex.scheduling.coachmarks;

import androidx.compose.runtime.internal.StabilityInferred;
import coil3.ComponentRegistry$Builder$$ExternalSyntheticLambda2;
import coil3.ComponentRegistry$Builder$$ExternalSyntheticLambda3;
import com.amazon.mobile.attestation.AttestationMetricValue;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import g.s0$$ExternalSyntheticLambda0;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: CoachmarkStore.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0006H\u0016J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u0006H\u0016J\u0010\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0006H\u0016J\u0010\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0006H\u0016J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u0006H\u0016J\u0010\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0006H\u0016J\b\u0010\u001c\u001a\u00020\u0015H\u0016J\u0016\u0010\u001d\u001a\u00020\u00152\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00150\u001fH\u0002R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006 "}, d2 = {"Lcom/amazon/flex/scheduling/coachmarks/InMemoryCoachmarkStore;", "Lcom/amazon/flex/scheduling/coachmarks/CoachmarkStore;", "<init>", "()V", "donated", "", "", "", "displayed", "invalidated", "", "_changes", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "changes", "Lkotlinx/coroutines/flow/StateFlow;", "getChanges", "()Lkotlinx/coroutines/flow/StateFlow;", "donations", ExecutionEventDaoConstants.COLUMN_EVENT_ID, "donate", "", "displayCount", "coachmarkId", "recordDisplay", "isInvalidated", "", "invalidate", AttestationMetricValue.FLOW_RESET, "bump", "write", "Lkotlin/Function0;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class InMemoryCoachmarkStore implements CoachmarkStore {
    public static final int $stable = 8;
    private final Map<String, Integer> donated = new LinkedHashMap();
    private final Map<String, Integer> displayed = new LinkedHashMap();
    private final Set<String> invalidated = new LinkedHashSet();
    private final MutableStateFlow<Long> _changes = StateFlowKt.MutableStateFlow(0L);

    private final void bump(Function0<Unit> write) {
        write.invoke();
        MutableStateFlow<Long> mutableStateFlow = this._changes;
        mutableStateFlow.setValue(Long.valueOf(mutableStateFlow.getValue().longValue() + 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit donate$lambda$0(InMemoryCoachmarkStore inMemoryCoachmarkStore, String str) {
        inMemoryCoachmarkStore.donated.put(str, Integer.valueOf(inMemoryCoachmarkStore.donations(str) + 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invalidate$lambda$0(InMemoryCoachmarkStore inMemoryCoachmarkStore, String str) {
        inMemoryCoachmarkStore.invalidated.add(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit recordDisplay$lambda$0(InMemoryCoachmarkStore inMemoryCoachmarkStore, String str) {
        inMemoryCoachmarkStore.displayed.put(str, Integer.valueOf(inMemoryCoachmarkStore.displayCount(str) + 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit reset$lambda$0(InMemoryCoachmarkStore inMemoryCoachmarkStore) {
        inMemoryCoachmarkStore.donated.clear();
        inMemoryCoachmarkStore.displayed.clear();
        inMemoryCoachmarkStore.invalidated.clear();
        return Unit.INSTANCE;
    }

    @Override // com.amazon.flex.scheduling.coachmarks.CoachmarkStore
    public int displayCount(String coachmarkId) {
        Intrinsics.checkNotNullParameter(coachmarkId, "coachmarkId");
        Integer num = this.displayed.get(coachmarkId);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    @Override // com.amazon.flex.scheduling.coachmarks.CoachmarkStore
    public void donate(String eventId) {
        Intrinsics.checkNotNullParameter(eventId, "eventId");
        bump(new InMemoryCoachmarkStore$$ExternalSyntheticLambda0(0, this, eventId));
    }

    @Override // com.amazon.flex.scheduling.coachmarks.CoachmarkStore
    public int donations(String eventId) {
        Intrinsics.checkNotNullParameter(eventId, "eventId");
        Integer num = this.donated.get(eventId);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    @Override // com.amazon.flex.scheduling.coachmarks.CoachmarkStore
    public StateFlow<Long> getChanges() {
        return this._changes;
    }

    @Override // com.amazon.flex.scheduling.coachmarks.CoachmarkStore
    public void invalidate(String coachmarkId) {
        Intrinsics.checkNotNullParameter(coachmarkId, "coachmarkId");
        if (this.invalidated.contains(coachmarkId)) {
            return;
        }
        bump(new ComponentRegistry$Builder$$ExternalSyntheticLambda3(1, this, coachmarkId));
    }

    @Override // com.amazon.flex.scheduling.coachmarks.CoachmarkStore
    public boolean isInvalidated(String coachmarkId) {
        Intrinsics.checkNotNullParameter(coachmarkId, "coachmarkId");
        return this.invalidated.contains(coachmarkId);
    }

    @Override // com.amazon.flex.scheduling.coachmarks.CoachmarkStore
    public void recordDisplay(String coachmarkId) {
        Intrinsics.checkNotNullParameter(coachmarkId, "coachmarkId");
        bump(new s0$$ExternalSyntheticLambda0(3, this, coachmarkId));
    }

    @Override // com.amazon.flex.scheduling.coachmarks.CoachmarkStore
    public void reset() {
        bump(new ComponentRegistry$Builder$$ExternalSyntheticLambda2(this, 4));
    }
}
