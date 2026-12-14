package androidx.compose.ui.spatial;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.geometry.InlineClassHelperKt;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import com.amazon.rabbit.android.amxl.onroad.util.weight.WeightUnit;
import com.facebook.react.devsupport.StackTraceHelper;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: RectList.kt */
/* JADX INFO: loaded from: classes13.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0016\n\u0002\b\r\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003Jg\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012JU\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ5\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u001b\u0010\u001cJ%\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u001f\u0010 J5\u0010!\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b!\u0010\"J=\u0010#\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b#\u0010$J%\u0010(\u001a\u00020\u00102\u0006\u0010%\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u0004¢\u0006\u0004\b(\u0010)J\u0015\u0010*\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b*\u0010+J;\u0010.\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042$\u0010-\u001a \u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00100,¢\u0006\u0004\b.\u0010/J/\u00102\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0018\u0010-\u001a\u0014\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\u001000¢\u0006\u0004\b2\u00103J\u0015\u00104\u001a\u0002012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b4\u00105J\u0018\u00106\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b6\u0010\u001aJ\u0015\u00107\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b7\u00108J\u0015\u00109\u001a\u0002012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b9\u00105JD\u0010;\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00100:H\u0086\b¢\u0006\u0004\b;\u0010<JD\u0010=\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00100:H\u0086\b¢\u0006\u0004\b=\u0010<JD\u0010>\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00100:H\u0086\b¢\u0006\u0004\b>\u0010<J<\u0010@\u001a\u00020\u00102*\u0010-\u001a&\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00100?H\u0086\b¢\u0006\u0004\b@\u0010AJ4\u0010;\u001a\u00020\u00102\u0006\u0010B\u001a\u00020\u00042\u0006\u0010C\u001a\u00020\u00042\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00100:H\u0086\b¢\u0006\u0004\b;\u0010DJD\u0010F\u001a\u00020\u00102\u0006\u0010E\u001a\u00020\u00042*\u0010-\u001a&\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00100?H\u0086\b¢\u0006\u0004\bF\u0010GJ7\u0010L\u001a\u00020I2\u0006\u0010H\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0000¢\u0006\u0004\bJ\u0010KJr\u0010O\u001a\u00020\u00102\u0006\u0010H\u001a\u00020\u00042\u0006\u0010M\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u000420\u0010-\u001a,\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00100NH\u0086\b¢\u0006\u0004\bO\u0010PJ8\u0010Q\u001a\u00020\u00042\u0006\u0010H\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0086\b¢\u0006\u0004\bQ\u0010RJ\r\u0010S\u001a\u00020\u0010¢\u0006\u0004\bS\u0010\u0003J\r\u0010T\u001a\u00020\u0010¢\u0006\u0004\bT\u0010\u0003J0\u0010V\u001a\u00020\u00102\u001e\u0010-\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\u00100UH\u0086\b¢\u0006\u0004\bV\u0010WJ\r\u0010Y\u001a\u00020X¢\u0006\u0004\bY\u0010ZJ\u0010\u0010[\u001a\u00020\u0004H\u0082\b¢\u0006\u0004\b[\u0010\\J'\u0010a\u001a\u00020\u00102\u0006\u0010]\u001a\u00020\u00042\u0006\u0010^\u001a\u00020\u00042\u0006\u0010`\u001a\u00020_H\u0002¢\u0006\u0004\ba\u0010bJ'\u0010(\u001a\u00020\u00102\u0006\u0010c\u001a\u0002012\u0006\u0010&\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u0004H\u0002¢\u0006\u0004\b(\u0010dR\u0016\u0010e\u001a\u00020_8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0016\u0010g\u001a\u00020_8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\bg\u0010fR\u0016\u0010h\u001a\u00020\u00048\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0011\u0010k\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\bj\u0010\\¨\u0006l"}, d2 = {"Landroidx/compose/ui/spatial/RectList;", "", "<init>", "()V", "", "value", "l", WeightUnit.TONS, "r", "b", "parentId", "", "focusable", "gesturable", "hasCallbacks", "parentIndexInRectList", "", "insert", "(IIIIIIZZZI)V", "offsetFromParentX", "offsetFromParentY", "width", "height", "insertBasedOnParentOffset", "(IIIIIIZZZ)V", "remove", "(I)Z", "update", "(IIIII)Z", "updateFlagsFor", "(IZZ)Z", "updateHasCallbacks", "(IZ)Z", "move", "(IIIII)V", "moveBasedOnParentOffset", "(IIIIII)V", "id", "deltaX", "deltaY", "updateSubhierarchy", "(III)V", "markUpdated", "(I)V", "Lkotlin/Function4;", "block", "withRect", "(ILkotlin/jvm/functions/Function4;)Z", "Lkotlin/Function2;", "", "withTopLeftBottomRight", "(ILkotlin/jvm/functions/Function2;)Z", "getTopLeft", "(I)J", "contains", "indexOf", "(I)I", "metaFor", "Lkotlin/Function1;", "forEachIntersection", "(IIIILkotlin/jvm/functions/Function1;)V", "forEachGesturableIntersection", "forEachFocusableIntersection", "Lkotlin/Function5;", "forEachRect", "(Lkotlin/jvm/functions/Function5;)V", "x", "y", "(IILkotlin/jvm/functions/Function1;)V", "index", "forEachIntersectingRectWithValueAt", "(ILkotlin/jvm/functions/Function5;)V", "searchAxis", "", "neighborsScoredByDistance$ui", "(IIIII)[I", "neighborsScoredByDistance", "k", "Lkotlin/Function6;", "findKNearestNeighbors", "(IIIIIILkotlin/jvm/functions/Function6;)V", "findNearestNeighbor", "(IIIII)I", "defragment", "clearUpdated", "Lkotlin/Function3;", "forEachUpdatedRect", "(Lkotlin/jvm/functions/Function3;)V", "", "debugString", "()Ljava/lang/String;", "allocateItemsIndex", "()I", "actualSize", "currentSize", "", "currentItems", "resizeStorage", "(II[J)V", "stackMeta", "(JII)V", "items", "[J", StackTraceHelper.STACK_KEY, "itemsSize", "I", "getSize", MetricsConfigurationConstants.SIZE_KEY, "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RectList {
    public static final int $stable = 8;
    public int itemsSize;
    public long[] items = new long[192];
    public long[] stack = new long[192];

    private final int allocateItemsIndex() {
        long[] jArr = this.items;
        int i2 = this.itemsSize;
        int i3 = i2 + 3;
        this.itemsSize = i3;
        int length = jArr.length;
        if (length <= i3) {
            resizeStorage(length, i2, jArr);
        }
        return i2;
    }

    public static /* synthetic */ void insert$default(RectList rectList, int i2, int i3, int i4, int i5, int i6, int i7, boolean z2, boolean z3, boolean z4, int i8, int i9, Object obj) {
        if ((i9 & 32) != 0) {
            i7 = -1;
        }
        if ((i9 & 64) != 0) {
            z2 = false;
        }
        if ((i9 & 128) != 0) {
            z3 = false;
        }
        if ((i9 & 256) != 0) {
            z4 = false;
        }
        if ((i9 & 512) != 0) {
            i8 = -1;
        }
        rectList.insert(i2, i3, i4, i5, i6, i7, z2, z3, z4, i8);
    }

    private final void resizeStorage(int actualSize, int currentSize, long[] currentItems) {
        int iMax = Math.max(actualSize * 2, currentSize + 3);
        long[] jArrCopyOf = Arrays.copyOf(currentItems, iMax);
        Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
        this.items = jArrCopyOf;
        long[] jArrCopyOf2 = Arrays.copyOf(this.stack, iMax);
        Intrinsics.checkNotNullExpressionValue(jArrCopyOf2, "copyOf(...)");
        this.stack = jArrCopyOf2;
    }

    private final void updateSubhierarchy(long stackMeta, int deltaX, int deltaY) {
        int i2;
        char c2;
        char c3;
        long[] jArr = this.items;
        long[] jArr2 = this.stack;
        getSize();
        jArr2[0] = stackMeta;
        int i3 = 1;
        while (i3 > 0) {
            i3--;
            long j2 = jArr2[i3];
            int i4 = 33554431;
            int i5 = ((int) j2) & 33554431;
            char c4 = 25;
            int i6 = ((int) (j2 >> 25)) & 33554431;
            char c5 = '2';
            int i7 = ((int) (j2 >> 50)) & 1023;
            int i8 = i7 == 1023 ? this.itemsSize : (i7 * 3) + i6;
            if (i6 < 0) {
                return;
            }
            while (i6 < jArr.length - 2 && i6 < i8) {
                int i9 = i6 + 2;
                long j3 = jArr[i9];
                if ((((int) (j3 >> c4)) & i4) == i5) {
                    long j4 = jArr[i6];
                    int i10 = i6 + 1;
                    i2 = i4;
                    c2 = c4;
                    long j5 = jArr[i10];
                    c3 = c5;
                    jArr[i6] = (((long) (((int) j4) + deltaY)) & 4294967295L) | (((long) (((int) (j4 >> 32)) + deltaX)) << 32);
                    jArr[i10] = (((long) (((int) j5) + deltaY)) & 4294967295L) | (((long) (((int) (j5 >> 32)) + deltaX)) << 32);
                    jArr[i9] = (((j3 >> 63) & 1) << 60) | j3;
                    if ((((int) (j3 >> c3)) & 1023) > 0) {
                        jArr2[i3] = (RectListKt.getEverythingButParentId() & j3) | (((long) ((i6 + 3) & i2)) << c2);
                        i3++;
                    }
                } else {
                    i2 = i4;
                    c2 = c4;
                    c3 = c5;
                }
                i6 += 3;
                i4 = i2;
                c4 = c2;
                c5 = c3;
            }
        }
    }

    public final void clearUpdated() {
        long[] jArr = this.items;
        int i2 = this.itemsSize;
        for (int i3 = 0; i3 < jArr.length - 2 && i3 < i2; i3 += 3) {
            int i4 = i3 + 2;
            jArr[i4] = jArr[i4] & (-1152921504606846977L);
        }
    }

    public final boolean contains(int value) {
        int i2 = value & 33554431;
        long[] jArr = this.items;
        int i3 = this.itemsSize;
        for (int i4 = 0; i4 < jArr.length - 2 && i4 < i3; i4 += 3) {
            if ((((int) jArr[i4 + 2]) & 33554431) == i2) {
                return true;
            }
        }
        return false;
    }

    public final String debugString() {
        StringBuilder sb = new StringBuilder();
        long[] jArr = this.items;
        int i2 = this.itemsSize;
        for (int i3 = 0; i3 < jArr.length - 2 && i3 < i2; i3 += 3) {
            long j2 = jArr[i3];
            long j3 = jArr[i3 + 1];
            long j4 = jArr[i3 + 2];
            StringBuilder sb2 = new StringBuilder("id=");
            sb2.append(((int) j4) & 33554431);
            sb2.append(", rect=[");
            sb2.append((int) (j2 >> 32));
            sb2.append(AbstractJsonLexerKt.COMMA);
            sb2.append((int) j2);
            sb2.append(AbstractJsonLexerKt.COMMA);
            sb2.append((int) (j3 >> 32));
            sb2.append(AbstractJsonLexerKt.COMMA);
            MetricSchema$$ExternalSyntheticOutline1.m((int) j3, 33554431 & ((int) (j4 >> 25)), "], parent=", ", lastChildOffset=", sb2);
            MetricSchema$$ExternalSyntheticOutline1.m(((int) (j4 >> 50)) & 1023, ((int) (j4 >> 60)) & 1, ", updated=", ", focusable=", sb2);
            sb2.append(((int) (j4 >> 61)) & 1);
            sb2.append(", gesturable=");
            sb2.append(((int) (j4 >> 62)) & 1);
            sb.append(sb2.toString());
            sb.append('\n');
        }
        return sb.toString();
    }

    public final void defragment() {
        long[] jArr = this.items;
        int i2 = this.itemsSize;
        long[] jArr2 = this.stack;
        int i3 = 0;
        for (int i4 = 0; i4 < jArr.length - 2 && i3 < jArr2.length - 2 && i4 < i2; i4 += 3) {
            int i5 = i4 + 2;
            if (jArr[i5] != RectListKt.getTombStone()) {
                jArr2[i3] = jArr[i4];
                jArr2[i3 + 1] = jArr[i4 + 1];
                jArr2[i3 + 2] = jArr[i5];
                i3 += 3;
            }
        }
        this.itemsSize = i3;
        this.items = jArr2;
        this.stack = jArr;
    }

    public final void findKNearestNeighbors(int searchAxis, int k2, int l2, int t2, int r2, int b2, Function6<? super Integer, ? super Integer, ? super Integer, ? super Integer, ? super Integer, ? super Integer, Unit> block) {
        int[] iArrNeighborsScoredByDistance$ui = neighborsScoredByDistance$ui(searchAxis, l2, t2, r2, b2);
        long[] jArr = this.items;
        int i2 = 1;
        int i3 = 0;
        int i4 = 0;
        while (i3 <= k2) {
            int iMin = Integer.MAX_VALUE;
            int i5 = 0;
            while (i5 < iArrNeighborsScoredByDistance$ui.length) {
                int i6 = iArrNeighborsScoredByDistance$ui[i5];
                if (i6 > i2) {
                    iMin = Math.min(iMin, i6);
                }
                if (i6 == i2) {
                    int i7 = i5 * 3;
                    long j2 = jArr[i7];
                    long j3 = jArr[i7 + 1];
                    block.invoke(Integer.valueOf(i6), Integer.valueOf(((int) jArr[i7 + 2]) & 33554431), Integer.valueOf((int) (j2 >> 32)), Integer.valueOf((int) j2), Integer.valueOf((int) (j3 >> 32)), Integer.valueOf((int) j3));
                    i4++;
                    if (i4 == k2) {
                        return;
                    }
                }
                i5++;
                i2 = i2;
            }
            i3++;
            i2 = iMin;
        }
    }

    public final int findNearestNeighbor(int searchAxis, int l2, int t2, int r2, int b2) {
        long[] jArr = this.items;
        int i2 = this.itemsSize;
        int i3 = Integer.MAX_VALUE;
        int i4 = -1;
        for (int i5 = 0; i5 < jArr.length - 2 && i5 < i2; i5 += 3) {
            long j2 = jArr[i5];
            int i6 = i5 + 1;
            long j3 = jArr[i6];
            int iDistanceScore = RectListKt.distanceScore(searchAxis, l2, t2, r2, b2, (int) (j2 >> 32), (int) j2, (int) (j3 >> 32), (int) j3);
            boolean z2 = (iDistanceScore < i3) & (iDistanceScore > 0);
            if (z2) {
                i3 = iDistanceScore;
            }
            if (z2) {
                i4 = i6;
            }
        }
        if (i4 < 0 || i4 >= jArr.length) {
            return -1;
        }
        return ((int) jArr[i4]) & 33554431;
    }

    public final void forEachFocusableIntersection(int l2, int t2, int r2, int b2, Function1<? super Integer, Unit> block) {
        long j2 = (((long) l2) << 32) | (((long) t2) & 4294967295L);
        long j3 = (((long) r2) << 32) | (((long) b2) & 4294967295L);
        long[] jArr = this.items;
        int i2 = this.itemsSize;
        for (int i3 = 0; i3 < jArr.length - 2 && i3 < i2; i3 += 3) {
            long j4 = jArr[i3 + 2];
            if ((((int) (j4 >> 61)) & 1) != 0) {
                if (((((j3 - jArr[i3]) - InlineClassHelperKt.Uint64Low32) | ((jArr[i3 + 1] - j2) - InlineClassHelperKt.Uint64Low32)) & (-9223372034707292160L)) == 0) {
                    block.invoke(Integer.valueOf(((int) j4) & 33554431));
                }
            }
        }
    }

    public final void forEachGesturableIntersection(int l2, int t2, int r2, int b2, Function1<? super Integer, Unit> block) {
        long j2 = (((long) l2) << 32) | (((long) t2) & 4294967295L);
        long j3 = (((long) r2) << 32) | (((long) b2) & 4294967295L);
        long[] jArr = this.items;
        int i2 = this.itemsSize;
        for (int i3 = 0; i3 < jArr.length - 2 && i3 < i2; i3 += 3) {
            long j4 = jArr[i3 + 2];
            if ((((int) (j4 >> 62)) & 1) != 0) {
                if (((((j3 - jArr[i3]) - InlineClassHelperKt.Uint64Low32) | ((jArr[i3 + 1] - j2) - InlineClassHelperKt.Uint64Low32)) & (-9223372034707292160L)) == 0) {
                    block.invoke(Integer.valueOf(((int) j4) & 33554431));
                }
            }
        }
    }

    public final void forEachIntersectingRectWithValueAt(int index, Function5<? super Integer, ? super Integer, ? super Integer, ? super Integer, ? super Integer, Unit> block) {
        long[] jArr = this.items;
        int i2 = this.itemsSize;
        long j2 = jArr[index];
        long j3 = jArr[index + 1];
        for (int i3 = 0; i3 < jArr.length - 2 && i3 < i2; i3 += 3) {
            if (i3 != index) {
                long j4 = jArr[i3];
                long j5 = jArr[i3 + 1];
                if (((((j3 - j4) - InlineClassHelperKt.Uint64Low32) | ((j5 - j2) - InlineClassHelperKt.Uint64Low32)) & (-9223372034707292160L)) == 0) {
                    block.invoke(Integer.valueOf((int) (j4 >> 32)), Integer.valueOf((int) j4), Integer.valueOf((int) (j5 >> 32)), Integer.valueOf((int) j5), Integer.valueOf(((int) jArr[i3 + 2]) & 33554431));
                }
            }
        }
    }

    public final void forEachIntersection(int l2, int t2, int r2, int b2, Function1<? super Integer, Unit> block) {
        long j2 = (((long) l2) << 32) | (((long) t2) & 4294967295L);
        long j3 = (((long) r2) << 32) | (((long) b2) & 4294967295L);
        long[] jArr = this.items;
        int i2 = this.itemsSize;
        for (int i3 = 0; i3 < jArr.length - 2 && i3 < i2; i3 += 3) {
            if (((((j3 - jArr[i3]) - InlineClassHelperKt.Uint64Low32) | ((jArr[i3 + 1] - j2) - InlineClassHelperKt.Uint64Low32)) & (-9223372034707292160L)) == 0) {
                block.invoke(Integer.valueOf(((int) jArr[i3 + 2]) & 33554431));
            }
        }
    }

    public final void forEachIntersection(int x2, int y2, Function1<? super Integer, Unit> block) {
        long j2 = (((long) y2) & 4294967295L) | (((long) x2) << 32);
        long[] jArr = this.items;
        int i2 = this.itemsSize;
        for (int i3 = 0; i3 < jArr.length - 2 && i3 < i2; i3 += 3) {
            if (((((j2 - jArr[i3]) - InlineClassHelperKt.Uint64Low32) | ((jArr[i3 + 1] - j2) - InlineClassHelperKt.Uint64Low32)) & (-9223372034707292160L)) == 0) {
                block.invoke(Integer.valueOf(((int) jArr[i3 + 2]) & 33554431));
            }
        }
    }

    public final void forEachRect(Function5<? super Integer, ? super Integer, ? super Integer, ? super Integer, ? super Integer, Unit> block) {
        long[] jArr = this.items;
        int i2 = this.itemsSize;
        for (int i3 = 0; i3 < jArr.length - 2 && i3 < i2; i3 += 3) {
            long j2 = jArr[i3];
            long j3 = jArr[i3 + 1];
            block.invoke(Integer.valueOf(((int) jArr[i3 + 2]) & 33554431), Integer.valueOf((int) (j2 >> 32)), Integer.valueOf((int) j2), Integer.valueOf((int) (j3 >> 32)), Integer.valueOf((int) j3));
        }
    }

    public final void forEachUpdatedRect(Function3<? super Integer, ? super Long, ? super Long, Unit> block) {
        long[] jArr = this.items;
        int i2 = this.itemsSize;
        for (int i3 = 0; i3 < jArr.length - 2 && i3 < i2; i3 += 3) {
            long j2 = jArr[i3 + 2];
            if ((((int) (j2 >> 60)) & 1) != 0) {
                block.invoke(Integer.valueOf(((int) j2) & 33554431), Long.valueOf(jArr[i3]), Long.valueOf(jArr[i3 + 1]));
            }
        }
    }

    public final int getSize() {
        return this.itemsSize / 3;
    }

    public final long getTopLeft(int value) {
        int i2 = value & 33554431;
        long[] jArr = this.items;
        int i3 = this.itemsSize;
        for (int i4 = 0; i4 < jArr.length - 2 && i4 < i3; i4 += 3) {
            if ((((int) jArr[i4 + 2]) & 33554431) == i2) {
                return jArr[i4];
            }
        }
        return Long.MAX_VALUE;
    }

    public final int indexOf(int value) {
        int i2 = value & 33554431;
        long[] jArr = this.items;
        int i3 = this.itemsSize;
        for (int i4 = 0; i4 < jArr.length - 2 && i4 < i3; i4 += 3) {
            if ((((int) jArr[i4 + 2]) & 33554431) == i2) {
                return i4;
            }
        }
        return -1;
    }

    public final void insert(int value, int l2, int t2, int r2, int b2, int parentId, boolean focusable, boolean gesturable, boolean hasCallbacks, int parentIndexInRectList) {
        long[] jArr = this.items;
        int i2 = this.itemsSize;
        int i3 = i2 + 3;
        this.itemsSize = i3;
        int length = jArr.length;
        if (length <= i3) {
            resizeStorage(length, i2, jArr);
        }
        long[] jArr2 = this.items;
        jArr2[i2] = (((long) l2) << 32) | (((long) t2) & 4294967295L);
        jArr2[i2 + 1] = (((long) r2) << 32) | (((long) b2) & 4294967295L);
        int i4 = parentId & 33554431;
        jArr2[i2 + 2] = ((hasCallbacks ? 1L : 0L) << 63) | ((gesturable ? 1L : 0L) << 62) | ((focusable ? 1L : 0L) << 61) | (((long) 1) << 60) | (((long) Math.min(0, 1023)) << 50) | (((long) i4) << 25) | ((long) (value & 33554431));
        if (parentId < 0) {
            return;
        }
        for (int i5 = parentIndexInRectList != -1 ? parentIndexInRectList : i2 - 3; i5 >= 0; i5 -= 3) {
            int i6 = i5 + 2;
            long j2 = jArr2[i6];
            if ((((int) j2) & 33554431) == i4) {
                jArr2[i6] = (((long) Math.min((i2 - i5) / 3, 1023)) << 50) | (j2 & RectListKt.getEverythingButLastChildOffset());
                return;
            }
        }
    }

    public final void insertBasedOnParentOffset(int value, int parentId, int offsetFromParentX, int offsetFromParentY, int width, int height, boolean focusable, boolean gesturable, boolean hasCallbacks) {
        int i2 = value & 33554431;
        long[] jArr = this.items;
        for (int i3 = this.itemsSize - 3; i3 >= 0; i3 -= 3) {
            if ((((int) jArr[i3 + 2]) & 33554431) == parentId) {
                long j2 = jArr[i3];
                int i4 = ((int) (j2 >> 32)) + offsetFromParentX;
                int i5 = ((int) j2) + offsetFromParentY;
                insert(i2, i4, i5, i4 + width, i5 + height, parentId, focusable, gesturable, hasCallbacks, i3);
                return;
            }
        }
    }

    public final void markUpdated(int value) {
        int i2 = value & 33554431;
        long[] jArr = this.items;
        int i3 = this.itemsSize;
        for (int i4 = 0; i4 < jArr.length - 2 && i4 < i3; i4 += 3) {
            int i5 = i4 + 2;
            long j2 = jArr[i5];
            if ((((int) j2) & 33554431) == i2) {
                jArr[i5] = (((j2 >> 63) & 1) << 60) | j2;
                return;
            }
        }
    }

    public final long metaFor(int value) {
        int i2 = value & 33554431;
        long[] jArr = this.items;
        int i3 = this.itemsSize;
        for (int i4 = 0; i4 < jArr.length - 2 && i4 < i3; i4 += 3) {
            long j2 = jArr[i4 + 2];
            if ((((int) j2) & 33554431) == i2) {
                return j2;
            }
        }
        return RectListKt.getTombStone();
    }

    public final void move(int value, int l2, int t2, int r2, int b2) {
        int i2 = value & 33554431;
        long[] jArr = this.items;
        int i3 = this.itemsSize;
        for (int i4 = 0; i4 < jArr.length - 2 && i4 < i3; i4 += 3) {
            int i5 = i4 + 2;
            long j2 = jArr[i5];
            if ((((int) j2) & 33554431) == i2) {
                long j3 = jArr[i4];
                jArr[i4] = (((long) t2) & 4294967295L) | (((long) l2) << 32);
                int i6 = i4;
                jArr[i4 + 1] = (((long) b2) & 4294967295L) | (((long) r2) << 32);
                jArr[i5] = (((j2 >> 63) & 1) << 60) | j2;
                int i7 = l2 - ((int) (j3 >> 32));
                int i8 = t2 - ((int) j3);
                if ((i7 != 0) || (i8 != 0)) {
                    updateSubhierarchy((RectListKt.getEverythingButParentId() & j2) | (((long) ((i6 + 3) & 33554431)) << 25), i7, i8);
                    return;
                }
                return;
            }
        }
    }

    public final void moveBasedOnParentOffset(int value, int parentId, int offsetFromParentX, int offsetFromParentY, int width, int height) {
        int i2 = 33554431;
        int i3 = value & 33554431;
        int i4 = this.itemsSize;
        int i5 = 0;
        for (long[] jArr = this.items; i5 < jArr.length - 2 && i5 < i4; jArr = jArr) {
            if ((((int) jArr[i5 + 2]) & i2) == parentId) {
                long j2 = jArr[i5];
                int i6 = ((int) (j2 >> 32)) + offsetFromParentX;
                int i7 = ((int) j2) + offsetFromParentY;
                int i8 = i6 + width;
                int i9 = i7 + height;
                while (true) {
                    i5 += 3;
                    if (i5 >= jArr.length - 2 || i5 >= i4) {
                        break;
                    }
                    int i10 = i5 + 2;
                    long j3 = jArr[i10];
                    if ((((int) j3) & i2) == i3) {
                        int i11 = i2;
                        long j4 = jArr[i5];
                        int i12 = i6 - ((int) (j4 >> 32));
                        int i13 = i7 - ((int) j4);
                        long[] jArr2 = jArr;
                        jArr2[i5] = (((long) i7) & 4294967295L) | (((long) i6) << 32);
                        jArr2[i5 + 1] = (((long) i8) << 32) | (((long) i9) & 4294967295L);
                        jArr2[i10] = (((j3 >> 63) & 1) << 60) | j3;
                        if (i12 == 0 && i13 == 0) {
                            return;
                        }
                        updateSubhierarchy((RectListKt.getEverythingButParentId() & j3) | (((long) ((i5 + 3) & i11)) << 25), i12, i13);
                        return;
                    }
                }
            }
            i5 += 3;
            i2 = i2;
        }
    }

    public final int[] neighborsScoredByDistance$ui(int searchAxis, int l2, int t2, int r2, int b2) {
        long[] jArr = this.items;
        int i2 = this.itemsSize / 3;
        int[] iArr = new int[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = i3 * 3;
            if (i4 < 0 || i4 >= jArr.length - 1) {
                break;
            }
            long j2 = jArr[i4];
            long j3 = jArr[i4 + 1];
            iArr[i3] = RectListKt.distanceScore(searchAxis, l2, t2, r2, b2, (int) (j2 >> 32), (int) j2, (int) (j3 >> 32), (int) j3);
        }
        return iArr;
    }

    public final boolean remove(int value) {
        int i2 = value & 33554431;
        long[] jArr = this.items;
        int i3 = this.itemsSize;
        for (int i4 = 0; i4 < jArr.length - 2 && i4 < i3; i4 += 3) {
            int i5 = i4 + 2;
            if ((((int) jArr[i5]) & 33554431) == i2) {
                jArr[i4] = -1;
                jArr[i4 + 1] = -1;
                jArr[i5] = RectListKt.getTombStone();
                return true;
            }
        }
        return false;
    }

    public final boolean update(int value, int l2, int t2, int r2, int b2) {
        int i2 = value & 33554431;
        long[] jArr = this.items;
        int i3 = this.itemsSize;
        for (int i4 = 0; i4 < jArr.length - 2 && i4 < i3; i4 += 3) {
            int i5 = i4 + 2;
            long j2 = jArr[i5];
            if ((((int) j2) & 33554431) == i2) {
                jArr[i4] = (((long) l2) << 32) | (((long) t2) & 4294967295L);
                jArr[i4 + 1] = (((long) r2) << 32) | (4294967295L & ((long) b2));
                jArr[i5] = (((j2 >> 63) & 1) << 60) | j2;
                return true;
            }
        }
        return false;
    }

    public final boolean updateFlagsFor(int value, boolean focusable, boolean gesturable) {
        int i2 = value & 33554431;
        long[] jArr = this.items;
        int i3 = this.itemsSize;
        for (int i4 = 0; i4 < jArr.length - 2 && i4 < i3; i4 += 3) {
            int i5 = i4 + 2;
            long j2 = jArr[i5];
            if ((((int) j2) & 33554431) == i2) {
                jArr[i5] = ((-6917529027641081857L) & j2) | ((focusable ? 1L : 0L) * LockFreeTaskQueueCore.CLOSED_MASK) | ((gesturable ? 1L : 0L) * 4611686018427387904L);
                return true;
            }
        }
        return false;
    }

    public final boolean updateHasCallbacks(int value, boolean hasCallbacks) {
        int i2 = value & 33554431;
        long[] jArr = this.items;
        int i3 = this.itemsSize;
        for (int i4 = 0; i4 < jArr.length - 2 && i4 < i3; i4 += 3) {
            int i5 = i4 + 2;
            long j2 = jArr[i5];
            if ((((int) j2) & 33554431) == i2) {
                jArr[i5] = (8070450532247928831L & j2) | ((hasCallbacks ? 1L : 0L) * LockFreeTaskQueueCore.FROZEN_MASK) | ((hasCallbacks ? 1L : 0L) * Long.MIN_VALUE);
                return true;
            }
        }
        return false;
    }

    public final void updateSubhierarchy(int id, int deltaX, int deltaY) {
        updateSubhierarchy((((long) Math.min(this.itemsSize / 3, 1023)) << 50) | (((long) 0) << 25) | ((long) (id & 33554431)), deltaX, deltaY);
    }

    public final boolean withRect(int value, Function4<? super Integer, ? super Integer, ? super Integer, ? super Integer, Unit> block) {
        int i2 = value & 33554431;
        long[] jArr = this.items;
        int i3 = this.itemsSize;
        for (int i4 = 0; i4 < jArr.length - 2 && i4 < i3; i4 += 3) {
            if ((((int) jArr[i4 + 2]) & 33554431) == i2) {
                long j2 = jArr[i4];
                long j3 = jArr[i4 + 1];
                block.invoke(Integer.valueOf((int) (j2 >> 32)), Integer.valueOf((int) j2), Integer.valueOf((int) (j3 >> 32)), Integer.valueOf((int) j3));
                return true;
            }
        }
        return false;
    }

    public final boolean withTopLeftBottomRight(int value, Function2<? super Long, ? super Long, Unit> block) {
        int i2 = value & 33554431;
        long[] jArr = this.items;
        int i3 = this.itemsSize;
        for (int i4 = 0; i4 < jArr.length - 2 && i4 < i3; i4 += 3) {
            if ((((int) jArr[i4 + 2]) & 33554431) == i2) {
                block.invoke(Long.valueOf(jArr[i4]), Long.valueOf(jArr[i4 + 1]));
                return true;
            }
        }
        return false;
    }
}
