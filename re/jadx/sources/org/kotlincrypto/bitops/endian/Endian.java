package org.kotlincrypto.bitops.endian;

import androidx.camera.camera2.internal.Camera2CapturePipeline$$ExternalSyntheticOutline0;
import androidx.collection.SieveCache$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.google.common.base.Ascii;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.kotlincrypto.bitops.endian.internal.B0;
import org.kotlincrypto.bitops.endian.internal.Lo;

/* JADX INFO: compiled from: Endian.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00042\u00020\u0001:\u0003\u0005\u0006\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0007\b¨\u0006\t"}, d2 = {"Lorg/kotlincrypto/bitops/endian/Endian;", "", "<init>", "()V", "Companion", "Big", "Little", "Lorg/kotlincrypto/bitops/endian/Endian$Big;", "Lorg/kotlincrypto/bitops/endian/Endian$Little;", "org.kotlincrypto.bitops_endian_jvm"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class Endian {
    private static final Companion Companion = new Companion(0);

    /* JADX INFO: compiled from: Endian.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\n\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u0017\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010\u0016\n\u0002\b\u0004\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\b\u001a\u00020\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0087\b¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\n\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0087\b¢\u0006\u0004\b\n\u0010\u000bJ\u001c\u0010\r\u001a\u00020\f*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0087\b¢\u0006\u0004\b\r\u0010\u000eJ$\u0010\u0011\u001a\u00020\u0004*\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0005H\u0087\b¢\u0006\u0004\b\u0011\u0010\u0012J6\u0010\u0011\u001a\u00020\u0004*\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u0005H\u0087\b¢\u0006\u0004\b\u0011\u0010\u0015J8\u0010\u0011\u001a\u00020\u0004*\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u0005H\u0087\b¢\u0006\u0004\b\u0011\u0010\u0017J4\u0010\u0011\u001a\u00020\u0016*\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005H\u0087\b¢\u0006\u0004\b\u0011\u0010\u0018J$\u0010\u0011\u001a\u00020\u0004*\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0005H\u0087\b¢\u0006\u0004\b\u0011\u0010\u0019J6\u0010\u0011\u001a\u00020\u0004*\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u0005H\u0087\b¢\u0006\u0004\b\u0011\u0010\u001aJ8\u0010\u0011\u001a\u00020\u0004*\u00020\u001b2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u0005H\u0087\b¢\u0006\u0004\b\u0011\u0010\u001cJ4\u0010\u0011\u001a\u00020\u001b*\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u001b2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005H\u0087\b¢\u0006\u0004\b\u0011\u0010\u001dJ$\u0010\u0011\u001a\u00020\u0004*\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0005H\u0087\b¢\u0006\u0004\b\u0011\u0010\u001eJ6\u0010\u0011\u001a\u00020\u0004*\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u0005H\u0087\b¢\u0006\u0004\b\u0011\u0010\u001fJ8\u0010\u0011\u001a\u00020\u0004*\u00020 2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u0005H\u0087\b¢\u0006\u0004\b\u0011\u0010!J4\u0010\u0011\u001a\u00020 *\u00020\u00042\u0006\u0010\u000f\u001a\u00020 2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005H\u0087\b¢\u0006\u0004\b\u0011\u0010\"J$\u0010#\u001a\u00020\u0004*\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0005H\u0087\b¢\u0006\u0004\b#\u0010\u0012J6\u0010#\u001a\u00020\u0004*\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u0005H\u0087\b¢\u0006\u0004\b#\u0010\u0015J8\u0010#\u001a\u00020\u0004*\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u0005H\u0087\b¢\u0006\u0004\b#\u0010\u0017J4\u0010#\u001a\u00020\u0016*\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005H\u0087\b¢\u0006\u0004\b#\u0010\u0018J$\u0010#\u001a\u00020\u0004*\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0005H\u0087\b¢\u0006\u0004\b#\u0010\u0019J6\u0010#\u001a\u00020\u0004*\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u0005H\u0087\b¢\u0006\u0004\b#\u0010\u001aJ8\u0010#\u001a\u00020\u0004*\u00020\u001b2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u0005H\u0087\b¢\u0006\u0004\b#\u0010\u001cJ4\u0010#\u001a\u00020\u001b*\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u001b2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005H\u0087\b¢\u0006\u0004\b#\u0010\u001dJ$\u0010#\u001a\u00020\u0004*\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0005H\u0087\b¢\u0006\u0004\b#\u0010\u001eJ6\u0010#\u001a\u00020\u0004*\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u0005H\u0087\b¢\u0006\u0004\b#\u0010\u001fJ8\u0010#\u001a\u00020\u0004*\u00020 2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u0005H\u0087\b¢\u0006\u0004\b#\u0010!J4\u0010#\u001a\u00020 *\u00020\u00042\u0006\u0010\u000f\u001a\u00020 2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005H\u0087\b¢\u0006\u0004\b#\u0010\"¨\u0006$"}, d2 = {"Lorg/kotlincrypto/bitops/endian/Endian$Big;", "Lorg/kotlincrypto/bitops/endian/Endian;", "<init>", "()V", "", "", TypedValues.CycleType.S_WAVE_OFFSET, "", "beShortAt", "([BI)S", "beIntAt", "([BI)I", "", "beLongAt", "([BI)J", "dest", "destOffset", "bePackInto", "(S[BI)[B", "sourceIndexStart", "sourceIndexEnd", "(S[BIII)[B", "", "([S[BIII)[B", "([B[SIII)[S", "(I[BI)[B", "(I[BIII)[B", "", "([I[BIII)[B", "([B[IIII)[I", "(J[BI)[B", "(J[BIII)[B", "", "([J[BIII)[B", "([B[JIII)[J", "bePackIntoUnsafe", "org.kotlincrypto.bitops_endian_jvm"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Big extends Endian {
        public static final Big INSTANCE = new Big();

        private Big() {
            super(0);
        }

        @JvmStatic
        public static final int beIntAt(byte[] source, int i2) {
            Intrinsics.checkNotNullParameter(source, "<this>");
            INSTANCE.getClass();
            Intrinsics.checkNotNullParameter(source, "source");
            byte bM23233constructorimpl = B0.m23233constructorimpl(source[i2]);
            byte b2 = source[i2 + 1];
            byte b3 = source[i2 + 2];
            return (source[i2 + 3] & 255) | (bM23233constructorimpl << Ascii.CAN) | ((b2 & 255) << 16) | ((b3 & 255) << 8);
        }

        @JvmStatic
        public static final long beLongAt(byte[] source, int i2) {
            Intrinsics.checkNotNullParameter(source, "<this>");
            INSTANCE.getClass();
            Intrinsics.checkNotNullParameter(source, "source");
            byte bM23233constructorimpl = B0.m23233constructorimpl(source[i2]);
            byte b2 = source[i2 + 1];
            byte b3 = source[i2 + 2];
            byte b4 = source[i2 + 3];
            byte b5 = source[i2 + 4];
            byte b6 = source[i2 + 5];
            byte b7 = source[i2 + 6];
            return (((long) Lo.m23239constructorimpl((source[i2 + 7] & 255) | (B0.m23233constructorimpl(b5) << Ascii.CAN) | ((b6 & 255) << 16) | ((b7 & 255) << 8))) & 4294967295L) | ((((long) ((((bM23233constructorimpl << Ascii.CAN) | ((b2 & 255) << 16)) | ((b3 & 255) << 8)) | (b4 & 255))) & 4294967295L) << 32);
        }

        @JvmStatic
        public static final byte[] bePackInto(int i2, byte[] dest, int i3) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            return INSTANCE.pack(i2, i3, dest);
        }

        @JvmStatic
        public static final byte[] bePackInto(int i2, byte[] dest, int i3, int i4, int i5) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            return INSTANCE.pack(i2, i3, i4, i5, dest);
        }

        @JvmStatic
        public static final byte[] bePackInto(long j2, byte[] dest, int i2) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            return INSTANCE.pack(j2, i2, dest);
        }

        @JvmStatic
        public static final byte[] bePackInto(long j2, byte[] dest, int i2, int i3, int i4) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            return INSTANCE.pack(j2, dest, i2, i3, i4);
        }

        @JvmStatic
        public static final byte[] bePackInto(short s2, byte[] dest, int i2) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            return INSTANCE.pack(s2, dest, i2);
        }

        @JvmStatic
        public static final byte[] bePackInto(short s2, byte[] dest, int i2, int i3, int i4) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            return INSTANCE.pack(s2, dest, i2, i3, i4);
        }

        @JvmStatic
        public static final byte[] bePackInto(int[] iArr, byte[] dest, int i2, int i3, int i4) {
            Intrinsics.checkNotNullParameter(iArr, "<this>");
            Intrinsics.checkNotNullParameter(dest, "dest");
            return INSTANCE.pack(i2, dest, i3, iArr, i4);
        }

        @JvmStatic
        public static final byte[] bePackInto(long[] jArr, byte[] dest, int i2, int i3, int i4) {
            Intrinsics.checkNotNullParameter(jArr, "<this>");
            Intrinsics.checkNotNullParameter(dest, "dest");
            return INSTANCE.pack(i2, dest, i3, jArr, i4);
        }

        @JvmStatic
        public static final byte[] bePackInto(short[] sArr, byte[] dest, int i2, int i3, int i4) {
            Intrinsics.checkNotNullParameter(sArr, "<this>");
            Intrinsics.checkNotNullParameter(dest, "dest");
            return INSTANCE.pack(dest, i2, sArr, i3, i4);
        }

        @JvmStatic
        public static final int[] bePackInto(byte[] bArr, int[] dest, int i2, int i3, int i4) {
            Intrinsics.checkNotNullParameter(bArr, "<this>");
            Intrinsics.checkNotNullParameter(dest, "dest");
            return INSTANCE.m23226pack(i2, bArr, i3, dest, i4);
        }

        @JvmStatic
        public static final long[] bePackInto(byte[] bArr, long[] dest, int i2, int i3, int i4) {
            Intrinsics.checkNotNullParameter(bArr, "<this>");
            Intrinsics.checkNotNullParameter(dest, "dest");
            return INSTANCE.m23227pack(i2, bArr, i3, dest, i4);
        }

        @JvmStatic
        public static final short[] bePackInto(byte[] bArr, short[] dest, int i2, int i3, int i4) {
            Intrinsics.checkNotNullParameter(bArr, "<this>");
            Intrinsics.checkNotNullParameter(dest, "dest");
            return INSTANCE.m23228pack(bArr, i2, dest, i3, i4);
        }

        public static /* synthetic */ byte[] bePackInto$default(int i2, byte[] dest, int i3, int i4, int i5, int i6, Object obj) {
            if ((i6 & 8) != 0) {
                i5 = 4;
            }
            Intrinsics.checkNotNullParameter(dest, "dest");
            return INSTANCE.pack(i2, i3, i4, i5, dest);
        }

        public static /* synthetic */ byte[] bePackInto$default(long j2, byte[] dest, int i2, int i3, int i4, int i5, Object obj) {
            int i6 = (i5 & 8) != 0 ? 8 : i4;
            Intrinsics.checkNotNullParameter(dest, "dest");
            return INSTANCE.pack(j2, dest, i2, i3, i6);
        }

        public static /* synthetic */ byte[] bePackInto$default(short s2, byte[] dest, int i2, int i3, int i4, int i5, Object obj) {
            if ((i5 & 8) != 0) {
                i4 = 2;
            }
            Intrinsics.checkNotNullParameter(dest, "dest");
            return INSTANCE.pack(s2, dest, i2, i3, i4);
        }

        public static /* synthetic */ byte[] bePackInto$default(int[] iArr, byte[] dest, int i2, int i3, int i4, int i5, Object obj) {
            if ((i5 & 4) != 0) {
                i3 = 0;
            }
            int i6 = i3;
            if ((i5 & 8) != 0) {
                i4 = iArr.length;
            }
            Intrinsics.checkNotNullParameter(iArr, "<this>");
            Intrinsics.checkNotNullParameter(dest, "dest");
            return INSTANCE.pack(i2, dest, i6, iArr, i4);
        }

        public static /* synthetic */ byte[] bePackInto$default(long[] jArr, byte[] dest, int i2, int i3, int i4, int i5, Object obj) {
            if ((i5 & 4) != 0) {
                i3 = 0;
            }
            int i6 = i3;
            if ((i5 & 8) != 0) {
                i4 = jArr.length;
            }
            Intrinsics.checkNotNullParameter(jArr, "<this>");
            Intrinsics.checkNotNullParameter(dest, "dest");
            return INSTANCE.pack(i2, dest, i6, jArr, i4);
        }

        public static /* synthetic */ byte[] bePackInto$default(short[] sArr, byte[] dest, int i2, int i3, int i4, int i5, Object obj) {
            if ((i5 & 4) != 0) {
                i3 = 0;
            }
            int i6 = i3;
            if ((i5 & 8) != 0) {
                i4 = sArr.length;
            }
            Intrinsics.checkNotNullParameter(sArr, "<this>");
            Intrinsics.checkNotNullParameter(dest, "dest");
            return INSTANCE.pack(dest, i2, sArr, i6, i4);
        }

        @JvmStatic
        public static final byte[] bePackIntoUnsafe(int i2, byte[] dest, int i3) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            INSTANCE.packUnsafe(i2, i3, dest);
            return dest;
        }

        @JvmStatic
        public static final byte[] bePackIntoUnsafe(int i2, byte[] dest, int i3, int i4, int i5) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            INSTANCE.packUnsafe(i2, i3, i4, i5, dest);
            return dest;
        }

        @JvmStatic
        public static final byte[] bePackIntoUnsafe(long j2, byte[] dest, int i2) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            INSTANCE.packUnsafe(j2, i2, dest);
            return dest;
        }

        @JvmStatic
        public static final byte[] bePackIntoUnsafe(long j2, byte[] dest, int i2, int i3, int i4) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            INSTANCE.packUnsafe(j2, dest, i2, i3, i4);
            return dest;
        }

        @JvmStatic
        public static final byte[] bePackIntoUnsafe(short s2, byte[] dest, int i2) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            INSTANCE.packUnsafe(s2, dest, i2);
            return dest;
        }

        @JvmStatic
        public static final byte[] bePackIntoUnsafe(short s2, byte[] dest, int i2, int i3, int i4) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            INSTANCE.packUnsafe(s2, dest, i2, i3, i4);
            return dest;
        }

        @JvmStatic
        public static final byte[] bePackIntoUnsafe(int[] iArr, byte[] dest, int i2, int i3, int i4) {
            Intrinsics.checkNotNullParameter(iArr, "<this>");
            Intrinsics.checkNotNullParameter(dest, "dest");
            INSTANCE.packUnsafe(i2, dest, i3, iArr, i4);
            return dest;
        }

        @JvmStatic
        public static final byte[] bePackIntoUnsafe(long[] jArr, byte[] dest, int i2, int i3, int i4) {
            Intrinsics.checkNotNullParameter(jArr, "<this>");
            Intrinsics.checkNotNullParameter(dest, "dest");
            INSTANCE.packUnsafe(i2, dest, i3, jArr, i4);
            return dest;
        }

        @JvmStatic
        public static final byte[] bePackIntoUnsafe(short[] sArr, byte[] dest, int i2, int i3, int i4) {
            Intrinsics.checkNotNullParameter(sArr, "<this>");
            Intrinsics.checkNotNullParameter(dest, "dest");
            INSTANCE.packUnsafe(dest, i2, sArr, i3, i4);
            return dest;
        }

        @JvmStatic
        public static final int[] bePackIntoUnsafe(byte[] bArr, int[] dest, int i2, int i3, int i4) {
            Intrinsics.checkNotNullParameter(bArr, "<this>");
            Intrinsics.checkNotNullParameter(dest, "dest");
            INSTANCE.mo23229packUnsafe(i2, bArr, i3, dest, i4);
            return dest;
        }

        @JvmStatic
        public static final long[] bePackIntoUnsafe(byte[] bArr, long[] dest, int i2, int i3, int i4) {
            Intrinsics.checkNotNullParameter(bArr, "<this>");
            Intrinsics.checkNotNullParameter(dest, "dest");
            INSTANCE.mo23230packUnsafe(i2, bArr, i3, dest, i4);
            return dest;
        }

        @JvmStatic
        public static final short[] bePackIntoUnsafe(byte[] bArr, short[] dest, int i2, int i3, int i4) {
            Intrinsics.checkNotNullParameter(bArr, "<this>");
            Intrinsics.checkNotNullParameter(dest, "dest");
            INSTANCE.mo23231packUnsafe(bArr, i2, dest, i3, i4);
            return dest;
        }

        public static /* synthetic */ byte[] bePackIntoUnsafe$default(int i2, byte[] dest, int i3, int i4, int i5, int i6, Object obj) {
            if ((i6 & 8) != 0) {
                i5 = 4;
            }
            Intrinsics.checkNotNullParameter(dest, "dest");
            INSTANCE.packUnsafe(i2, i3, i4, i5, dest);
            return dest;
        }

        public static /* synthetic */ byte[] bePackIntoUnsafe$default(long j2, byte[] dest, int i2, int i3, int i4, int i5, Object obj) {
            int i6 = (i5 & 8) != 0 ? 8 : i4;
            Intrinsics.checkNotNullParameter(dest, "dest");
            INSTANCE.packUnsafe(j2, dest, i2, i3, i6);
            return dest;
        }

        public static /* synthetic */ byte[] bePackIntoUnsafe$default(short s2, byte[] dest, int i2, int i3, int i4, int i5, Object obj) {
            if ((i5 & 8) != 0) {
                i4 = 2;
            }
            Intrinsics.checkNotNullParameter(dest, "dest");
            INSTANCE.packUnsafe(s2, dest, i2, i3, i4);
            return dest;
        }

        public static /* synthetic */ byte[] bePackIntoUnsafe$default(int[] iArr, byte[] dest, int i2, int i3, int i4, int i5, Object obj) {
            if ((i5 & 4) != 0) {
                i3 = 0;
            }
            int i6 = i3;
            if ((i5 & 8) != 0) {
                i4 = iArr.length;
            }
            Intrinsics.checkNotNullParameter(iArr, "<this>");
            Intrinsics.checkNotNullParameter(dest, "dest");
            INSTANCE.packUnsafe(i2, dest, i6, iArr, i4);
            return dest;
        }

        public static /* synthetic */ byte[] bePackIntoUnsafe$default(long[] jArr, byte[] dest, int i2, int i3, int i4, int i5, Object obj) {
            if ((i5 & 4) != 0) {
                i3 = 0;
            }
            int i6 = i3;
            if ((i5 & 8) != 0) {
                i4 = jArr.length;
            }
            Intrinsics.checkNotNullParameter(jArr, "<this>");
            Intrinsics.checkNotNullParameter(dest, "dest");
            INSTANCE.packUnsafe(i2, dest, i6, jArr, i4);
            return dest;
        }

        public static /* synthetic */ byte[] bePackIntoUnsafe$default(short[] sArr, byte[] dest, int i2, int i3, int i4, int i5, Object obj) {
            if ((i5 & 4) != 0) {
                i3 = 0;
            }
            int i6 = i3;
            if ((i5 & 8) != 0) {
                i4 = sArr.length;
            }
            Intrinsics.checkNotNullParameter(sArr, "<this>");
            Intrinsics.checkNotNullParameter(dest, "dest");
            INSTANCE.packUnsafe(dest, i2, sArr, i6, i4);
            return dest;
        }

        @JvmStatic
        public static final short beShortAt(byte[] source, int i2) {
            Intrinsics.checkNotNullParameter(source, "<this>");
            INSTANCE.getClass();
            Intrinsics.checkNotNullParameter(source, "source");
            byte bM23233constructorimpl = B0.m23233constructorimpl(source[i2]);
            return (short) ((source[i2 + 1] & 255) | ((bM23233constructorimpl & 255) << 8));
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Big);
        }

        public final int hashCode() {
            return -615978727;
        }

        @Override // org.kotlincrypto.bitops.endian.Endian
        public final byte[] packUnsafe(int i2, int i3, int i4, int i5, byte[] dest) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            if (i5 == 4 && i4 == 0) {
                dest[i3] = (byte) (i2 >>> 24);
                dest[i3 + 1] = (byte) (i2 >>> 16);
                dest[i3 + 2] = (byte) (i2 >>> 8);
                dest[i3 + 3] = (byte) i2;
                return dest;
            }
            while (i4 < i5) {
                dest[i3] = (byte) (i2 >>> (24 - (i4 * 8)));
                i4++;
                i3++;
            }
            return dest;
        }

        @Override // org.kotlincrypto.bitops.endian.Endian
        public final byte[] packUnsafe(int i2, int i3, byte[] dest) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest[i3] = (byte) (i2 >>> 24);
            dest[i3 + 1] = (byte) (i2 >>> 16);
            dest[i3 + 2] = (byte) (i2 >>> 8);
            dest[i3 + 3] = (byte) i2;
            return dest;
        }

        @Override // org.kotlincrypto.bitops.endian.Endian
        public final byte[] packUnsafe(int i2, byte[] dest, int i3, int[] source, int i4) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(dest, "dest");
            while (i3 < i4) {
                int i5 = i3 + 1;
                int i6 = source[i3];
                dest[i2] = (byte) (i6 >>> 24);
                dest[i2 + 1] = (byte) (i6 >>> 16);
                dest[i2 + 2] = (byte) (i6 >>> 8);
                dest[i2 + 3] = (byte) i6;
                i2 += 4;
                i3 = i5;
            }
            return dest;
        }

        @Override // org.kotlincrypto.bitops.endian.Endian
        public final byte[] packUnsafe(int i2, byte[] dest, int i3, long[] source, int i4) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(dest, "dest");
            while (i3 < i4) {
                long j2 = source[i3];
                dest[i2] = (byte) (j2 >>> 56);
                dest[i2 + 1] = (byte) (j2 >>> 48);
                dest[i2 + 2] = (byte) (j2 >>> 40);
                dest[i2 + 3] = (byte) (j2 >>> 32);
                dest[i2 + 4] = (byte) (j2 >>> 24);
                dest[i2 + 5] = (byte) (j2 >>> 16);
                dest[i2 + 6] = (byte) (j2 >>> 8);
                dest[i2 + 7] = (byte) j2;
                i2 += 8;
                i3++;
            }
            return dest;
        }

        @Override // org.kotlincrypto.bitops.endian.Endian
        public final byte[] packUnsafe(long j2, int i2, byte[] dest) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest[i2] = (byte) (j2 >>> 56);
            dest[i2 + 1] = (byte) (j2 >>> 48);
            dest[i2 + 2] = (byte) (j2 >>> 40);
            dest[i2 + 3] = (byte) (j2 >>> 32);
            dest[i2 + 4] = (byte) (j2 >>> 24);
            dest[i2 + 5] = (byte) (j2 >>> 16);
            dest[i2 + 6] = (byte) (j2 >>> 8);
            dest[i2 + 7] = (byte) j2;
            return dest;
        }

        @Override // org.kotlincrypto.bitops.endian.Endian
        public final byte[] packUnsafe(long j2, byte[] dest, int i2, int i3, int i4) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            if (i4 != 8 || i3 != 0) {
                while (i3 < i4) {
                    dest[i2] = (byte) (j2 >>> (56 - (i3 * 8)));
                    i3++;
                    i2++;
                }
                return dest;
            }
            dest[i2] = (byte) (j2 >>> 56);
            dest[i2 + 1] = (byte) (j2 >>> 48);
            dest[i2 + 2] = (byte) (j2 >>> 40);
            dest[i2 + 3] = (byte) (j2 >>> 32);
            dest[i2 + 4] = (byte) (j2 >>> 24);
            dest[i2 + 5] = (byte) (j2 >>> 16);
            dest[i2 + 6] = (byte) (j2 >>> 8);
            dest[i2 + 7] = (byte) j2;
            return dest;
        }

        @Override // org.kotlincrypto.bitops.endian.Endian
        public final byte[] packUnsafe(short s2, byte[] dest, int i2) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest[i2] = (byte) (s2 >>> 8);
            dest[i2 + 1] = (byte) s2;
            return dest;
        }

        @Override // org.kotlincrypto.bitops.endian.Endian
        public final byte[] packUnsafe(short s2, byte[] dest, int i2, int i3, int i4) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            if (i4 == 2 && i3 == 0) {
                dest[i2] = (byte) (s2 >>> 8);
                dest[i2 + 1] = (byte) s2;
                return dest;
            }
            while (i3 < i4) {
                dest[i2] = (byte) (s2 >>> (8 - (i3 * 8)));
                i3++;
                i2++;
            }
            return dest;
        }

        @Override // org.kotlincrypto.bitops.endian.Endian
        public final byte[] packUnsafe(byte[] dest, int i2, short[] source, int i3, int i4) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(dest, "dest");
            while (i3 < i4) {
                int i5 = i3 + 1;
                short s2 = source[i3];
                dest[i2] = (byte) (s2 >>> 8);
                dest[i2 + 1] = (byte) s2;
                i2 += 2;
                i3 = i5;
            }
            return dest;
        }

        @Override // org.kotlincrypto.bitops.endian.Endian
        /* JADX INFO: renamed from: packUnsafe */
        public final int[] mo23229packUnsafe(int i2, byte[] source, int i3, int[] dest, int i4) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(dest, "dest");
            while (i3 < i4) {
                dest[i2] = (B0.m23233constructorimpl(source[i3]) << Ascii.CAN) | ((source[i3 + 1] & 255) << 16) | ((source[i3 + 2] & 255) << 8) | (source[i3 + 3] & 255);
                i3 += 4;
                i2++;
            }
            return dest;
        }

        @Override // org.kotlincrypto.bitops.endian.Endian
        /* JADX INFO: renamed from: packUnsafe */
        public final long[] mo23230packUnsafe(int i2, byte[] source, int i3, long[] dest, int i4) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(dest, "dest");
            while (i3 < i4) {
                dest[i2] = ((((long) ((((B0.m23233constructorimpl(source[i3]) << Ascii.CAN) | ((source[i3 + 1] & 255) << 16)) | ((source[i3 + 2] & 255) << 8)) | (source[i3 + 3] & 255))) & 4294967295L) << 32) | (4294967295L & ((long) Lo.m23239constructorimpl((B0.m23233constructorimpl(source[i3 + 4]) << Ascii.CAN) | ((source[i3 + 5] & 255) << 16) | ((source[i3 + 6] & 255) << 8) | (source[i3 + 7] & 255))));
                i3 += 8;
                i2++;
            }
            return dest;
        }

        @Override // org.kotlincrypto.bitops.endian.Endian
        /* JADX INFO: renamed from: packUnsafe */
        public final short[] mo23231packUnsafe(byte[] source, int i2, short[] dest, int i3, int i4) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(dest, "dest");
            while (i3 < i4) {
                dest[i2] = (short) (((B0.m23233constructorimpl(source[i3]) & 255) << 8) | (source[i3 + 1] & 255));
                i3 += 2;
                i2++;
            }
            return dest;
        }
    }

    /* JADX INFO: compiled from: Endian.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lorg/kotlincrypto/bitops/endian/Endian$Companion;", "", "<init>", "()V", "org.kotlincrypto.bitops_endian_jvm"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        public static final void access$checkPackParameters(Companion companion, int i2, int i3, int i4, int i5, int i6, int i7) {
            companion.getClass();
            if (i6 < 0 || i7 > i5) {
                throw new IndexOutOfBoundsException(SieveCache$$ExternalSyntheticOutline0.m(Camera2CapturePipeline$$ExternalSyntheticOutline0.m("sourceByteIndexStart[", i6, "], sourceByteIndexEnd[", i7, "], sourceByteAvailability["), i5, AbstractJsonLexerKt.END_LIST));
            }
            if (i3 < 0 || i4 > i2) {
                throw new IndexOutOfBoundsException(SieveCache$$ExternalSyntheticOutline0.m(Camera2CapturePipeline$$ExternalSyntheticOutline0.m("destByteIndexStart[", i3, "], destByteIndexEnd[", i4, "], destByteCapacity["), i2, AbstractJsonLexerKt.END_LIST));
            }
            if (i6 > i7) {
                throw new IllegalArgumentException("sourceByteIndexStart[" + i6 + "] > sourceByteIndexEnd[" + i7 + AbstractJsonLexerKt.END_LIST);
            }
            if (i3 > i4) {
                throw new IllegalArgumentException("destByteIndexStart[" + i3 + "] > destByteIndexEnd[" + i4 + AbstractJsonLexerKt.END_LIST);
            }
            if (i4 - i3 >= i7 - i6) {
                return;
            }
            StringBuilder sbM = Camera2CapturePipeline$$ExternalSyntheticOutline0.m("Not enough room in destination. destByteIndexStart[", i3, "], destByteIndexEnd[", i4, "], sourceByteIndexStart[");
            sbM.append(i6);
            sbM.append("], sourceByteIndexEnd[");
            sbM.append(i7);
            sbM.append(AbstractJsonLexerKt.END_LIST);
            throw new IndexOutOfBoundsException(sbM.toString());
        }

        public static final void access$checkSourceRemainder(Companion companion, int i2, int i3, int i4) {
            companion.getClass();
            if ((i3 - i2) % i4 != 0) {
                throw new IndexOutOfBoundsException(j$a$$ExternalSyntheticOutline1.m(i4, "Invalid remainder. Source indices must be a factor of "));
            }
        }
    }

    /* JADX INFO: compiled from: Endian.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\n\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u0017\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010\u0016\n\u0002\b\u0004\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\b\u001a\u00020\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0087\b¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\n\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0087\b¢\u0006\u0004\b\n\u0010\u000bJ\u001c\u0010\r\u001a\u00020\f*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0087\b¢\u0006\u0004\b\r\u0010\u000eJ$\u0010\u0011\u001a\u00020\u0004*\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0005H\u0087\b¢\u0006\u0004\b\u0011\u0010\u0012J6\u0010\u0011\u001a\u00020\u0004*\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u0005H\u0087\b¢\u0006\u0004\b\u0011\u0010\u0015J8\u0010\u0011\u001a\u00020\u0004*\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u0005H\u0087\b¢\u0006\u0004\b\u0011\u0010\u0017J4\u0010\u0011\u001a\u00020\u0016*\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005H\u0087\b¢\u0006\u0004\b\u0011\u0010\u0018J$\u0010\u0011\u001a\u00020\u0004*\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0005H\u0087\b¢\u0006\u0004\b\u0011\u0010\u0019J6\u0010\u0011\u001a\u00020\u0004*\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u0005H\u0087\b¢\u0006\u0004\b\u0011\u0010\u001aJ8\u0010\u0011\u001a\u00020\u0004*\u00020\u001b2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u0005H\u0087\b¢\u0006\u0004\b\u0011\u0010\u001cJ4\u0010\u0011\u001a\u00020\u001b*\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u001b2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005H\u0087\b¢\u0006\u0004\b\u0011\u0010\u001dJ$\u0010\u0011\u001a\u00020\u0004*\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0005H\u0087\b¢\u0006\u0004\b\u0011\u0010\u001eJ6\u0010\u0011\u001a\u00020\u0004*\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u0005H\u0087\b¢\u0006\u0004\b\u0011\u0010\u001fJ8\u0010\u0011\u001a\u00020\u0004*\u00020 2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u0005H\u0087\b¢\u0006\u0004\b\u0011\u0010!J4\u0010\u0011\u001a\u00020 *\u00020\u00042\u0006\u0010\u000f\u001a\u00020 2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005H\u0087\b¢\u0006\u0004\b\u0011\u0010\"J$\u0010#\u001a\u00020\u0004*\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0005H\u0087\b¢\u0006\u0004\b#\u0010\u0012J6\u0010#\u001a\u00020\u0004*\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u0005H\u0087\b¢\u0006\u0004\b#\u0010\u0015J8\u0010#\u001a\u00020\u0004*\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u0005H\u0087\b¢\u0006\u0004\b#\u0010\u0017J4\u0010#\u001a\u00020\u0016*\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005H\u0087\b¢\u0006\u0004\b#\u0010\u0018J$\u0010#\u001a\u00020\u0004*\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0005H\u0087\b¢\u0006\u0004\b#\u0010\u0019J6\u0010#\u001a\u00020\u0004*\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u0005H\u0087\b¢\u0006\u0004\b#\u0010\u001aJ8\u0010#\u001a\u00020\u0004*\u00020\u001b2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u0005H\u0087\b¢\u0006\u0004\b#\u0010\u001cJ4\u0010#\u001a\u00020\u001b*\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u001b2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005H\u0087\b¢\u0006\u0004\b#\u0010\u001dJ$\u0010#\u001a\u00020\u0004*\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0005H\u0087\b¢\u0006\u0004\b#\u0010\u001eJ6\u0010#\u001a\u00020\u0004*\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u0005H\u0087\b¢\u0006\u0004\b#\u0010\u001fJ8\u0010#\u001a\u00020\u0004*\u00020 2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u0005H\u0087\b¢\u0006\u0004\b#\u0010!J4\u0010#\u001a\u00020 *\u00020\u00042\u0006\u0010\u000f\u001a\u00020 2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005H\u0087\b¢\u0006\u0004\b#\u0010\"¨\u0006$"}, d2 = {"Lorg/kotlincrypto/bitops/endian/Endian$Little;", "Lorg/kotlincrypto/bitops/endian/Endian;", "<init>", "()V", "", "", TypedValues.CycleType.S_WAVE_OFFSET, "", "leShortAt", "([BI)S", "leIntAt", "([BI)I", "", "leLongAt", "([BI)J", "dest", "destOffset", "lePackInto", "(S[BI)[B", "sourceIndexStart", "sourceIndexEnd", "(S[BIII)[B", "", "([S[BIII)[B", "([B[SIII)[S", "(I[BI)[B", "(I[BIII)[B", "", "([I[BIII)[B", "([B[IIII)[I", "(J[BI)[B", "(J[BIII)[B", "", "([J[BIII)[B", "([B[JIII)[J", "lePackIntoUnsafe", "org.kotlincrypto.bitops_endian_jvm"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Little extends Endian {
        public static final Little INSTANCE = new Little();

        private Little() {
            super(0);
        }

        @JvmStatic
        public static final int leIntAt(byte[] source, int i2) {
            Intrinsics.checkNotNullParameter(source, "<this>");
            INSTANCE.getClass();
            Intrinsics.checkNotNullParameter(source, "source");
            byte bM23233constructorimpl = B0.m23233constructorimpl(source[i2]);
            byte b2 = source[i2 + 1];
            byte b3 = source[i2 + 2];
            return (source[i2 + 3] << Ascii.CAN) | (bM23233constructorimpl & 255) | ((b2 & 255) << 8) | ((b3 & 255) << 16);
        }

        @JvmStatic
        public static final long leLongAt(byte[] source, int i2) {
            Intrinsics.checkNotNullParameter(source, "<this>");
            INSTANCE.getClass();
            Intrinsics.checkNotNullParameter(source, "source");
            byte bM23233constructorimpl = B0.m23233constructorimpl(source[i2]);
            byte b2 = source[i2 + 1];
            byte b3 = source[i2 + 2];
            byte b4 = source[i2 + 3];
            byte b5 = source[i2 + 4];
            byte b6 = source[i2 + 5];
            byte b7 = source[i2 + 6];
            byte b8 = source[i2 + 7];
            int iM23239constructorimpl = Lo.m23239constructorimpl((bM23233constructorimpl & 255) | ((b2 & 255) << 8) | ((b3 & 255) << 16) | (b4 << Ascii.CAN));
            return (((long) iM23239constructorimpl) & 4294967295L) | ((((long) ((b8 << Ascii.CAN) | (((B0.m23233constructorimpl(b5) & 255) | ((b6 & 255) << 8)) | ((b7 & 255) << 16)))) & 4294967295L) << 32);
        }

        @JvmStatic
        public static final byte[] lePackInto(int i2, byte[] dest, int i3) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            return INSTANCE.pack(i2, i3, dest);
        }

        @JvmStatic
        public static final byte[] lePackInto(int i2, byte[] dest, int i3, int i4, int i5) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            return INSTANCE.pack(i2, i3, i4, i5, dest);
        }

        @JvmStatic
        public static final byte[] lePackInto(long j2, byte[] dest, int i2) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            return INSTANCE.pack(j2, i2, dest);
        }

        @JvmStatic
        public static final byte[] lePackInto(long j2, byte[] dest, int i2, int i3, int i4) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            return INSTANCE.pack(j2, dest, i2, i3, i4);
        }

        @JvmStatic
        public static final byte[] lePackInto(short s2, byte[] dest, int i2) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            return INSTANCE.pack(s2, dest, i2);
        }

        @JvmStatic
        public static final byte[] lePackInto(short s2, byte[] dest, int i2, int i3, int i4) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            return INSTANCE.pack(s2, dest, i2, i3, i4);
        }

        @JvmStatic
        public static final byte[] lePackInto(int[] iArr, byte[] dest, int i2, int i3, int i4) {
            Intrinsics.checkNotNullParameter(iArr, "<this>");
            Intrinsics.checkNotNullParameter(dest, "dest");
            return INSTANCE.pack(i2, dest, i3, iArr, i4);
        }

        @JvmStatic
        public static final byte[] lePackInto(long[] jArr, byte[] dest, int i2, int i3, int i4) {
            Intrinsics.checkNotNullParameter(jArr, "<this>");
            Intrinsics.checkNotNullParameter(dest, "dest");
            return INSTANCE.pack(i2, dest, i3, jArr, i4);
        }

        @JvmStatic
        public static final byte[] lePackInto(short[] sArr, byte[] dest, int i2, int i3, int i4) {
            Intrinsics.checkNotNullParameter(sArr, "<this>");
            Intrinsics.checkNotNullParameter(dest, "dest");
            return INSTANCE.pack(dest, i2, sArr, i3, i4);
        }

        @JvmStatic
        public static final int[] lePackInto(byte[] bArr, int[] dest, int i2, int i3, int i4) {
            Intrinsics.checkNotNullParameter(bArr, "<this>");
            Intrinsics.checkNotNullParameter(dest, "dest");
            return INSTANCE.m23226pack(i2, bArr, i3, dest, i4);
        }

        @JvmStatic
        public static final long[] lePackInto(byte[] bArr, long[] dest, int i2, int i3, int i4) {
            Intrinsics.checkNotNullParameter(bArr, "<this>");
            Intrinsics.checkNotNullParameter(dest, "dest");
            return INSTANCE.m23227pack(i2, bArr, i3, dest, i4);
        }

        @JvmStatic
        public static final short[] lePackInto(byte[] bArr, short[] dest, int i2, int i3, int i4) {
            Intrinsics.checkNotNullParameter(bArr, "<this>");
            Intrinsics.checkNotNullParameter(dest, "dest");
            return INSTANCE.m23228pack(bArr, i2, dest, i3, i4);
        }

        public static /* synthetic */ byte[] lePackInto$default(int i2, byte[] dest, int i3, int i4, int i5, int i6, Object obj) {
            if ((i6 & 8) != 0) {
                i5 = 4;
            }
            Intrinsics.checkNotNullParameter(dest, "dest");
            return INSTANCE.pack(i2, i3, i4, i5, dest);
        }

        public static /* synthetic */ byte[] lePackInto$default(long j2, byte[] dest, int i2, int i3, int i4, int i5, Object obj) {
            int i6 = (i5 & 8) != 0 ? 8 : i4;
            Intrinsics.checkNotNullParameter(dest, "dest");
            return INSTANCE.pack(j2, dest, i2, i3, i6);
        }

        public static /* synthetic */ byte[] lePackInto$default(short s2, byte[] dest, int i2, int i3, int i4, int i5, Object obj) {
            if ((i5 & 8) != 0) {
                i4 = 2;
            }
            Intrinsics.checkNotNullParameter(dest, "dest");
            return INSTANCE.pack(s2, dest, i2, i3, i4);
        }

        public static /* synthetic */ byte[] lePackInto$default(int[] iArr, byte[] dest, int i2, int i3, int i4, int i5, Object obj) {
            if ((i5 & 4) != 0) {
                i3 = 0;
            }
            int i6 = i3;
            if ((i5 & 8) != 0) {
                i4 = iArr.length;
            }
            Intrinsics.checkNotNullParameter(iArr, "<this>");
            Intrinsics.checkNotNullParameter(dest, "dest");
            return INSTANCE.pack(i2, dest, i6, iArr, i4);
        }

        public static /* synthetic */ byte[] lePackInto$default(long[] jArr, byte[] dest, int i2, int i3, int i4, int i5, Object obj) {
            if ((i5 & 4) != 0) {
                i3 = 0;
            }
            int i6 = i3;
            if ((i5 & 8) != 0) {
                i4 = jArr.length;
            }
            Intrinsics.checkNotNullParameter(jArr, "<this>");
            Intrinsics.checkNotNullParameter(dest, "dest");
            return INSTANCE.pack(i2, dest, i6, jArr, i4);
        }

        public static /* synthetic */ byte[] lePackInto$default(short[] sArr, byte[] dest, int i2, int i3, int i4, int i5, Object obj) {
            if ((i5 & 4) != 0) {
                i3 = 0;
            }
            int i6 = i3;
            if ((i5 & 8) != 0) {
                i4 = sArr.length;
            }
            Intrinsics.checkNotNullParameter(sArr, "<this>");
            Intrinsics.checkNotNullParameter(dest, "dest");
            return INSTANCE.pack(dest, i2, sArr, i6, i4);
        }

        @JvmStatic
        public static final byte[] lePackIntoUnsafe(int i2, byte[] dest, int i3) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            INSTANCE.packUnsafe(i2, i3, dest);
            return dest;
        }

        @JvmStatic
        public static final byte[] lePackIntoUnsafe(int i2, byte[] dest, int i3, int i4, int i5) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            INSTANCE.packUnsafe(i2, i3, i4, i5, dest);
            return dest;
        }

        @JvmStatic
        public static final byte[] lePackIntoUnsafe(long j2, byte[] dest, int i2) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            INSTANCE.packUnsafe(j2, i2, dest);
            return dest;
        }

        @JvmStatic
        public static final byte[] lePackIntoUnsafe(long j2, byte[] dest, int i2, int i3, int i4) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            INSTANCE.packUnsafe(j2, dest, i2, i3, i4);
            return dest;
        }

        @JvmStatic
        public static final byte[] lePackIntoUnsafe(short s2, byte[] dest, int i2) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            INSTANCE.packUnsafe(s2, dest, i2);
            return dest;
        }

        @JvmStatic
        public static final byte[] lePackIntoUnsafe(short s2, byte[] dest, int i2, int i3, int i4) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            INSTANCE.packUnsafe(s2, dest, i2, i3, i4);
            return dest;
        }

        @JvmStatic
        public static final byte[] lePackIntoUnsafe(int[] iArr, byte[] dest, int i2, int i3, int i4) {
            Intrinsics.checkNotNullParameter(iArr, "<this>");
            Intrinsics.checkNotNullParameter(dest, "dest");
            INSTANCE.packUnsafe(i2, dest, i3, iArr, i4);
            return dest;
        }

        @JvmStatic
        public static final byte[] lePackIntoUnsafe(long[] jArr, byte[] dest, int i2, int i3, int i4) {
            Intrinsics.checkNotNullParameter(jArr, "<this>");
            Intrinsics.checkNotNullParameter(dest, "dest");
            INSTANCE.packUnsafe(i2, dest, i3, jArr, i4);
            return dest;
        }

        @JvmStatic
        public static final byte[] lePackIntoUnsafe(short[] sArr, byte[] dest, int i2, int i3, int i4) {
            Intrinsics.checkNotNullParameter(sArr, "<this>");
            Intrinsics.checkNotNullParameter(dest, "dest");
            INSTANCE.packUnsafe(dest, i2, sArr, i3, i4);
            return dest;
        }

        @JvmStatic
        public static final int[] lePackIntoUnsafe(byte[] bArr, int[] dest, int i2, int i3, int i4) {
            Intrinsics.checkNotNullParameter(bArr, "<this>");
            Intrinsics.checkNotNullParameter(dest, "dest");
            INSTANCE.mo23229packUnsafe(i2, bArr, i3, dest, i4);
            return dest;
        }

        @JvmStatic
        public static final long[] lePackIntoUnsafe(byte[] bArr, long[] dest, int i2, int i3, int i4) {
            Intrinsics.checkNotNullParameter(bArr, "<this>");
            Intrinsics.checkNotNullParameter(dest, "dest");
            INSTANCE.mo23230packUnsafe(i2, bArr, i3, dest, i4);
            return dest;
        }

        @JvmStatic
        public static final short[] lePackIntoUnsafe(byte[] bArr, short[] dest, int i2, int i3, int i4) {
            Intrinsics.checkNotNullParameter(bArr, "<this>");
            Intrinsics.checkNotNullParameter(dest, "dest");
            INSTANCE.mo23231packUnsafe(bArr, i2, dest, i3, i4);
            return dest;
        }

        public static /* synthetic */ byte[] lePackIntoUnsafe$default(int i2, byte[] dest, int i3, int i4, int i5, int i6, Object obj) {
            if ((i6 & 8) != 0) {
                i5 = 4;
            }
            Intrinsics.checkNotNullParameter(dest, "dest");
            INSTANCE.packUnsafe(i2, i3, i4, i5, dest);
            return dest;
        }

        public static /* synthetic */ byte[] lePackIntoUnsafe$default(long j2, byte[] dest, int i2, int i3, int i4, int i5, Object obj) {
            int i6 = (i5 & 8) != 0 ? 8 : i4;
            Intrinsics.checkNotNullParameter(dest, "dest");
            INSTANCE.packUnsafe(j2, dest, i2, i3, i6);
            return dest;
        }

        public static /* synthetic */ byte[] lePackIntoUnsafe$default(short s2, byte[] dest, int i2, int i3, int i4, int i5, Object obj) {
            if ((i5 & 8) != 0) {
                i4 = 2;
            }
            Intrinsics.checkNotNullParameter(dest, "dest");
            INSTANCE.packUnsafe(s2, dest, i2, i3, i4);
            return dest;
        }

        public static /* synthetic */ byte[] lePackIntoUnsafe$default(int[] iArr, byte[] dest, int i2, int i3, int i4, int i5, Object obj) {
            if ((i5 & 4) != 0) {
                i3 = 0;
            }
            int i6 = i3;
            if ((i5 & 8) != 0) {
                i4 = iArr.length;
            }
            Intrinsics.checkNotNullParameter(iArr, "<this>");
            Intrinsics.checkNotNullParameter(dest, "dest");
            INSTANCE.packUnsafe(i2, dest, i6, iArr, i4);
            return dest;
        }

        public static /* synthetic */ byte[] lePackIntoUnsafe$default(long[] jArr, byte[] dest, int i2, int i3, int i4, int i5, Object obj) {
            if ((i5 & 4) != 0) {
                i3 = 0;
            }
            int i6 = i3;
            if ((i5 & 8) != 0) {
                i4 = jArr.length;
            }
            Intrinsics.checkNotNullParameter(jArr, "<this>");
            Intrinsics.checkNotNullParameter(dest, "dest");
            INSTANCE.packUnsafe(i2, dest, i6, jArr, i4);
            return dest;
        }

        public static /* synthetic */ byte[] lePackIntoUnsafe$default(short[] sArr, byte[] dest, int i2, int i3, int i4, int i5, Object obj) {
            if ((i5 & 4) != 0) {
                i3 = 0;
            }
            int i6 = i3;
            if ((i5 & 8) != 0) {
                i4 = sArr.length;
            }
            Intrinsics.checkNotNullParameter(sArr, "<this>");
            Intrinsics.checkNotNullParameter(dest, "dest");
            INSTANCE.packUnsafe(dest, i2, sArr, i6, i4);
            return dest;
        }

        @JvmStatic
        public static final short leShortAt(byte[] source, int i2) {
            Intrinsics.checkNotNullParameter(source, "<this>");
            INSTANCE.getClass();
            Intrinsics.checkNotNullParameter(source, "source");
            byte bM23233constructorimpl = B0.m23233constructorimpl(source[i2]);
            return (short) (((source[i2 + 1] & 255) << 8) | (bM23233constructorimpl & 255));
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Little);
        }

        public final int hashCode() {
            return 2059793469;
        }

        @Override // org.kotlincrypto.bitops.endian.Endian
        public final byte[] packUnsafe(int i2, int i3, int i4, int i5, byte[] dest) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            if (i5 == 4 && i4 == 0) {
                dest[i3] = (byte) i2;
                dest[i3 + 1] = (byte) (i2 >>> 8);
                dest[i3 + 2] = (byte) (i2 >>> 16);
                dest[i3 + 3] = (byte) (i2 >>> 24);
                return dest;
            }
            while (i4 < i5) {
                dest[i3] = (byte) (i2 >>> (i4 * 8));
                i4++;
                i3++;
            }
            return dest;
        }

        @Override // org.kotlincrypto.bitops.endian.Endian
        public final byte[] packUnsafe(int i2, int i3, byte[] dest) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest[i3] = (byte) i2;
            dest[i3 + 1] = (byte) (i2 >>> 8);
            dest[i3 + 2] = (byte) (i2 >>> 16);
            dest[i3 + 3] = (byte) (i2 >>> 24);
            return dest;
        }

        @Override // org.kotlincrypto.bitops.endian.Endian
        public final byte[] packUnsafe(int i2, byte[] dest, int i3, int[] source, int i4) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(dest, "dest");
            while (i3 < i4) {
                int i5 = i3 + 1;
                int i6 = source[i3];
                dest[i2] = (byte) i6;
                dest[i2 + 1] = (byte) (i6 >>> 8);
                dest[i2 + 2] = (byte) (i6 >>> 16);
                dest[i2 + 3] = (byte) (i6 >>> 24);
                i2 += 4;
                i3 = i5;
            }
            return dest;
        }

        @Override // org.kotlincrypto.bitops.endian.Endian
        public final byte[] packUnsafe(int i2, byte[] dest, int i3, long[] source, int i4) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(dest, "dest");
            while (i3 < i4) {
                long j2 = source[i3];
                dest[i2] = (byte) j2;
                dest[i2 + 1] = (byte) (j2 >>> 8);
                dest[i2 + 2] = (byte) (j2 >>> 16);
                dest[i2 + 3] = (byte) (j2 >>> 24);
                dest[i2 + 4] = (byte) (j2 >>> 32);
                dest[i2 + 5] = (byte) (j2 >>> 40);
                dest[i2 + 6] = (byte) (j2 >>> 48);
                dest[i2 + 7] = (byte) (j2 >>> 56);
                i2 += 8;
                i3++;
            }
            return dest;
        }

        @Override // org.kotlincrypto.bitops.endian.Endian
        public final byte[] packUnsafe(long j2, int i2, byte[] dest) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest[i2] = (byte) j2;
            dest[i2 + 1] = (byte) (j2 >>> 8);
            dest[i2 + 2] = (byte) (j2 >>> 16);
            dest[i2 + 3] = (byte) (j2 >>> 24);
            dest[i2 + 4] = (byte) (j2 >>> 32);
            dest[i2 + 5] = (byte) (j2 >>> 40);
            dest[i2 + 6] = (byte) (j2 >>> 48);
            dest[i2 + 7] = (byte) (j2 >>> 56);
            return dest;
        }

        @Override // org.kotlincrypto.bitops.endian.Endian
        public final byte[] packUnsafe(long j2, byte[] dest, int i2, int i3, int i4) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            if (i4 != 8 || i3 != 0) {
                while (i3 < i4) {
                    dest[i2] = (byte) (j2 >>> (i3 * 8));
                    i3++;
                    i2++;
                }
                return dest;
            }
            dest[i2] = (byte) j2;
            dest[i2 + 1] = (byte) (j2 >>> 8);
            dest[i2 + 2] = (byte) (j2 >>> 16);
            dest[i2 + 3] = (byte) (j2 >>> 24);
            dest[i2 + 4] = (byte) (j2 >>> 32);
            dest[i2 + 5] = (byte) (j2 >>> 40);
            dest[i2 + 6] = (byte) (j2 >>> 48);
            dest[i2 + 7] = (byte) (j2 >>> 56);
            return dest;
        }

        @Override // org.kotlincrypto.bitops.endian.Endian
        public final byte[] packUnsafe(short s2, byte[] dest, int i2) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest[i2] = (byte) s2;
            dest[i2 + 1] = (byte) (s2 >>> 8);
            return dest;
        }

        @Override // org.kotlincrypto.bitops.endian.Endian
        public final byte[] packUnsafe(short s2, byte[] dest, int i2, int i3, int i4) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            if (i4 == 2 && i3 == 0) {
                dest[i2] = (byte) s2;
                dest[i2 + 1] = (byte) (s2 >>> 8);
                return dest;
            }
            while (i3 < i4) {
                dest[i2] = (byte) (s2 >>> (i3 * 8));
                i3++;
                i2++;
            }
            return dest;
        }

        @Override // org.kotlincrypto.bitops.endian.Endian
        public final byte[] packUnsafe(byte[] dest, int i2, short[] source, int i3, int i4) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(dest, "dest");
            while (i3 < i4) {
                int i5 = i3 + 1;
                short s2 = source[i3];
                dest[i2] = (byte) s2;
                dest[i2 + 1] = (byte) (s2 >>> 8);
                i2 += 2;
                i3 = i5;
            }
            return dest;
        }

        @Override // org.kotlincrypto.bitops.endian.Endian
        /* JADX INFO: renamed from: packUnsafe */
        public final int[] mo23229packUnsafe(int i2, byte[] source, int i3, int[] dest, int i4) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(dest, "dest");
            while (i3 < i4) {
                dest[i2] = (B0.m23233constructorimpl(source[i3]) & 255) | ((source[i3 + 1] & 255) << 8) | ((source[i3 + 2] & 255) << 16) | (source[i3 + 3] << 24);
                i3 += 4;
                i2++;
            }
            return dest;
        }

        @Override // org.kotlincrypto.bitops.endian.Endian
        /* JADX INFO: renamed from: packUnsafe */
        public final long[] mo23230packUnsafe(int i2, byte[] source, int i3, long[] dest, int i4) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(dest, "dest");
            while (i3 < i4) {
                byte bM23233constructorimpl = B0.m23233constructorimpl(source[i3]);
                byte b2 = source[i3 + 1];
                byte b3 = source[i3 + 2];
                byte b4 = source[i3 + 3];
                dest[i2] = ((((long) ((((B0.m23233constructorimpl(source[i3 + 4]) & 255) | ((source[i3 + 5] & 255) << 8)) | ((source[i3 + 6] & 255) << 16)) | (source[i3 + 7] << Ascii.CAN))) & 4294967295L) << 32) | (4294967295L & ((long) Lo.m23239constructorimpl((bM23233constructorimpl & 255) | ((b2 & 255) << 8) | ((b3 & 255) << 16) | (b4 << Ascii.CAN))));
                i3 += 8;
                i2++;
            }
            return dest;
        }

        @Override // org.kotlincrypto.bitops.endian.Endian
        /* JADX INFO: renamed from: packUnsafe */
        public final short[] mo23231packUnsafe(byte[] source, int i2, short[] dest, int i3, int i4) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(dest, "dest");
            while (i3 < i4) {
                dest[i2] = (short) ((B0.m23233constructorimpl(source[i3]) & 255) | ((source[i3 + 1] & 255) << 8));
                i3 += 2;
                i2++;
            }
            return dest;
        }
    }

    private Endian() {
    }

    public /* synthetic */ Endian(int i2) {
        this();
    }

    @JvmStatic
    private static final void checkPackParameters(int i2, int i3, int i4, int i5, int i6, int i7) {
        Companion.access$checkPackParameters(Companion, i2, i3, i4, i5, i6, i7);
    }

    @JvmStatic
    private static final void checkSourceRemainder(int i2, int i3, int i4) {
        Companion.access$checkSourceRemainder(Companion, i2, i3, i4);
    }

    public static /* synthetic */ byte[] pack$default(Endian endian, int i2, byte[] bArr, int i3, int i4, int i5, int i6, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: pack");
        }
        if ((i6 & 16) != 0) {
            i5 = 4;
        }
        return endian.pack(i2, i3, i4, i5, bArr);
    }

    public static /* synthetic */ byte[] pack$default(Endian endian, long j2, byte[] bArr, int i2, int i3, int i4, int i5, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: pack");
        }
        if ((i5 & 16) != 0) {
            i4 = 8;
        }
        return endian.pack(j2, bArr, i2, i3, i4);
    }

    public static /* synthetic */ byte[] pack$default(Endian endian, short s2, byte[] bArr, int i2, int i3, int i4, int i5, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: pack");
        }
        if ((i5 & 16) != 0) {
            i4 = 2;
        }
        return endian.pack(s2, bArr, i2, i3, i4);
    }

    public static /* synthetic */ byte[] pack$default(Endian endian, int[] iArr, byte[] bArr, int i2, int i3, int i4, int i5, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: pack");
        }
        if ((i5 & 8) != 0) {
            i3 = 0;
        }
        int i6 = i3;
        if ((i5 & 16) != 0) {
            i4 = iArr.length;
        }
        return endian.pack(i2, bArr, i6, iArr, i4);
    }

    public static /* synthetic */ byte[] pack$default(Endian endian, long[] jArr, byte[] bArr, int i2, int i3, int i4, int i5, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: pack");
        }
        if ((i5 & 8) != 0) {
            i3 = 0;
        }
        int i6 = i3;
        if ((i5 & 16) != 0) {
            i4 = jArr.length;
        }
        return endian.pack(i2, bArr, i6, jArr, i4);
    }

    public static /* synthetic */ byte[] pack$default(Endian endian, short[] sArr, byte[] bArr, int i2, int i3, int i4, int i5, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: pack");
        }
        if ((i5 & 8) != 0) {
            i3 = 0;
        }
        int i6 = i3;
        if ((i5 & 16) != 0) {
            i4 = sArr.length;
        }
        return endian.pack(bArr, i2, sArr, i6, i4);
    }

    public static /* synthetic */ byte[] packUnsafe$default(Endian endian, int i2, byte[] bArr, int i3, int i4, int i5, int i6, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: packUnsafe");
        }
        if ((i6 & 16) != 0) {
            i5 = 4;
        }
        return endian.packUnsafe(i2, i3, i4, i5, bArr);
    }

    public static /* synthetic */ byte[] packUnsafe$default(Endian endian, long j2, byte[] bArr, int i2, int i3, int i4, int i5, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: packUnsafe");
        }
        if ((i5 & 16) != 0) {
            i4 = 8;
        }
        return endian.packUnsafe(j2, bArr, i2, i3, i4);
    }

    public static /* synthetic */ byte[] packUnsafe$default(Endian endian, short s2, byte[] bArr, int i2, int i3, int i4, int i5, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: packUnsafe");
        }
        if ((i5 & 16) != 0) {
            i4 = 2;
        }
        return endian.packUnsafe(s2, bArr, i2, i3, i4);
    }

    public static /* synthetic */ byte[] packUnsafe$default(Endian endian, int[] iArr, byte[] bArr, int i2, int i3, int i4, int i5, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: packUnsafe");
        }
        if ((i5 & 8) != 0) {
            i3 = 0;
        }
        int i6 = i3;
        if ((i5 & 16) != 0) {
            i4 = iArr.length;
        }
        return endian.packUnsafe(i2, bArr, i6, iArr, i4);
    }

    public static /* synthetic */ byte[] packUnsafe$default(Endian endian, long[] jArr, byte[] bArr, int i2, int i3, int i4, int i5, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: packUnsafe");
        }
        if ((i5 & 8) != 0) {
            i3 = 0;
        }
        int i6 = i3;
        if ((i5 & 16) != 0) {
            i4 = jArr.length;
        }
        return endian.packUnsafe(i2, bArr, i6, jArr, i4);
    }

    public static /* synthetic */ byte[] packUnsafe$default(Endian endian, short[] sArr, byte[] bArr, int i2, int i3, int i4, int i5, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: packUnsafe");
        }
        if ((i5 & 8) != 0) {
            i3 = 0;
        }
        int i6 = i3;
        if ((i5 & 16) != 0) {
            i4 = sArr.length;
        }
        return endian.packUnsafe(bArr, i2, sArr, i6, i4);
    }

    public final byte[] pack(int i2, int i3, int i4, int i5, byte[] dest) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Companion.access$checkPackParameters(Companion, dest.length, i3, dest.length, 4, i4, i5);
        return packUnsafe(i2, i3, i4, i5, dest);
    }

    public final byte[] pack(int i2, int i3, byte[] dest) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Companion.access$checkPackParameters(Companion, dest.length, i3, dest.length, 4, 0, 4);
        return packUnsafe(i2, i3, dest);
    }

    public final byte[] pack(int i2, byte[] dest, int i3, int[] source, int i4) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(dest, "dest");
        Companion.access$checkPackParameters(Companion, dest.length, i2, dest.length, source.length * 4, i3 * 4, i4 * 4);
        return packUnsafe(i2, dest, i3, source, i4);
    }

    public final byte[] pack(int i2, byte[] dest, int i3, long[] source, int i4) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(dest, "dest");
        Companion.access$checkPackParameters(Companion, dest.length, i2, dest.length, source.length * 8, i3 * 8, i4 * 8);
        return packUnsafe(i2, dest, i3, source, i4);
    }

    public final byte[] pack(long j2, int i2, byte[] dest) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Companion.access$checkPackParameters(Companion, dest.length, i2, dest.length, 8, 0, 8);
        return packUnsafe(j2, i2, dest);
    }

    public final byte[] pack(long j2, byte[] dest, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Companion.access$checkPackParameters(Companion, dest.length, i2, dest.length, 8, i3, i4);
        return packUnsafe(j2, dest, i2, i3, i4);
    }

    public final byte[] pack(short s2, byte[] dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Companion.access$checkPackParameters(Companion, dest.length, i2, dest.length, 2, 0, 2);
        return packUnsafe(s2, dest, i2);
    }

    public final byte[] pack(short s2, byte[] dest, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Companion.access$checkPackParameters(Companion, dest.length, i2, dest.length, 2, i3, i4);
        return packUnsafe(s2, dest, i2, i3, i4);
    }

    public final byte[] pack(byte[] dest, int i2, short[] source, int i3, int i4) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(dest, "dest");
        Companion.access$checkPackParameters(Companion, dest.length, i2, dest.length, source.length * 2, i3 * 2, i4 * 2);
        return packUnsafe(dest, i2, source, i3, i4);
    }

    /* JADX INFO: renamed from: pack, reason: collision with other method in class */
    public final int[] m23226pack(int i2, byte[] source, int i3, int[] dest, int i4) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(dest, "dest");
        Companion companion = Companion;
        Companion.access$checkPackParameters(companion, dest.length * 4, i2 * 4, dest.length * 4, source.length, i3, i4);
        Companion.access$checkSourceRemainder(companion, i3, i4, 4);
        return mo23229packUnsafe(i2, source, i3, dest, i4);
    }

    /* JADX INFO: renamed from: pack, reason: collision with other method in class */
    public final long[] m23227pack(int i2, byte[] source, int i3, long[] dest, int i4) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(dest, "dest");
        Companion companion = Companion;
        Companion.access$checkPackParameters(companion, dest.length * 8, i2 * 8, dest.length * 8, source.length, i3, i4);
        Companion.access$checkSourceRemainder(companion, i3, i4, 8);
        return mo23230packUnsafe(i2, source, i3, dest, i4);
    }

    /* JADX INFO: renamed from: pack, reason: collision with other method in class */
    public final short[] m23228pack(byte[] source, int i2, short[] dest, int i3, int i4) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(dest, "dest");
        Companion companion = Companion;
        Companion.access$checkPackParameters(companion, dest.length * 2, i2 * 2, dest.length * 2, source.length, i3, i4);
        Companion.access$checkSourceRemainder(companion, i3, i4, 2);
        return mo23231packUnsafe(source, i2, dest, i3, i4);
    }

    public abstract byte[] packUnsafe(int i2, int i3, int i4, int i5, byte[] bArr);

    public abstract byte[] packUnsafe(int i2, int i3, byte[] bArr);

    public abstract byte[] packUnsafe(int i2, byte[] bArr, int i3, int[] iArr, int i4);

    public abstract byte[] packUnsafe(int i2, byte[] bArr, int i3, long[] jArr, int i4);

    public abstract byte[] packUnsafe(long j2, int i2, byte[] bArr);

    public abstract byte[] packUnsafe(long j2, byte[] bArr, int i2, int i3, int i4);

    public abstract byte[] packUnsafe(short s2, byte[] bArr, int i2);

    public abstract byte[] packUnsafe(short s2, byte[] bArr, int i2, int i3, int i4);

    public abstract byte[] packUnsafe(byte[] bArr, int i2, short[] sArr, int i3, int i4);

    /* JADX INFO: renamed from: packUnsafe, reason: collision with other method in class */
    public abstract int[] mo23229packUnsafe(int i2, byte[] bArr, int i3, int[] iArr, int i4);

    /* JADX INFO: renamed from: packUnsafe, reason: collision with other method in class */
    public abstract long[] mo23230packUnsafe(int i2, byte[] bArr, int i3, long[] jArr, int i4);

    /* JADX INFO: renamed from: packUnsafe, reason: collision with other method in class */
    public abstract short[] mo23231packUnsafe(byte[] bArr, int i2, short[] sArr, int i3, int i4);

    public final String toString() {
        if (this instanceof Big) {
            return "Endian.Big";
        }
        if (this instanceof Little) {
            return "Endian.Little";
        }
        throw new NoWhenBranchMatchedException();
    }
}
