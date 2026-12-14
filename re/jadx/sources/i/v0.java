package i;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes19.dex */
public final class v0 implements FlowCollector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FlowCollector f8844a;

    public v0(FlowCollector flowCollector) {
        this.f8844a = flowCollector;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        u0 u0Var;
        if (continuation instanceof u0) {
            u0Var = (u0) continuation;
            int i2 = u0Var.f8838b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                u0Var.f8838b = i2 - Integer.MIN_VALUE;
            } else {
                u0Var = new u0(this, continuation);
            }
        } else {
            u0Var = new u0(this, continuation);
        }
        Object obj2 = u0Var.f8837a;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = u0Var.f8838b;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj2);
            List list = (List) obj;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new a.c0((String) it.next()));
            }
            u0Var.f8839c = SpillingKt.nullOutSpilledVariable(obj);
            u0Var.f8841e = SpillingKt.nullOutSpilledVariable(u0Var);
            u0Var.f8842f = SpillingKt.nullOutSpilledVariable(obj);
            FlowCollector flowCollector = this.f8844a;
            u0Var.f8843g = SpillingKt.nullOutSpilledVariable(flowCollector);
            u0Var.f8838b = 1;
            if (flowCollector.emit(arrayList, u0Var) == coroutine_suspended) {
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
