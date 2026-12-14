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
public final class A implements FlowCollector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FlowCollector f10637a;

    public A(FlowCollector flowCollector) {
        this.f10637a = flowCollector;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        z zVar;
        if (continuation instanceof z) {
            zVar = (z) continuation;
            int i2 = zVar.f10716b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zVar.f10716b = i2 - Integer.MIN_VALUE;
            } else {
                zVar = new z(this, continuation);
            }
        } else {
            zVar = new z(this, continuation);
        }
        Object obj2 = zVar.f10715a;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = zVar.f10716b;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj2);
            Long l2 = (Long) ((Preferences) obj).get(y.f10713b);
            Long lBoxLong = Boxing.boxLong(l2 != null ? l2.longValue() : 0L);
            zVar.f10717c = SpillingKt.nullOutSpilledVariable(obj);
            zVar.f10719e = SpillingKt.nullOutSpilledVariable(zVar);
            zVar.f10720f = SpillingKt.nullOutSpilledVariable(obj);
            FlowCollector flowCollector = this.f10637a;
            zVar.f10721g = SpillingKt.nullOutSpilledVariable(flowCollector);
            zVar.f10716b = 1;
            if (flowCollector.emit(lBoxLong, zVar) == coroutine_suspended) {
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
