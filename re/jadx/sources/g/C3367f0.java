package g;

import d.D;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: renamed from: g.f0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class C3367f0 implements FlowCollector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FlowCollector f8542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f8543b;

    public C3367f0(FlowCollector flowCollector, String str) {
        this.f8542a = flowCollector;
        this.f8543b = str;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        C3365e0 c3365e0;
        boolean z2;
        if (continuation instanceof C3365e0) {
            c3365e0 = (C3365e0) continuation;
            int i2 = c3365e0.f8534b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c3365e0.f8534b = i2 - Integer.MIN_VALUE;
            } else {
                c3365e0 = new C3365e0(this, continuation);
            }
        } else {
            c3365e0 = new C3365e0(this, continuation);
        }
        Object obj2 = c3365e0.f8533a;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c3365e0.f8534b;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj2);
            List list = (List) obj;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                loop0: while (true) {
                    if (!it.hasNext()) {
                        z2 = false;
                        break;
                    }
                    ArrayList arrayList = ((D) it.next()).f7750h;
                    if (!arrayList.isEmpty()) {
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            if (Intrinsics.areEqual((String) it2.next(), this.f8543b)) {
                                z2 = true;
                                break loop0;
                            }
                        }
                    }
                }
            } else {
                z2 = false;
                break;
            }
            Boolean boolBoxBoolean = Boxing.boxBoolean(z2);
            c3365e0.f8535c = SpillingKt.nullOutSpilledVariable(obj);
            c3365e0.f8537e = SpillingKt.nullOutSpilledVariable(c3365e0);
            c3365e0.f8538f = SpillingKt.nullOutSpilledVariable(obj);
            FlowCollector flowCollector = this.f8542a;
            c3365e0.f8539g = SpillingKt.nullOutSpilledVariable(flowCollector);
            c3365e0.f8534b = 1;
            if (flowCollector.emit(boolBoxBoolean, c3365e0) == coroutine_suspended) {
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
