package androidx.compose.runtime.snapshots;

import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SnapshotId.jvmAndAndroid.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001d\u0010\b\u001a\u00020\u0006*\u00060\u0001j\u0002`\u00032\n\u0010\t\u001a\u00060\u0001j\u0002`\u0003H\u0080\n\u001a\u0019\u0010\b\u001a\u00020\u0006*\u00060\u0001j\u0002`\u00032\u0006\u0010\t\u001a\u00020\u0006H\u0080\n\u001a\u001d\u0010\n\u001a\u00060\u0001j\u0002`\u0003*\u00060\u0001j\u0002`\u00032\u0006\u0010\t\u001a\u00020\u0006H\u0080\n\u001a!\u0010\u000b\u001a\u00060\u0001j\u0002`\u0003*\u00060\u0001j\u0002`\u00032\n\u0010\t\u001a\u00060\u0001j\u0002`\u0003H\u0080\n\u001a\u001d\u0010\u000b\u001a\u00060\u0001j\u0002`\u0003*\u00060\u0001j\u0002`\u00032\u0006\u0010\t\u001a\u00020\u0006H\u0080\n\u001a\u001d\u0010\f\u001a\u00060\u0001j\u0002`\u0003*\u00060\u0001j\u0002`\u00032\u0006\u0010\t\u001a\u00020\u0006H\u0080\n\u001a\u001d\u0010\r\u001a\u00060\u0001j\u0002`\u0003*\u00060\u0001j\u0002`\u00032\u0006\u0010\t\u001a\u00020\u0006H\u0080\n\u001a\u0011\u0010\u000e\u001a\u00020\u0006*\u00060\u0001j\u0002`\u0003H\u0086\b\u001a\u0011\u0010\u000f\u001a\u00020\u0001*\u00060\u0001j\u0002`\u0003H\u0086\b\u001a\u0014\u0010\u0012\u001a\u00060\u0011j\u0002`\u00132\u0006\u0010\u0014\u001a\u00020\u0006H\u0000\u001a\u001d\u0010\u0015\u001a\u00060\u0001j\u0002`\u0003*\u00060\u0011j\u0002`\u00132\u0006\u0010\u0016\u001a\u00020\u0006H\u0080\n\u001a%\u0010\u0017\u001a\u00020\u0018*\u00060\u0011j\u0002`\u00132\u0006\u0010\u0016\u001a\u00020\u00062\n\u0010\u0019\u001a\u00060\u0001j\u0002`\u0003H\u0080\n\u001a\u001d\u0010\u001d\u001a\u00020\u0018*\u00060\u0011j\u0002`\u00132\n\u0010\t\u001a\u00060\u0011j\u0002`\u0013H\u0080\b\u001a\u0015\u0010\u001e\u001a\u00060\u0001j\u0002`\u0003*\u00060\u0011j\u0002`\u0013H\u0080\b\u001a\u001c\u0010\u001f\u001a\u00020\u0006*\u00060\u0011j\u0002`\u00132\n\u0010 \u001a\u00060\u0001j\u0002`\u0003H\u0000\u001a)\u0010!\u001a\u00020\u0018*\u00060\u0011j\u0002`\u00132\u0016\u0010\"\u001a\u0012\u0012\b\u0012\u00060\u0001j\u0002`\u0003\u0012\u0004\u0012\u00020\u00180#H\u0080\b\u001a(\u0010$\u001a\u00060\u0011j\u0002`\u0013*\u00060\u0011j\u0002`\u00132\u0006\u0010\u0016\u001a\u00020\u00062\n\u0010 \u001a\u00060\u0001j\u0002`\u0003H\u0000\u001a \u0010%\u001a\n\u0018\u00010\u0011j\u0004\u0018\u0001`\u0013*\u00060\u0011j\u0002`\u00132\u0006\u0010\u0016\u001a\u00020\u0006H\u0000\u001a\u0019\u0010&\u001a\u00060\u0011j\u0002`\u00132\n\u0010 \u001a\u00060\u0001j\u0002`\u0003H\u0080\b\u001a\u0010\u0010'\u001a\u00060\u0001j\u0002`\u0003*\u00020\u0006H\u0000\u001a\u0010\u0010'\u001a\u00060\u0001j\u0002`\u0003*\u00020\u0001H\u0000\"\u0012\u0010\u0002\u001a\u00060\u0001j\u0002`\u0003X\u0080T¢\u0006\u0002\n\u0000\"\u0012\u0010\u0004\u001a\u00060\u0001j\u0002`\u0003X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0006X\u0080T¢\u0006\u0002\n\u0000\"\u0012\u0010\u0007\u001a\u00060\u0001j\u0002`\u0003X\u0080T¢\u0006\u0002\n\u0000\"\u001d\u0010\u001a\u001a\u00020\u0006*\u00060\u0011j\u0002`\u00138À\u0002X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c*\n\u0010\u0000\"\u00020\u00012\u00020\u0001*\n\u0010\u0010\"\u00020\u00112\u00020\u0011¨\u0006("}, d2 = {"SnapshotId", "", "SnapshotIdZero", "Landroidx/compose/runtime/snapshots/SnapshotId;", "SnapshotIdMax", "SnapshotIdSize", "", "SnapshotIdInvalidValue", "compareTo", "other", "plus", "minus", "div", "times", "toInt", "toLong", "SnapshotIdArray", "", "snapshotIdArrayWithCapacity", "Landroidx/compose/runtime/snapshots/SnapshotIdArray;", "capacity", "get", "index", "set", "", "value", MetricsConfigurationConstants.SIZE_KEY, "getSize", "([J)I", "copyInto", "first", "binarySearch", "id", "forEach", "block", "Lkotlin/Function1;", "withIdInsertedAt", "withIdRemovedAt", "snapshotIdArrayOf", "toSnapshotId", "runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SnapshotId_jvmKt {
    public static final long SnapshotIdInvalidValue = -1;
    public static final long SnapshotIdMax = Long.MAX_VALUE;
    public static final int SnapshotIdSize = 64;
    public static final long SnapshotIdZero = 0;

    public static final int binarySearch(long[] jArr, long j2) {
        int length = jArr.length - 1;
        int i2 = 0;
        while (i2 <= length) {
            int i3 = (i2 + length) >>> 1;
            long j3 = jArr[i3];
            if (j2 > j3) {
                i2 = i3 + 1;
            } else {
                if (j2 >= j3) {
                    return i3;
                }
                length = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    public static final int compareTo(long j2, int i2) {
        return Intrinsics.compare(j2, i2);
    }

    public static final int compareTo(long j2, long j3) {
        return Intrinsics.compare(j2, j3);
    }

    public static final void copyInto(long[] jArr, long[] jArr2) {
        ArraysKt___ArraysJvmKt.copyInto$default(jArr, jArr2, 0, 0, 0, 12, (Object) null);
    }

    public static final long div(long j2, int i2) {
        return j2 / ((long) i2);
    }

    public static final long first(long[] jArr) {
        return jArr[0];
    }

    public static final void forEach(long[] jArr, Function1<? super Long, Unit> function1) {
        for (long j2 : jArr) {
            function1.invoke(Long.valueOf(j2));
        }
    }

    public static final long get(long[] jArr, int i2) {
        return jArr[i2];
    }

    public static final int getSize(long[] jArr) {
        return jArr.length;
    }

    public static final long minus(long j2, int i2) {
        return j2 - ((long) i2);
    }

    public static final long minus(long j2, long j3) {
        return j2 - j3;
    }

    public static final long plus(long j2, int i2) {
        return j2 + ((long) i2);
    }

    public static final void set(long[] jArr, int i2, long j2) {
        jArr[i2] = j2;
    }

    public static final long[] snapshotIdArrayOf(long j2) {
        return new long[]{j2};
    }

    public static final long[] snapshotIdArrayWithCapacity(int i2) {
        return new long[i2];
    }

    public static final long times(long j2, int i2) {
        return j2 * ((long) i2);
    }

    public static final int toInt(long j2) {
        return (int) j2;
    }

    public static final long toLong(long j2) {
        return j2;
    }

    public static final long toSnapshotId(int i2) {
        return i2;
    }

    public static final long toSnapshotId(long j2) {
        return j2;
    }

    public static final long[] withIdInsertedAt(long[] jArr, int i2, long j2) {
        int length = jArr.length;
        long[] jArr2 = new long[length + 1];
        ArraysKt___ArraysJvmKt.copyInto(jArr, jArr2, 0, 0, i2);
        ArraysKt___ArraysJvmKt.copyInto(jArr, jArr2, i2 + 1, i2, length);
        jArr2[i2] = j2;
        return jArr2;
    }

    public static final long[] withIdRemovedAt(long[] jArr, int i2) {
        int length = jArr.length;
        int i3 = length - 1;
        if (i3 == 0) {
            return null;
        }
        long[] jArr2 = new long[i3];
        if (i2 > 0) {
            ArraysKt___ArraysJvmKt.copyInto(jArr, jArr2, 0, 0, i2);
        }
        if (i2 < i3) {
            ArraysKt___ArraysJvmKt.copyInto(jArr, jArr2, i2, i2 + 1, length);
        }
        return jArr2;
    }
}
