package org.kotlincrypto.hash.sha2;

import a.a$$ExternalSyntheticOutline0;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.Intrinsics;
import org.kotlincrypto.bitops.bits.Counter;
import org.kotlincrypto.bitops.endian.Endian;
import org.kotlincrypto.core.digest.Digest;

/* JADX INFO: compiled from: Bit32Digest.kt */
/* JADX INFO: loaded from: classes21.dex */
public abstract class Bit32Digest extends Digest {
    private static final int BLOCK_SIZE = 64;
    private static final Companion Companion = new Companion(0);
    private static final int[] K = {1116352408, 1899447441, -1245643825, -373957723, 961987163, 1508970993, -1841331548, -1424204075, -670586216, 310598401, 607225278, 1426881987, 1925078388, -2132889090, -1680079193, -1046744716, -459576895, -272742522, 264347078, 604807628, 770255983, 1249150122, 1555081692, 1996064986, -1740746414, -1473132947, -1341970488, -1084653625, -958395405, -710438585, 113926993, 338241895, 666307205, 773529912, 1294757372, 1396182291, 1695183700, 1986661051, -2117940946, -1838011259, -1564481375, -1474664885, -1035236496, -949202525, -778901479, -694614492, -200395387, 275423344, 430227734, 506948616, 659060556, 883997877, 958139571, 1322822218, 1537002063, 1747873779, 1955562222, 2024104815, -2067236844, -1933114872, -1866530822, -1538233109, -1090935817, -965641998};
    public final Counter.Bit32 count;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f9628h;
    public final int[] state;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int[] f9629x;

    /* JADX INFO: compiled from: Bit32Digest.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lorg/kotlincrypto/hash/sha2/Bit32Digest$Companion;", "", "<init>", "()V", "BLOCK_SIZE", "", "K", "", "org.kotlincrypto.hash_sha2_jvm"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public Bit32Digest(SHA256 sha256) {
        super(sha256);
        this.f9628h = sha256.f9628h;
        int[] iArr = sha256.f9629x;
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
        Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
        this.f9629x = iArrCopyOf;
        int[] iArr2 = sha256.state;
        int[] iArrCopyOf2 = Arrays.copyOf(iArr2, iArr2.length);
        Intrinsics.checkNotNullExpressionValue(iArrCopyOf2, "copyOf(...)");
        this.state = iArrCopyOf2;
        Counter.Bit32 bit32 = sha256.count;
        bit32.getClass();
        this.count = new Counter.Bit32(bit32);
    }

    public Bit32Digest(int[] iArr) {
        super("SHA-256", 32);
        this.f9628h = iArr;
        this.f9629x = new int[64];
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
        Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
        this.state = iArrCopyOf;
        this.count = new Counter.Bit32();
    }

    @Override // org.kotlincrypto.core.digest.Digest
    public final void compressProtected(int i2, byte[] input) {
        int i3;
        Intrinsics.checkNotNullParameter(input, "input");
        Endian.Big big = Endian.Big.INSTANCE;
        int[] iArr = this.f9629x;
        big.mo23229packUnsafe(0, input, i2, iArr, i2 + 64);
        int i4 = 16;
        while (true) {
            if (i4 >= 64) {
                break;
            }
            int i5 = iArr[i4 - 15];
            int i6 = (i5 >>> 3) ^ (((i5 >>> 7) | (i5 << 25)) ^ ((i5 >>> 18) | (i5 << 14)));
            int i7 = iArr[i4 - 2];
            iArr[i4] = a$$ExternalSyntheticOutline0.m(iArr[i4 - 16], i6, iArr[i4 - 7], (i7 >>> 10) ^ (((i7 >>> 17) | (i7 << 15)) ^ ((i7 >>> 19) | (i7 << 13))));
            i4++;
        }
        int[] iArr2 = K;
        int[] iArr3 = this.state;
        int i8 = iArr3[0];
        int i9 = iArr3[1];
        int i10 = iArr3[2];
        int i11 = iArr3[3];
        int i12 = iArr3[4];
        int i13 = iArr3[5];
        int i14 = iArr3[6];
        int i15 = iArr3[7];
        int i16 = 0;
        for (i3 = 64; i16 < i3; i3 = 64) {
            int i17 = i15 + ((((i12 >>> 6) | (i12 << 26)) ^ ((i12 >>> 11) | (i12 << 21))) ^ ((i12 >>> 25) | (i12 << 7))) + ((i12 & i13) ^ ((~i12) & i14)) + iArr2[i16] + iArr[i16];
            int i18 = i11 + i17;
            int i19 = i17 + ((((i8 >>> 2) | (i8 << 30)) ^ ((i8 >>> 13) | (i8 << 19))) ^ ((i8 >>> 22) | (i8 << 10))) + (((i8 & i9) ^ (i8 & i10)) ^ (i9 & i10));
            i16++;
            int i20 = i9;
            i9 = i8;
            i8 = i19;
            i11 = i10;
            i10 = i20;
            i15 = i14;
            i14 = i13;
            i13 = i12;
            i12 = i18;
        }
        iArr3[0] = iArr3[0] + i8;
        iArr3[1] = iArr3[1] + i9;
        iArr3[2] = iArr3[2] + i10;
        iArr3[3] = iArr3[3] + i11;
        iArr3[4] = iArr3[4] + i12;
        iArr3[5] = iArr3[5] + i13;
        iArr3[6] = iArr3[6] + i14;
        iArr3[7] = iArr3[7] + i15;
        Counter.Bit32 bit32 = this.count;
        int i21 = bit32.lo + bit32.incrementBy;
        bit32.lo = i21;
        if (i21 == 0) {
            bit32.hi++;
        }
    }

    @Override // org.kotlincrypto.core.digest.Digest
    public final void digestIntoProtected(byte[] dest, int i2, byte[] buf, int i3) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Intrinsics.checkNotNullParameter(buf, "buf");
        Counter.Bit32 bit32 = this.count;
        int i4 = bit32.lo;
        int i5 = bit32.hi;
        boolean z2 = i4 < 0;
        int i6 = i4 + i3;
        if (z2 && i6 >= 0) {
            i5++;
        }
        int i7 = i6 << 3;
        int i8 = (i5 << 3) | (i6 >>> 29);
        buf[i3] = -128;
        if (i3 + 1 > 56) {
            compressProtected(0, buf);
            ArraysKt___ArraysJvmKt.fill(buf, (byte) 0, 0, 56);
        }
        Endian.Big big = Endian.Big.INSTANCE;
        big.packUnsafe(i8, 56, buf);
        big.packUnsafe(i7, 60, buf);
        compressProtected(0, buf);
        big.packUnsafe(i2, dest, 0, this.state, this.digestLength / 4);
    }

    @Override // org.kotlincrypto.core.digest.Digest
    public final byte[] digestProtected(int i2, byte[] buf) {
        Intrinsics.checkNotNullParameter(buf, "buf");
        byte[] bArr = new byte[this.digestLength];
        digestIntoProtected(bArr, 0, buf, i2);
        return bArr;
    }

    @Override // org.kotlincrypto.core.digest.Digest
    public final void resetProtected() {
        ArraysKt___ArraysJvmKt.fill$default(this.f9629x, 0, 0, 0, 6, (Object) null);
        ArraysKt___ArraysJvmKt.copyInto$default(this.f9628h, this.state, 0, 0, 0, 14, (Object) null);
        Counter.Bit32 bit32 = this.count;
        bit32.lo = 0;
        bit32.hi = 0;
    }
}
