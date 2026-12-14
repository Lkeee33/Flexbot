package g;

import d.C3287i;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes19.dex */
public final class V implements FlowCollector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ T f8469a;

    public V(T t2) {
        this.f8469a = t2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        U u2;
        if (continuation instanceof U) {
            u2 = (U) continuation;
            int i2 = u2.f8458b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                u2.f8458b = i2 - Integer.MIN_VALUE;
            } else {
                u2 = new U(this, continuation);
            }
        } else {
            u2 = new U(this, continuation);
        }
        Object obj2 = u2.f8457a;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = u2.f8458b;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj2);
            ArrayList arrayList = new ArrayList();
            for (Object obj3 : (List) obj) {
                if (obj3 instanceof C3287i) {
                    arrayList.add(obj3);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj4 = arrayList.get(i4);
                i4++;
                arrayList2.add(((C3287i) obj4).f7797a);
            }
            u2.f8459c = SpillingKt.nullOutSpilledVariable(obj);
            u2.f8461e = SpillingKt.nullOutSpilledVariable(u2);
            u2.f8462f = SpillingKt.nullOutSpilledVariable(obj);
            T t2 = this.f8469a;
            u2.f8463g = SpillingKt.nullOutSpilledVariable(t2);
            u2.f8458b = 1;
            if (t2.emit(arrayList2, u2) == coroutine_suspended) {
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
