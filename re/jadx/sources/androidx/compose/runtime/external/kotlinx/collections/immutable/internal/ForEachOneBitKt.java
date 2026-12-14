package androidx.compose.runtime.external.kotlinx.collections.immutable.internal;

import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: ForEachOneBit.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a.\u0010\u0004\u001a\u00020\u0002*\u00020\u00002\u0018\u0010\u0003\u001a\u0014\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0080\b¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"", "Lkotlin/Function2;", "", ExtendedNewsfeedRow.BODY, "forEachOneBit", "(ILkotlin/jvm/functions/Function2;)V", "runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ForEachOneBitKt {
    public static final void forEachOneBit(int i2, Function2<? super Integer, ? super Integer, Unit> function2) {
        int i3 = 0;
        while (i2 != 0) {
            int iLowestOneBit = Integer.lowestOneBit(i2);
            function2.invoke(Integer.valueOf(iLowestOneBit), Integer.valueOf(i3));
            i3++;
            i2 ^= iLowestOneBit;
        }
    }
}
