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
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: renamed from: e.q0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class C3336q0 implements FlowCollector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g.V f8212a;

    public C3336q0(g.V v2) {
        this.f8212a = v2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        C3333p0 c3333p0;
        if (continuation instanceof C3333p0) {
            c3333p0 = (C3333p0) continuation;
            int i2 = c3333p0.f8200b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c3333p0.f8200b = i2 - Integer.MIN_VALUE;
            } else {
                c3333p0 = new C3333p0(this, continuation);
            }
        } else {
            c3333p0 = new C3333p0(this, continuation);
        }
        Object obj2 = c3333p0.f8199a;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c3333p0.f8200b;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj2);
            List list = (List) obj;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(AbstractC3354x0.a((a.A) it.next()));
            }
            c3333p0.f8201c = SpillingKt.nullOutSpilledVariable(obj);
            c3333p0.f8203e = SpillingKt.nullOutSpilledVariable(c3333p0);
            c3333p0.f8204f = SpillingKt.nullOutSpilledVariable(obj);
            g.V v2 = this.f8212a;
            c3333p0.f8205g = SpillingKt.nullOutSpilledVariable(v2);
            c3333p0.f8200b = 1;
            if (v2.emit(arrayList, c3333p0) == coroutine_suspended) {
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
