package com.amazon.lastmile.mobile.workflow.migration;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: PopState.kt */
/* JADX INFO: loaded from: classes25.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0003H\u0096@¢\u0006\u0002\u0010\bJ\"\u0010\t\u001a\u000e\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00012\u0006\u0010\n\u001a\u00020\u0002H\u0096@¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/lastmile/mobile/workflow/migration/PopState;", "Lcom/amazon/lastmile/mobile/workflow/migration/State;", "", "Lcom/amazon/lastmile/mobile/workflow/migration/State$Context;", "<init>", "()V", "before", "context", "(Lcom/amazon/lastmile/mobile/workflow/migration/State$Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "after", "element", "(Ljava/lang/Void;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PopState implements State {
    public static final int $stable = 0;

    @Override // com.amazon.lastmile.mobile.workflow.migration.State
    public /* bridge */ /* synthetic */ Object after(Object obj, Continuation continuation) {
        return after((Void) obj, (Continuation<? super State<?, ?, ?>>) continuation);
    }

    public Object after(Void r1, Continuation<? super State<?, ?, ?>> continuation) {
        throw new IllegalStateException("PopState should not be executed directly");
    }

    @Override // com.amazon.lastmile.mobile.workflow.migration.State
    public Object before(State.Context context, Continuation<?> continuation) {
        throw new IllegalStateException("PopState should not be executed directly");
    }

    @Override // com.amazon.lastmile.mobile.workflow.migration.State
    public /* bridge */ Object error(Throwable th, Continuation<? super State<?, ?, ?>> continuation) {
        return super.error(th, continuation);
    }
}
