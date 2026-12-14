package e;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes19.dex */
public final class R1 implements FlowCollector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FlowCollector f7963a;

    public R1(FlowCollector flowCollector) {
        this.f7963a = flowCollector;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        Q1 q1;
        if (continuation instanceof Q1) {
            q1 = (Q1) continuation;
            int i2 = q1.f7957b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                q1.f7957b = i2 - Integer.MIN_VALUE;
            } else {
                q1 = new Q1(this, continuation);
            }
        } else {
            q1 = new Q1(this, continuation);
        }
        Object obj2 = q1.f7956a;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = q1.f7957b;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj2);
            List input = (List) obj;
            T1 mapper = T1.f7973a;
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            Intrinsics.checkNotNullParameter(input, "input");
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(input, 10));
            Iterator it = input.iterator();
            while (it.hasNext()) {
                arrayList.add(mapper.a(it.next()));
            }
            q1.f7958c = SpillingKt.nullOutSpilledVariable(obj);
            q1.f7960e = SpillingKt.nullOutSpilledVariable(q1);
            q1.f7961f = SpillingKt.nullOutSpilledVariable(obj);
            FlowCollector flowCollector = this.f7963a;
            q1.f7962g = SpillingKt.nullOutSpilledVariable(flowCollector);
            q1.f7957b = 1;
            if (flowCollector.emit(arrayList, q1) == coroutine_suspended) {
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
