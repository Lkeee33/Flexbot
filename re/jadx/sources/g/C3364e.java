package g;

import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: renamed from: g.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class C3364e implements FlowCollector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FlowCollector f8531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f8532b;

    public C3364e(FlowCollector flowCollector, String str) {
        this.f8531a = flowCollector;
        this.f8532b = str;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        d dVar;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i2 = dVar.f8525b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dVar.f8525b = i2 - Integer.MIN_VALUE;
            } else {
                dVar = new d(this, continuation);
            }
        } else {
            dVar = new d(this, continuation);
        }
        Object obj2 = dVar.f8524a;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = dVar.f8525b;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj2);
            ArrayList arrayList = new ArrayList();
            for (Object obj3 : (List) obj) {
                if (Intrinsics.areEqual(((d.H) obj3).f7775c, this.f8532b)) {
                    arrayList.add(obj3);
                }
            }
            dVar.f8526c = SpillingKt.nullOutSpilledVariable(obj);
            dVar.f8528e = SpillingKt.nullOutSpilledVariable(dVar);
            dVar.f8529f = SpillingKt.nullOutSpilledVariable(obj);
            FlowCollector flowCollector = this.f8531a;
            dVar.f8530g = SpillingKt.nullOutSpilledVariable(flowCollector);
            dVar.f8525b = 1;
            if (flowCollector.emit(arrayList, dVar) == coroutine_suspended) {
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
