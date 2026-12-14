package com.amazon.lastmile.mobile.workflow.migration;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FailState.kt */
/* JADX INFO: loaded from: classes25.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001b\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0003H\u0096@¢\u0006\u0002\u0010\u000eJ\"\u0010\u000f\u001a\u000e\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00012\u0006\u0010\u0010\u001a\u00020\u0002H\u0096@¢\u0006\u0002\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\u0012"}, d2 = {"Lcom/amazon/lastmile/mobile/workflow/migration/FailState;", "Lcom/amazon/lastmile/mobile/workflow/migration/State;", "", "Lcom/amazon/lastmile/mobile/workflow/migration/State$Context;", "error", "", "errorCause", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getError", "()Ljava/lang/String;", "getErrorCause", "before", "context", "(Lcom/amazon/lastmile/mobile/workflow/migration/State$Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "after", "element", "(Lkotlin/Unit;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FailState implements State<Unit, Unit, State.Context> {
    public static final int $stable = 0;
    private final String error;
    private final String errorCause;

    public FailState(String error, String str) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.error = error;
        this.errorCause = str;
    }

    public /* synthetic */ FailState(String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : str2);
    }

    @Override // com.amazon.lastmile.mobile.workflow.migration.State
    public /* bridge */ /* synthetic */ Object after(Unit unit, Continuation continuation) {
        return after2(unit, (Continuation<? super State<?, ?, ?>>) continuation);
    }

    /* JADX INFO: renamed from: after, reason: avoid collision after fix types in other method */
    public Object after2(Unit unit, Continuation<? super State<?, ?, ?>> continuation) throws WorkflowException {
        throw new WorkflowException(this.error, this.errorCause, null, 4, null);
    }

    @Override // com.amazon.lastmile.mobile.workflow.migration.State
    public Object before(State.Context context, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    @Override // com.amazon.lastmile.mobile.workflow.migration.State
    public /* bridge */ Object error(Throwable th, Continuation<? super State<?, ?, ?>> continuation) {
        return super.error(th, continuation);
    }

    public final String getError() {
        return this.error;
    }

    public final String getErrorCause() {
        return this.errorCause;
    }
}
