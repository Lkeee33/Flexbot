package kotlinx.io;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Segment.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class SegmentKt {
    public static final int indexOf(Segment segment, byte b2, int i2, int i3) {
        Intrinsics.checkNotNullParameter(segment, "<this>");
        if (i2 < 0 || i2 >= segment.getSize()) {
            throw new IllegalArgumentException(String.valueOf(i2).toString());
        }
        if (i2 > i3 || i3 > segment.getSize()) {
            throw new IllegalArgumentException(String.valueOf(i3).toString());
        }
        int i4 = segment.pos;
        byte[] bArr = segment.data;
        while (i2 < i3) {
            if (bArr[i4 + i2] == b2) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    public static final int indexOfBytesInbound(Segment segment, byte[] bytes, int i2) {
        int iIndexOf;
        Intrinsics.checkNotNullParameter(segment, "<this>");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        int size = (segment.getSize() - bytes.length) + 1;
        byte b2 = bytes[0];
        byte[] bArr = segment.data;
        while (i2 < size && (iIndexOf = indexOf(segment, b2, i2, size)) >= 0) {
            int length = bytes.length;
            for (int i3 = 1; i3 < length; i3++) {
                if (bArr[segment.pos + iIndexOf + i3] != bytes[i3]) {
                    i2++;
                }
            }
            return iIndexOf;
        }
        return -1;
    }

    public static final int indexOfBytesOutbound(Segment segment, byte[] bytes, int i2) {
        Intrinsics.checkNotNullParameter(segment, "<this>");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        byte b2 = bytes[0];
        while (i2 >= 0 && i2 < segment.getSize() && indexOf(segment, b2, i2, segment.getSize()) >= 0) {
            byte[] bArr = segment.data;
            Segment segment2 = segment;
            int i3 = i2;
            for (byte b3 : bytes) {
                if (i3 == segment2.getSize()) {
                    segment2 = segment2.next;
                    if (segment2 == null) {
                        return -1;
                    }
                    bArr = segment2.data;
                    i3 = 0;
                }
                if (b3 != bArr[segment2.pos + i3]) {
                    i2++;
                } else {
                    i3++;
                }
            }
            return i2;
        }
        return -1;
    }

    public static final boolean isEmpty(Segment segment) {
        Intrinsics.checkNotNullParameter(segment, "<this>");
        return segment.getSize() == 0;
    }
}
