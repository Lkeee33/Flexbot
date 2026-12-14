package e;

import a.C0744i;
import d.C3284f;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes19.dex */
public final class V implements FlowCollector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FlowCollector f7982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f7983b;

    public V(FlowCollector flowCollector, String str) {
        this.f7982a = flowCollector;
        this.f7983b = str;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        U u2;
        Object next;
        if (continuation instanceof U) {
            u2 = (U) continuation;
            int i2 = u2.f7975b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                u2.f7975b = i2 - Integer.MIN_VALUE;
            } else {
                u2 = new U(this, continuation);
            }
        } else {
            u2 = new U(this, continuation);
        }
        Object obj2 = u2.f7974a;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = u2.f7975b;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj2);
            Iterator it = ((List) obj).iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((C0744i) next).f261b, this.f7983b));
            C0744i c0744i = (C0744i) next;
            C3284f c3284fA = c0744i != null ? AbstractC3322l0.a(c0744i) : null;
            u2.f7976c = SpillingKt.nullOutSpilledVariable(obj);
            u2.f7978e = SpillingKt.nullOutSpilledVariable(u2);
            u2.f7979f = SpillingKt.nullOutSpilledVariable(obj);
            FlowCollector flowCollector = this.f7982a;
            u2.f7980g = SpillingKt.nullOutSpilledVariable(flowCollector);
            u2.f7975b = 1;
            if (flowCollector.emit(c3284fA, u2) == coroutine_suspended) {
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
