package y;

import androidx.datastore.preferences.core.Preferences;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes21.dex */
public final class G implements FlowCollector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FlowCollector f10655a;

    public G(FlowCollector flowCollector) {
        this.f10655a = flowCollector;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        F f2;
        if (continuation instanceof F) {
            f2 = (F) continuation;
            int i2 = f2.f10649b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                f2.f10649b = i2 - Integer.MIN_VALUE;
            } else {
                f2 = new F(this, continuation);
            }
        } else {
            f2 = new F(this, continuation);
        }
        Object obj2 = f2.f10648a;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = f2.f10649b;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj2);
            String str = (String) ((Preferences) obj).get(y.f10712a);
            if (str == null) {
                str = "";
            }
            f2.f10650c = SpillingKt.nullOutSpilledVariable(obj);
            f2.f10652e = SpillingKt.nullOutSpilledVariable(f2);
            f2.f10653f = SpillingKt.nullOutSpilledVariable(obj);
            FlowCollector flowCollector = this.f10655a;
            f2.f10654g = SpillingKt.nullOutSpilledVariable(flowCollector);
            f2.f10649b = 1;
            if (flowCollector.emit(str, f2) == coroutine_suspended) {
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
