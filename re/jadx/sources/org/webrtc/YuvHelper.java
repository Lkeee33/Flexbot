package org.webrtc;

import coil3.EventListener$Factory$$ExternalSyntheticLambda0;
import com.amazon.device.crashmanager.processor.JavaCrashArtifactProcessor$$ExternalSyntheticOutline0;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes21.dex */
public class YuvHelper {
    public static void ABGRToI420(ByteBuffer byteBuffer, int i2, ByteBuffer byteBuffer2, int i3, ByteBuffer byteBuffer3, int i4, ByteBuffer byteBuffer4, int i5, int i6, int i7) {
        nativeABGRToI420((ByteBuffer) checkNotNull(byteBuffer, "src"), i2, (ByteBuffer) checkNotNull(byteBuffer2, "dstY"), i3, (ByteBuffer) checkNotNull(byteBuffer3, "dstU"), i4, (ByteBuffer) checkNotNull(byteBuffer4, "dstV"), i5, i6, i7);
    }

    public static void I420Copy(ByteBuffer byteBuffer, int i2, ByteBuffer byteBuffer2, int i3, ByteBuffer byteBuffer3, int i4, ByteBuffer byteBuffer4, int i5, int i6) {
        I420Copy(byteBuffer, i2, byteBuffer2, i3, byteBuffer3, i4, byteBuffer4, i5, i6, i5, i6, (i5 + 1) / 2, (i6 + 1) / 2);
    }

    public static void I420Copy(ByteBuffer byteBuffer, int i2, ByteBuffer byteBuffer2, int i3, ByteBuffer byteBuffer3, int i4, ByteBuffer byteBuffer4, int i5, int i6, int i7, int i8) {
        I420Copy(byteBuffer, i2, byteBuffer2, i3, byteBuffer3, i4, byteBuffer4, i5, i6, i7, i8, (i7 + 1) / 2, (i8 + 1) / 2);
    }

    public static void I420Copy(ByteBuffer byteBuffer, int i2, ByteBuffer byteBuffer2, int i3, ByteBuffer byteBuffer3, int i4, ByteBuffer byteBuffer4, int i5, int i6, int i7, int i8, int i9, int i10) {
        int i11 = (i6 + 1) / 2;
        int i12 = i7 * i6;
        int i13 = i7 * i8;
        int i14 = (i9 * i11) + i13;
        int i15 = (i9 * i10) + i13;
        int i16 = ((i11 - 1) * i9) + i15 + ((i5 + 1) / 2);
        if (byteBuffer4.capacity() < i16) {
            throw new IllegalArgumentException(EventListener$Factory$$ExternalSyntheticLambda0.m(i16, byteBuffer4.capacity(), "Expected destination buffer capacity to be at least ", " was "));
        }
        byteBuffer4.limit(i12);
        byteBuffer4.position(0);
        ByteBuffer byteBufferSlice = byteBuffer4.slice();
        byteBuffer4.limit(i14);
        byteBuffer4.position(i13);
        ByteBuffer byteBufferSlice2 = byteBuffer4.slice();
        byteBuffer4.limit(i16);
        byteBuffer4.position(i15);
        I420Copy(byteBuffer, i2, byteBuffer2, i3, byteBuffer3, i4, byteBufferSlice, i7, byteBufferSlice2, i9, byteBuffer4.slice(), i9, i5, i6);
    }

    public static void I420Copy(ByteBuffer byteBuffer, int i2, ByteBuffer byteBuffer2, int i3, ByteBuffer byteBuffer3, int i4, ByteBuffer byteBuffer4, int i5, ByteBuffer byteBuffer5, int i6, ByteBuffer byteBuffer6, int i7, int i8, int i9) {
        checkNotNull(byteBuffer, "srcY");
        checkNotNull(byteBuffer2, "srcU");
        checkNotNull(byteBuffer3, "srcV");
        checkNotNull(byteBuffer4, "dstY");
        checkNotNull(byteBuffer5, "dstU");
        checkNotNull(byteBuffer6, "dstV");
        if (i8 <= 0 || i9 <= 0) {
            throw new IllegalArgumentException("I420Copy: width and height should not be negative");
        }
        nativeI420Copy(byteBuffer, i2, byteBuffer2, i3, byteBuffer3, i4, byteBuffer4, i5, byteBuffer5, i6, byteBuffer6, i7, i8, i9);
    }

    public static void I420Rotate(ByteBuffer byteBuffer, int i2, ByteBuffer byteBuffer2, int i3, ByteBuffer byteBuffer3, int i4, ByteBuffer byteBuffer4, int i5, int i6, int i7) {
        checkNotNull(byteBuffer, "srcY");
        checkNotNull(byteBuffer2, "srcU");
        checkNotNull(byteBuffer3, "srcV");
        checkNotNull(byteBuffer4, "dst");
        int i8 = i7 % 180;
        int i9 = i8 == 0 ? i5 : i6;
        int i10 = i8 == 0 ? i6 : i5;
        int i11 = (i10 + 1) / 2;
        int i12 = (i9 + 1) / 2;
        int i13 = i10 * i9;
        int i14 = i11 * i12;
        int i15 = (i14 * 2) + i13;
        if (byteBuffer4.capacity() < i15) {
            throw new IllegalArgumentException(EventListener$Factory$$ExternalSyntheticLambda0.m(i15, byteBuffer4.capacity(), "Expected destination buffer capacity to be at least ", " was "));
        }
        byteBuffer4.position(0);
        ByteBuffer byteBufferSlice = byteBuffer4.slice();
        byteBuffer4.position(i13);
        ByteBuffer byteBufferSlice2 = byteBuffer4.slice();
        byteBuffer4.position(i14 + i13);
        nativeI420Rotate(byteBuffer, i2, byteBuffer2, i3, byteBuffer3, i4, byteBufferSlice, i9, byteBufferSlice2, i12, byteBuffer4.slice(), i12, i5, i6, i7);
    }

    public static void I420Rotate(ByteBuffer byteBuffer, int i2, ByteBuffer byteBuffer2, int i3, ByteBuffer byteBuffer3, int i4, ByteBuffer byteBuffer4, int i5, ByteBuffer byteBuffer5, int i6, ByteBuffer byteBuffer6, int i7, int i8, int i9, int i10) {
        checkNotNull(byteBuffer, "srcY");
        checkNotNull(byteBuffer2, "srcU");
        checkNotNull(byteBuffer3, "srcV");
        checkNotNull(byteBuffer4, "dstY");
        checkNotNull(byteBuffer5, "dstU");
        checkNotNull(byteBuffer6, "dstV");
        nativeI420Rotate(byteBuffer, i2, byteBuffer2, i3, byteBuffer3, i4, byteBuffer4, i5, byteBuffer5, i6, byteBuffer6, i7, i8, i9, i10);
    }

    public static void I420ToNV12(ByteBuffer byteBuffer, int i2, ByteBuffer byteBuffer2, int i3, ByteBuffer byteBuffer3, int i4, ByteBuffer byteBuffer4, int i5, int i6) {
        I420ToNV12(byteBuffer, i2, byteBuffer2, i3, byteBuffer3, i4, byteBuffer4, i5, i6, i5, i6);
    }

    public static void I420ToNV12(ByteBuffer byteBuffer, int i2, ByteBuffer byteBuffer2, int i3, ByteBuffer byteBuffer3, int i4, ByteBuffer byteBuffer4, int i5, int i6, int i7, int i8) {
        int i9 = (i5 + 1) / 2;
        int i10 = i7 * i6;
        int i11 = i7 * i8;
        int i12 = (((i6 + 1) / 2) * i9 * 2) + i11;
        if (byteBuffer4.capacity() < i12) {
            throw new IllegalArgumentException(EventListener$Factory$$ExternalSyntheticLambda0.m(i12, byteBuffer4.capacity(), "Expected destination buffer capacity to be at least ", " was "));
        }
        byteBuffer4.limit(i10);
        byteBuffer4.position(0);
        ByteBuffer byteBufferSlice = byteBuffer4.slice();
        byteBuffer4.limit(i12);
        byteBuffer4.position(i11);
        I420ToNV12(byteBuffer, i2, byteBuffer2, i3, byteBuffer3, i4, byteBufferSlice, i7, byteBuffer4.slice(), i9 * 2, i5, i6);
    }

    public static void I420ToNV12(ByteBuffer byteBuffer, int i2, ByteBuffer byteBuffer2, int i3, ByteBuffer byteBuffer3, int i4, ByteBuffer byteBuffer4, int i5, ByteBuffer byteBuffer5, int i6, int i7, int i8) {
        checkNotNull(byteBuffer, "srcY");
        checkNotNull(byteBuffer2, "srcU");
        checkNotNull(byteBuffer3, "srcV");
        checkNotNull(byteBuffer4, "dstY");
        checkNotNull(byteBuffer5, "dstUV");
        if (i7 <= 0 || i8 <= 0) {
            throw new IllegalArgumentException("I420ToNV12: width and height should not be negative");
        }
        nativeI420ToNV12(byteBuffer, i2, byteBuffer2, i3, byteBuffer3, i4, byteBuffer4, i5, byteBuffer5, i6, i7, i8);
    }

    private static <T> T checkNotNull(T t2, String str) {
        if (t2 != null) {
            return t2;
        }
        throw new NullPointerException(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, " should not be null"));
    }

    public static void copyPlane(ByteBuffer byteBuffer, int i2, ByteBuffer byteBuffer2, int i3, int i4, int i5) {
        nativeCopyPlane((ByteBuffer) checkNotNull(byteBuffer, "src"), i2, (ByteBuffer) checkNotNull(byteBuffer2, "dst"), i3, i4, i5);
    }

    private static native void nativeABGRToI420(ByteBuffer byteBuffer, int i2, ByteBuffer byteBuffer2, int i3, ByteBuffer byteBuffer3, int i4, ByteBuffer byteBuffer4, int i5, int i6, int i7);

    private static native void nativeCopyPlane(ByteBuffer byteBuffer, int i2, ByteBuffer byteBuffer2, int i3, int i4, int i5);

    private static native void nativeI420Copy(ByteBuffer byteBuffer, int i2, ByteBuffer byteBuffer2, int i3, ByteBuffer byteBuffer3, int i4, ByteBuffer byteBuffer4, int i5, ByteBuffer byteBuffer5, int i6, ByteBuffer byteBuffer6, int i7, int i8, int i9);

    private static native void nativeI420Rotate(ByteBuffer byteBuffer, int i2, ByteBuffer byteBuffer2, int i3, ByteBuffer byteBuffer3, int i4, ByteBuffer byteBuffer4, int i5, ByteBuffer byteBuffer5, int i6, ByteBuffer byteBuffer6, int i7, int i8, int i9, int i10);

    private static native void nativeI420ToNV12(ByteBuffer byteBuffer, int i2, ByteBuffer byteBuffer2, int i3, ByteBuffer byteBuffer3, int i4, ByteBuffer byteBuffer4, int i5, ByteBuffer byteBuffer5, int i6, int i7, int i8);
}
