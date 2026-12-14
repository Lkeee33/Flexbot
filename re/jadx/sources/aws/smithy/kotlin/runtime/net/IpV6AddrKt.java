package aws.smithy.kotlin.runtime.net;

import kotlin.UShort;

/* JADX INFO: compiled from: IpV6Addr.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class IpV6AddrKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ipv6SegmentsToOctets-BGmAo10, reason: not valid java name */
    public static final byte[] m10495ipv6SegmentsToOctetsBGmAo10(short s2, short s3, short s4, short s5, short s6, short s7, short s8, short s9) {
        return new byte[]{(byte) (((s2 & 65535) >>> 8) & 255), (byte) (s2 & 255), (byte) (((s3 & 65535) >>> 8) & 255), (byte) (s3 & 255), (byte) (((s4 & 65535) >>> 8) & 255), (byte) (s4 & 255), (byte) (((s5 & 65535) >>> 8) & 255), (byte) (s5 & 255), (byte) (((s6 & 65535) >>> 8) & 255), (byte) (s6 & 255), (byte) (((s7 & 65535) >>> 8) & 255), (byte) (s7 & 255), (byte) (((s8 & 65535) >>> 8) & 255), (byte) (s8 & 255), (byte) (((s9 & 65535) >>> 8) & 255), (byte) (s9 & 255)};
    }

    private static final short readUShort(byte[] bArr, int i2) {
        if (i2 > bArr.length - 2) {
            throw new IllegalStateException("Check failed.");
        }
        return UShort.m21768constructorimpl((short) ((bArr[i2 + 1] & 255) | ((bArr[i2] & 255) << 8)));
    }

    /* JADX INFO: renamed from: writeUShort-qEOnv9Y, reason: not valid java name */
    private static final void m10496writeUShortqEOnv9Y(byte[] bArr, short s2, int i2) {
        bArr[i2] = (byte) (((65535 & s2) >>> 8) & 255);
        bArr[i2 + 1] = (byte) (s2 & 255);
    }
}
