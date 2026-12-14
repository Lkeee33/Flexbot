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

/* JADX INFO: renamed from: e.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class C3357z implements FlowCollector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FlowCollector f8292a;

    public C3357z(FlowCollector flowCollector) {
        this.f8292a = flowCollector;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        C3355y c3355y;
        if (continuation instanceof C3355y) {
            c3355y = (C3355y) continuation;
            int i2 = c3355y.f8283b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c3355y.f8283b = i2 - Integer.MIN_VALUE;
            } else {
                c3355y = new C3355y(this, continuation);
            }
        } else {
            c3355y = new C3355y(this, continuation);
        }
        Object obj2 = c3355y.f8282a;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c3355y.f8283b;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj2);
            List input = (List) obj;
            B mapper = B.f7837a;
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            Intrinsics.checkNotNullParameter(input, "input");
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(input, 10));
            Iterator it = input.iterator();
            while (it.hasNext()) {
                arrayList.add(mapper.a(it.next()));
            }
            c3355y.f8284c = SpillingKt.nullOutSpilledVariable(obj);
            c3355y.f8286e = SpillingKt.nullOutSpilledVariable(c3355y);
            c3355y.f8287f = SpillingKt.nullOutSpilledVariable(obj);
            FlowCollector flowCollector = this.f8292a;
            c3355y.f8288g = SpillingKt.nullOutSpilledVariable(flowCollector);
            c3355y.f8283b = 1;
            if (flowCollector.emit(arrayList, c3355y) == coroutine_suspended) {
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
