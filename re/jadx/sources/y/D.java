package y;

import androidx.datastore.preferences.core.Preferences;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes21.dex */
public final class D implements FlowCollector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FlowCollector f10646a;

    public D(FlowCollector flowCollector) {
        this.f10646a = flowCollector;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        C c2;
        if (continuation instanceof C) {
            c2 = (C) continuation;
            int i2 = c2.f10640b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c2.f10640b = i2 - Integer.MIN_VALUE;
            } else {
                c2 = new C(this, continuation);
            }
        } else {
            c2 = new C(this, continuation);
        }
        Object obj2 = c2.f10639a;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c2.f10640b;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj2);
            Long l2 = (Long) ((Preferences) obj).get(y.f10714c);
            Long lBoxLong = Boxing.boxLong(l2 != null ? l2.longValue() : 0L);
            c2.f10641c = SpillingKt.nullOutSpilledVariable(obj);
            c2.f10643e = SpillingKt.nullOutSpilledVariable(c2);
            c2.f10644f = SpillingKt.nullOutSpilledVariable(obj);
            FlowCollector flowCollector = this.f10646a;
            c2.f10645g = SpillingKt.nullOutSpilledVariable(flowCollector);
            c2.f10640b = 1;
            if (flowCollector.emit(lBoxLong, c2) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj2);
        }
        return Unit.INSTANCE;
    }
}
