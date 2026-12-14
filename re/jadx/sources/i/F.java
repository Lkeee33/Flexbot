package i;

import androidx.datastore.preferences.core.Preferences;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes19.dex */
public final class F implements FlowCollector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FlowCollector f8746a;

    public F(FlowCollector flowCollector) {
        this.f8746a = flowCollector;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        E e2;
        if (continuation instanceof E) {
            e2 = (E) continuation;
            int i2 = e2.f8740b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                e2.f8740b = i2 - Integer.MIN_VALUE;
            } else {
                e2 = new E(this, continuation);
            }
        } else {
            e2 = new E(this, continuation);
        }
        Object obj2 = e2.f8739a;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = e2.f8740b;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj2);
            Object obj3 = ((Preferences) obj).get(D.f8738a);
            e2.f8741c = SpillingKt.nullOutSpilledVariable(obj);
            e2.f8743e = SpillingKt.nullOutSpilledVariable(e2);
            e2.f8744f = SpillingKt.nullOutSpilledVariable(obj);
            FlowCollector flowCollector = this.f8746a;
            e2.f8745g = SpillingKt.nullOutSpilledVariable(flowCollector);
            e2.f8740b = 1;
            if (flowCollector.emit(obj3, e2) == coroutine_suspended) {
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
