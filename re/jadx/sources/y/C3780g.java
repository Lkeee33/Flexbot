package y;

import androidx.datastore.preferences.core.Preferences;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: renamed from: y.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes21.dex */
public final class C3780g implements FlowCollector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FlowCollector f10673a;

    public C3780g(FlowCollector flowCollector) {
        this.f10673a = flowCollector;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        C3779f c3779f;
        if (continuation instanceof C3779f) {
            c3779f = (C3779f) continuation;
            int i2 = c3779f.f10667b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c3779f.f10667b = i2 - Integer.MIN_VALUE;
            } else {
                c3779f = new C3779f(this, continuation);
            }
        } else {
            c3779f = new C3779f(this, continuation);
        }
        Object obj2 = c3779f.f10666a;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c3779f.f10667b;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj2);
            Object obj3 = ((Preferences) obj).get(AbstractC3777d.f10664a);
            c3779f.f10668c = SpillingKt.nullOutSpilledVariable(obj);
            c3779f.f10670e = SpillingKt.nullOutSpilledVariable(c3779f);
            c3779f.f10671f = SpillingKt.nullOutSpilledVariable(obj);
            FlowCollector flowCollector = this.f10673a;
            c3779f.f10672g = SpillingKt.nullOutSpilledVariable(flowCollector);
            c3779f.f10667b = 1;
            if (flowCollector.emit(obj3, c3779f) == coroutine_suspended) {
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
