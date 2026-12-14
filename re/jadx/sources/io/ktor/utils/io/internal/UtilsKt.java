package io.ktor.utils.io.internal;

import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* JADX INFO: compiled from: Utils.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class UtilsKt {
    public static final int getIOIntProperty(String name, int i2) {
        String property;
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(name, "name");
        try {
            property = System.getProperty("io.ktor.utils.io." + name);
        } catch (SecurityException unused) {
            property = null;
        }
        return (property == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(property)) == null) ? i2 : intOrNull.intValue();
    }

    public static final int indexOfPartial(ByteBuffer byteBuffer, ByteBuffer sub) {
        Intrinsics.checkNotNullParameter(byteBuffer, "<this>");
        Intrinsics.checkNotNullParameter(sub, "sub");
        int iPosition = sub.position();
        int iRemaining = sub.remaining();
        byte b2 = sub.get(iPosition);
        int iLimit = byteBuffer.limit();
        for (int iPosition2 = byteBuffer.position(); iPosition2 < iLimit; iPosition2++) {
            if (byteBuffer.get(iPosition2) == b2) {
                int i2 = 1;
                while (true) {
                    if (i2 < iRemaining) {
                        int i3 = iPosition2 + i2;
                        if (i3 != iLimit) {
                            if (byteBuffer.get(i3) != sub.get(iPosition + i2)) {
                                break;
                            }
                            i2++;
                        }
                    }
                    return iPosition2 - byteBuffer.position();
                }
            }
        }
        return -1;
    }

    public static final boolean isEmpty(ByteBuffer byteBuffer) {
        Intrinsics.checkNotNullParameter(byteBuffer, "<this>");
        return !byteBuffer.hasRemaining();
    }

    public static final int putAtMost(ByteBuffer byteBuffer, ByteBuffer src, int i2) {
        Intrinsics.checkNotNullParameter(byteBuffer, "<this>");
        Intrinsics.checkNotNullParameter(src, "src");
        int iRemaining = byteBuffer.remaining();
        int iRemaining2 = src.remaining();
        if (iRemaining2 <= iRemaining && iRemaining2 <= i2) {
            byteBuffer.put(src);
            return iRemaining2;
        }
        int iMin = Math.min(iRemaining, Math.min(iRemaining2, i2));
        int i3 = 1;
        if (1 <= iMin) {
            while (true) {
                byteBuffer.put(src.get());
                if (i3 == iMin) {
                    break;
                }
                i3++;
            }
        }
        return iMin;
    }

    public static /* synthetic */ int putAtMost$default(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = byteBuffer2.remaining();
        }
        return putAtMost(byteBuffer, byteBuffer2, i2);
    }

    public static final int putLimited(ByteBuffer byteBuffer, ByteBuffer src, int i2) {
        Intrinsics.checkNotNullParameter(byteBuffer, "<this>");
        Intrinsics.checkNotNullParameter(src, "src");
        return putAtMost(byteBuffer, src, i2 - src.position());
    }

    public static /* synthetic */ int putLimited$default(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = byteBuffer.limit();
        }
        return putLimited(byteBuffer, byteBuffer2, i2);
    }

    public static final boolean startsWith(ByteBuffer byteBuffer, ByteBuffer prefix, int i2) {
        Intrinsics.checkNotNullParameter(byteBuffer, "<this>");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        int iMin = Math.min(byteBuffer.remaining(), prefix.remaining() - i2);
        if (iMin <= 0) {
            return false;
        }
        int iPosition = byteBuffer.position();
        int iPosition2 = prefix.position() + i2;
        for (int i3 = 0; i3 < iMin; i3++) {
            if (byteBuffer.get(iPosition + i3) != prefix.get(iPosition2 + i3)) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean startsWith$default(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        return startsWith(byteBuffer, byteBuffer2, i2);
    }
}
