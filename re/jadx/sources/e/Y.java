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
public final class Y implements FlowCollector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FlowCollector f8018a;

    public Y(FlowCollector flowCollector) {
        this.f8018a = flowCollector;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        X x2;
        if (continuation instanceof X) {
            x2 = (X) continuation;
            int i2 = x2.f8008b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                x2.f8008b = i2 - Integer.MIN_VALUE;
            } else {
                x2 = new X(this, continuation);
            }
        } else {
            x2 = new X(this, continuation);
        }
        Object obj2 = x2.f8007a;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = x2.f8008b;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj2);
            List input = (List) obj;
            C3289a0 mapper = C3289a0.f8021a;
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            Intrinsics.checkNotNullParameter(input, "input");
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(input, 10));
            Iterator it = input.iterator();
            while (it.hasNext()) {
                arrayList.add(mapper.a(it.next()));
            }
            x2.f8009c = SpillingKt.nullOutSpilledVariable(obj);
            x2.f8011e = SpillingKt.nullOutSpilledVariable(x2);
            x2.f8012f = SpillingKt.nullOutSpilledVariable(obj);
            FlowCollector flowCollector = this.f8018a;
            x2.f8013g = SpillingKt.nullOutSpilledVariable(flowCollector);
            x2.f8008b = 1;
            if (flowCollector.emit(arrayList, x2) == coroutine_suspended) {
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
