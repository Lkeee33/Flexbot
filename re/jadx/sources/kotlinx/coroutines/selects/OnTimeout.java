package kotlinx.coroutines.selects;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: OnTimeout.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class OnTimeout {
    public final long timeMillis;

    public OnTimeout(long j2) {
        this.timeMillis = j2;
    }

    public static final void access$register(OnTimeout onTimeout, SelectInstance selectInstance, Object obj) {
        long j2 = onTimeout.timeMillis;
        if (j2 <= 0) {
            selectInstance.selectInRegistrationPhase(Unit.INSTANCE);
            return;
        }
        OnTimeout$$ExternalSyntheticLambda0 onTimeout$$ExternalSyntheticLambda0 = new OnTimeout$$ExternalSyntheticLambda0(0, selectInstance, onTimeout);
        Intrinsics.checkNotNull(selectInstance, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>");
        SelectImplementation selectImplementation = (SelectImplementation) selectInstance;
        CoroutineContext coroutineContext = selectImplementation.context;
        selectImplementation.disposableHandleOrSegment = DelayKt.getDelay(coroutineContext).invokeOnTimeout(j2, onTimeout$$ExternalSyntheticLambda0, coroutineContext);
    }

    public static /* synthetic */ void getSelectClause$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void register$lambda$0(SelectInstance selectInstance, OnTimeout onTimeout) {
        selectInstance.trySelect(onTimeout, Unit.INSTANCE);
    }
}
