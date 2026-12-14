package com.amazon.lastmile.mobile.workflow.migration;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: SucceedState.kt */
/* JADX INFO: loaded from: classes25.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002B\u000f\u0012\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\u000b\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\u0004H\u0096@¢\u0006\u0002\u0010\rJ\"\u0010\u000e\u001a\u000e\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00022\u0006\u0010\u000f\u001a\u00020\u0003H\u0096@¢\u0006\u0002\u0010\u0010R\u0013\u0010\u0005\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\t¨\u0006\u0011"}, d2 = {"Lcom/amazon/lastmile/mobile/workflow/migration/SucceedState;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/amazon/lastmile/mobile/workflow/migration/State;", "", "Lcom/amazon/lastmile/mobile/workflow/migration/State$Context;", "output", "<init>", "(Ljava/lang/Object;)V", "getOutput", "()Ljava/lang/Object;", "Ljava/lang/Object;", "before", "context", "(Lcom/amazon/lastmile/mobile/workflow/migration/State$Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "after", "element", "(Lkotlin/Unit;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SucceedState<T> implements State<T, Unit, State.Context> {
    public static final int $stable = 0;
    private final T output;

    public SucceedState(T t2) {
        this.output = t2;
    }

    @Override // com.amazon.lastmile.mobile.workflow.migration.State
    public /* bridge */ /* synthetic */ Object after(Unit unit, Continuation continuation) {
        return after2(unit, (Continuation<? super State<?, ?, ?>>) continuation);
    }

    /* JADX INFO: renamed from: after, reason: avoid collision after fix types in other method */
    public Object after2(Unit unit, Continuation<? super State<?, ?, ?>> continuation) {
        return this;
    }

    @Override // com.amazon.lastmile.mobile.workflow.migration.State
    public Object before(State.Context context, Continuation<? super T> continuation) {
        return this.output;
    }

    @Override // com.amazon.lastmile.mobile.workflow.migration.State
    public /* bridge */ Object error(Throwable th, Continuation<? super State<?, ?, ?>> continuation) {
        return super.error(th, continuation);
    }

    public final T getOutput() {
        return this.output;
    }
}
