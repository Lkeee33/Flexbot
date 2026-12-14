package b;

import com.iloq.sdk.plus.api.data.ShareableAccessData;
import d.C3279a;
import d.C3280b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: renamed from: b.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes22.dex */
public final class C1137w implements FlowCollector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FlowCollector f564a;

    public C1137w(FlowCollector flowCollector) {
        this.f564a = flowCollector;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        C1136v c1136v;
        if (continuation instanceof C1136v) {
            c1136v = (C1136v) continuation;
            int i2 = c1136v.f558b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c1136v.f558b = i2 - Integer.MIN_VALUE;
            } else {
                c1136v = new C1136v(this, continuation);
            }
        } else {
            c1136v = new C1136v(this, continuation);
        }
        Object obj2 = c1136v.f557a;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c1136v.f558b;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj2);
            ArrayList arrayList = new ArrayList();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                d.H h2 = (d.H) it.next();
                String str = h2.f7773a;
                ArrayList arrayList2 = h2.f7776d;
                int i4 = 10;
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                int size = arrayList2.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj3 = arrayList2.get(i5);
                    i5++;
                    C3279a c3279a = (C3279a) obj3;
                    String str2 = c3279a.f7778a;
                    ArrayList arrayList4 = c3279a.f7779b;
                    ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList4, i4));
                    int size2 = arrayList4.size();
                    for (int i6 = 0; i6 < size2; i6++) {
                        Object obj4 = arrayList4.get(i6);
                        C3280b c3280b = (C3280b) obj4;
                        arrayList5.add(new ShareableAccessData.AccessRightData(c3280b.f7780a, c3280b.f7781b, c3280b.f7782c));
                        it = it;
                        arrayList2 = arrayList2;
                    }
                    arrayList3.add(new ShareableAccessData(str, str2, arrayList5));
                    it = it;
                    i4 = 10;
                }
                CollectionsKt__MutableCollectionsKt.addAll(arrayList, arrayList3);
            }
            c1136v.f559c = SpillingKt.nullOutSpilledVariable(obj);
            c1136v.f561e = SpillingKt.nullOutSpilledVariable(c1136v);
            c1136v.f562f = SpillingKt.nullOutSpilledVariable(obj);
            FlowCollector flowCollector = this.f564a;
            c1136v.f563g = SpillingKt.nullOutSpilledVariable(flowCollector);
            c1136v.f558b = 1;
            if (flowCollector.emit(arrayList, c1136v) == coroutine_suspended) {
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
