package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: ElementMarker.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class ElementMarker {
    private static final Companion Companion = new Companion(0);
    private static final long[] EMPTY_HIGH_MARKS = new long[0];
    public final SerialDescriptor descriptor;
    public final long[] highMarksArray;
    public long lowerMarks;
    public final FunctionReferenceImpl readIfAbsent;

    /* JADX INFO: compiled from: ElementMarker.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0016\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lkotlinx/serialization/internal/ElementMarker$Companion;", "", "<init>", "()V", "EMPTY_HIGH_MARKS", "", "kotlinx-serialization-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ElementMarker(SerialDescriptor descriptor, Function2<? super SerialDescriptor, ? super Integer, Boolean> readIfAbsent) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(readIfAbsent, "readIfAbsent");
        this.descriptor = descriptor;
        this.readIfAbsent = (FunctionReferenceImpl) readIfAbsent;
        int elementsCount = descriptor.getElementsCount();
        if (elementsCount <= 64) {
            this.lowerMarks = elementsCount != 64 ? (-1) << elementsCount : 0L;
            this.highMarksArray = EMPTY_HIGH_MARKS;
            return;
        }
        this.lowerMarks = 0L;
        long[] jArr = new long[(elementsCount - 1) >>> 6];
        if ((elementsCount & 63) != 0) {
            jArr[ArraysKt___ArraysKt.getLastIndex(jArr)] = (-1) << elementsCount;
        }
        this.highMarksArray = jArr;
    }

    public final void mark(int i2) {
        if (i2 < 64) {
            this.lowerMarks = (1 << i2) | this.lowerMarks;
        } else {
            int i3 = (i2 >>> 6) - 1;
            long[] jArr = this.highMarksArray;
            jArr[i3] = (1 << (i2 & 63)) | jArr[i3];
        }
    }

    /* JADX WARN: Type inference failed for: r7v0, types: [kotlin.jvm.functions.Function2, kotlin.jvm.internal.FunctionReferenceImpl] */
    public final int nextUnmarkedIndex() {
        ?? r7;
        int iNumberOfTrailingZeros;
        SerialDescriptor serialDescriptor = this.descriptor;
        int elementsCount = serialDescriptor.getElementsCount();
        do {
            long j2 = this.lowerMarks;
            r7 = this.readIfAbsent;
            if (j2 == -1) {
                if (elementsCount <= 64) {
                    return -1;
                }
                long[] jArr = this.highMarksArray;
                int length = jArr.length;
                int i2 = 0;
                while (i2 < length) {
                    int i3 = i2 + 1;
                    int i4 = i3 * 64;
                    long j3 = jArr[i2];
                    while (j3 != -1) {
                        int iNumberOfTrailingZeros2 = Long.numberOfTrailingZeros(~j3);
                        j3 |= 1 << iNumberOfTrailingZeros2;
                        int i5 = iNumberOfTrailingZeros2 + i4;
                        if (((Boolean) r7.invoke(serialDescriptor, Integer.valueOf(i5))).booleanValue()) {
                            jArr[i2] = j3;
                            return i5;
                        }
                    }
                    jArr[i2] = j3;
                    i2 = i3;
                }
                return -1;
            }
            iNumberOfTrailingZeros = Long.numberOfTrailingZeros(~j2);
            this.lowerMarks |= 1 << iNumberOfTrailingZeros;
        } while (!((Boolean) r7.invoke(serialDescriptor, Integer.valueOf(iNumberOfTrailingZeros))).booleanValue());
        return iNumberOfTrailingZeros;
    }
}
