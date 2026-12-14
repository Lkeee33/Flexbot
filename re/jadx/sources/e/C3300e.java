package e;

import d.C3279a;
import d.C3280b;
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

/* JADX INFO: renamed from: e.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class C3300e implements FlowCollector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FlowCollector f8073a;

    public C3300e(FlowCollector flowCollector) {
        this.f8073a = flowCollector;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        C3297d c3297d;
        if (continuation instanceof C3297d) {
            c3297d = (C3297d) continuation;
            int i2 = c3297d.f8062b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c3297d.f8062b = i2 - Integer.MIN_VALUE;
            } else {
                c3297d = new C3297d(this, continuation);
            }
        } else {
            c3297d = new C3297d(this, continuation);
        }
        Object obj2 = c3297d.f8061a;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c3297d.f8062b;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj2);
            List list = (List) obj;
            int i4 = 10;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                a.Z z2 = (a.Z) it.next();
                String str = z2.f234a;
                String str2 = z2.f235b;
                String str3 = z2.f236c;
                List<i.d0> list2 = z2.f237d;
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, i4));
                for (i.d0 d0Var : list2) {
                    String str4 = d0Var.f8790a;
                    List<i.j0> list3 = d0Var.f8791b;
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, i4));
                    for (i.j0 j0Var : list3) {
                        arrayList3.add(new C3280b(j0Var.f8814a, j0Var.f8815b, j0Var.f8816c));
                        it = it;
                    }
                    arrayList2.add(new C3279a(str4, arrayList3));
                    it = it;
                    i4 = 10;
                }
                arrayList.add(new d.H(str, str2, str3, arrayList2));
                it = it;
                i4 = 10;
            }
            c3297d.f8063c = SpillingKt.nullOutSpilledVariable(obj);
            c3297d.f8065e = SpillingKt.nullOutSpilledVariable(c3297d);
            c3297d.f8066f = SpillingKt.nullOutSpilledVariable(obj);
            FlowCollector flowCollector = this.f8073a;
            c3297d.f8067g = SpillingKt.nullOutSpilledVariable(flowCollector);
            c3297d.f8062b = 1;
            if (flowCollector.emit(arrayList, c3297d) == coroutine_suspended) {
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
