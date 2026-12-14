package io.ktor.utils.io.charsets;

import java.nio.ByteBuffer;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Strings.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class StringsKt {
    public static final int decodeASCII(ByteBuffer byteBuffer, char[] out, int i2, int i3) {
        Intrinsics.checkNotNullParameter(byteBuffer, "<this>");
        Intrinsics.checkNotNullParameter(out, "out");
        return byteBuffer.hasArray() ? decodeASCII3_array(byteBuffer, out, i2, i3) : decodeASCII3_buffer(byteBuffer, out, i2, i3);
    }

    public static final int decodeASCII(ByteBuffer byteBuffer, char[] out, int i2, int i3, Function1<? super Character, Boolean> predicate) {
        int i4;
        int i5;
        Intrinsics.checkNotNullParameter(byteBuffer, "<this>");
        Intrinsics.checkNotNullParameter(out, "out");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        if (!byteBuffer.hasArray()) {
            int i6 = i3 + i2;
            boolean z2 = false;
            if (i6 <= out.length) {
                i4 = i2;
                while (byteBuffer.hasRemaining()) {
                    byte b2 = byteBuffer.get();
                    if (b2 >= 0 && i4 < i6) {
                        char c2 = (char) b2;
                        if (predicate.invoke(Character.valueOf(c2)).booleanValue()) {
                            out[i4] = c2;
                            i4++;
                        }
                    }
                    z2 = true;
                }
            } else {
                i4 = i2;
            }
            if (z2) {
                byteBuffer.position(byteBuffer.position() - 1);
            }
            return i4 - i2;
        }
        int i7 = i3 + i2;
        byte[] bArrArray = byteBuffer.array();
        int iPosition = byteBuffer.position() + byteBuffer.arrayOffset();
        int iRemaining = byteBuffer.remaining() + iPosition;
        if (i7 > out.length || iRemaining > bArrArray.length) {
            i5 = i2;
        } else {
            i5 = i2;
            while (iPosition < iRemaining && i5 < i7) {
                byte b3 = bArrArray[iPosition];
                if (b3 < 0) {
                    break;
                }
                char c3 = (char) b3;
                if (!predicate.invoke(Character.valueOf(c3)).booleanValue()) {
                    iPosition--;
                    break;
                }
                out[i5] = c3;
                i5++;
                iPosition++;
            }
            byteBuffer.position(iPosition - byteBuffer.arrayOffset());
        }
        return i5 - i2;
    }

    public static /* synthetic */ int decodeASCII$default(ByteBuffer byteBuffer, char[] cArr, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i2 = 0;
        }
        if ((i4 & 4) != 0) {
            i3 = cArr.length;
        }
        return decodeASCII(byteBuffer, cArr, i2, i3);
    }

    public static /* synthetic */ int decodeASCII$default(ByteBuffer byteBuffer, char[] out, int i2, int i3, Function1 predicate, int i4, Object obj) {
        int i5;
        int i6;
        boolean z2 = false;
        if ((i4 & 2) != 0) {
            i2 = 0;
        }
        if ((i4 & 4) != 0) {
            i3 = out.length;
        }
        Intrinsics.checkNotNullParameter(byteBuffer, "<this>");
        Intrinsics.checkNotNullParameter(out, "out");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        if (!byteBuffer.hasArray()) {
            int i7 = i3 + i2;
            if (i7 <= out.length) {
                i5 = i2;
                while (byteBuffer.hasRemaining()) {
                    byte b2 = byteBuffer.get();
                    if (b2 >= 0 && i5 < i7) {
                        char c2 = (char) b2;
                        if (((Boolean) predicate.invoke(Character.valueOf(c2))).booleanValue()) {
                            out[i5] = c2;
                            i5++;
                        }
                    }
                    z2 = true;
                }
            } else {
                i5 = i2;
            }
            if (z2) {
                byteBuffer.position(byteBuffer.position() - 1);
            }
            return i5 - i2;
        }
        int i8 = i3 + i2;
        byte[] bArrArray = byteBuffer.array();
        int iPosition = byteBuffer.position() + byteBuffer.arrayOffset();
        int iRemaining = byteBuffer.remaining() + iPosition;
        if (i8 > out.length || iRemaining > bArrArray.length) {
            i6 = i2;
        } else {
            i6 = i2;
            while (iPosition < iRemaining && i6 < i8) {
                byte b3 = bArrArray[iPosition];
                if (b3 < 0) {
                    break;
                }
                char c3 = (char) b3;
                if (!((Boolean) predicate.invoke(Character.valueOf(c3))).booleanValue()) {
                    iPosition--;
                    break;
                }
                out[i6] = c3;
                i6++;
                iPosition++;
            }
            byteBuffer.position(iPosition - byteBuffer.arrayOffset());
        }
        return i6 - i2;
    }

    private static final int decodeASCII3_array(ByteBuffer byteBuffer, char[] cArr, int i2, int i3) {
        int i4;
        int i5 = i3 + i2;
        byte[] bArrArray = byteBuffer.array();
        int iPosition = byteBuffer.position() + byteBuffer.arrayOffset();
        int iRemaining = byteBuffer.remaining() + iPosition;
        if (i5 > cArr.length || iRemaining > bArrArray.length) {
            i4 = i2;
        } else {
            i4 = i2;
            while (iPosition < iRemaining && i4 < i5) {
                byte b2 = bArrArray[iPosition];
                if (b2 < 0) {
                    break;
                }
                cArr[i4] = (char) b2;
                i4++;
                iPosition++;
            }
            byteBuffer.position(iPosition - byteBuffer.arrayOffset());
        }
        return i4 - i2;
    }

    private static final int decodeASCII3_array(ByteBuffer byteBuffer, char[] cArr, int i2, int i3, Function1<? super Character, Boolean> function1) {
        int i4;
        int i5 = i3 + i2;
        byte[] bArrArray = byteBuffer.array();
        int iPosition = byteBuffer.position() + byteBuffer.arrayOffset();
        int iRemaining = byteBuffer.remaining() + iPosition;
        if (i5 > cArr.length || iRemaining > bArrArray.length) {
            i4 = i2;
        } else {
            i4 = i2;
            while (iPosition < iRemaining && i4 < i5) {
                byte b2 = bArrArray[iPosition];
                if (b2 < 0) {
                    break;
                }
                char c2 = (char) b2;
                if (!function1.invoke(Character.valueOf(c2)).booleanValue()) {
                    iPosition--;
                    break;
                }
                cArr[i4] = c2;
                i4++;
                iPosition++;
            }
            byteBuffer.position(iPosition - byteBuffer.arrayOffset());
        }
        return i4 - i2;
    }

    private static final int decodeASCII3_buffer(ByteBuffer byteBuffer, char[] cArr, int i2, int i3) {
        int i4;
        int i5 = i3 + i2;
        boolean z2 = false;
        if (i5 <= cArr.length) {
            i4 = i2;
            while (byteBuffer.hasRemaining()) {
                byte b2 = byteBuffer.get();
                if (b2 < 0 || i4 >= i5) {
                    z2 = true;
                    break;
                }
                cArr[i4] = (char) b2;
                i4++;
            }
        } else {
            i4 = i2;
        }
        if (z2) {
            byteBuffer.position(byteBuffer.position() - 1);
        }
        return i4 - i2;
    }

    private static final int decodeASCII3_buffer(ByteBuffer byteBuffer, char[] cArr, int i2, int i3, Function1<? super Character, Boolean> function1) {
        int i4;
        int i5 = i3 + i2;
        boolean z2 = false;
        if (i5 <= cArr.length) {
            i4 = i2;
            while (byteBuffer.hasRemaining()) {
                byte b2 = byteBuffer.get();
                if (b2 >= 0 && i4 < i5) {
                    char c2 = (char) b2;
                    if (function1.invoke(Character.valueOf(c2)).booleanValue()) {
                        cArr[i4] = c2;
                        i4++;
                    }
                }
                z2 = true;
            }
        } else {
            i4 = i2;
        }
        if (z2) {
            byteBuffer.position(byteBuffer.position() - 1);
        }
        return i4 - i2;
    }
}
