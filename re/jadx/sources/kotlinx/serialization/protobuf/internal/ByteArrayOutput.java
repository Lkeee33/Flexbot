package kotlinx.serialization.protobuf.internal;

import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysJvmKt;

/* JADX INFO: compiled from: Streams.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lkotlinx/serialization/protobuf/internal/ByteArrayOutput;", "", "<init>", "()V", "Companion", "kotlinx-serialization-protobuf"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ByteArrayOutput {
    private static final Companion Companion;
    private static final int[] VAR_INT_LENGTHS;
    public byte[] array = new byte[32];
    public int position;

    /* JADX INFO: compiled from: Streams.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lkotlinx/serialization/protobuf/internal/ByteArrayOutput$Companion;", "", "<init>", "()V", "VAR_INT_LENGTHS", "", "kotlinx-serialization-protobuf"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    static {
        int i2 = 0;
        Companion = new Companion(i2);
        int[] iArr = new int[65];
        while (i2 < 65) {
            iArr[i2] = (63 - i2) / 7;
            i2++;
        }
        VAR_INT_LENGTHS = iArr;
    }

    public static int varIntLength(long j2) {
        return VAR_INT_LENGTHS[Long.numberOfLeadingZeros(j2)];
    }

    public final void encodeVarint(int i2, long j2) {
        for (int i3 = 0; i3 < i2; i3++) {
            this.array[this.position + i3] = (byte) ((127 & j2) | 128);
            j2 >>>= 7;
        }
        byte[] bArr = this.array;
        int i4 = this.position;
        bArr[i4 + i2] = (byte) j2;
        this.position = i2 + 1 + i4;
    }

    public final void ensureCapacity(int i2) {
        int i3 = this.position;
        if (i3 + i2 <= this.array.length) {
            return;
        }
        byte[] bArr = new byte[Integer.highestOneBit(i3 + i2) << 1];
        ArraysKt___ArraysJvmKt.copyInto$default(this.array, bArr, 0, 0, 0, 14, (Object) null);
        this.array = bArr;
    }

    public final void writeInt(int i2) {
        ensureCapacity(4);
        for (int i3 = 3; -1 < i3; i3--) {
            byte[] bArr = this.array;
            int i4 = this.position;
            this.position = i4 + 1;
            bArr[i4] = (byte) (i2 >> (i3 * 8));
        }
    }

    public final void writeLong(long j2) {
        ensureCapacity(8);
        for (int i2 = 7; -1 < i2; i2--) {
            byte[] bArr = this.array;
            int i3 = this.position;
            this.position = i3 + 1;
            bArr[i3] = (byte) (j2 >> (i2 * 8));
        }
    }
}
