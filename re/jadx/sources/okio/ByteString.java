package okio;

import androidx.collection.SieveCache$$ExternalSyntheticOutline0;
import com.amazon.flex.scheduling.offers.offerdetails.OfferGroupMetricKeys;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.minerva.MinervaWrapper$$ExternalSyntheticLambda3;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import okio.internal._ByteStringKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ByteString.kt */
/* JADX INFO: loaded from: classes20.dex */
public class ByteString implements Serializable, Comparable<ByteString> {
    public static final Companion Companion = new Companion(0);
    public static final ByteString EMPTY = new ByteString(new byte[0]);
    private static final long serialVersionUID = 1;
    public final byte[] data;
    public transient int hashCode;
    public transient String utf8;

    /* JADX INFO: compiled from: ByteString.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lokio/ByteString$Companion;", "", "<init>", "()V", "Lokio/ByteString;", OfferGroupMetricKeys.EMPTY, "Lokio/ByteString;", "", "serialVersionUID", "J", "okio"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        @JvmStatic
        public static ByteString decodeBase64(String str) {
            Intrinsics.checkNotNullParameter(str, "<this>");
            byte[] bArrDecodeBase64ToArray = _Base64Kt.decodeBase64ToArray(str);
            if (bArrDecodeBase64ToArray != null) {
                return new ByteString(bArrDecodeBase64ToArray);
            }
            return null;
        }

        @JvmStatic
        public static ByteString decodeHex(String str) {
            Intrinsics.checkNotNullParameter(str, "<this>");
            if (str.length() % 2 != 0) {
                throw new IllegalArgumentException("Unexpected hex string: ".concat(str).toString());
            }
            int length = str.length() / 2;
            byte[] bArr = new byte[length];
            for (int i2 = 0; i2 < length; i2++) {
                int i3 = i2 * 2;
                bArr[i2] = (byte) (_ByteStringKt.decodeHexDigit(str.charAt(i3 + 1)) + (_ByteStringKt.decodeHexDigit(str.charAt(i3)) << 4));
            }
            return new ByteString(bArr);
        }

        @JvmStatic
        public static ByteString encodeString(String str, Charset charset) {
            Intrinsics.checkNotNullParameter(str, "<this>");
            Intrinsics.checkNotNullParameter(charset, "charset");
            byte[] bytes = str.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            return new ByteString(bytes);
        }

        public static /* synthetic */ ByteString encodeString$default(Companion companion, String str, Charset charset, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                charset = Charsets.UTF_8;
            }
            companion.getClass();
            return encodeString(str, charset);
        }

        @JvmStatic
        public static ByteString encodeUtf8(String str) {
            Intrinsics.checkNotNullParameter(str, "<this>");
            ByteString byteString = new ByteString(_JvmPlatformKt.asUtf8ToByteArray(str));
            byteString.utf8 = str;
            return byteString;
        }

        @JvmStatic
        public static ByteString of(byte... data) {
            Intrinsics.checkNotNullParameter(data, "data");
            byte[] bArrCopyOf = Arrays.copyOf(data, data.length);
            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(this, size)");
            return new ByteString(bArrCopyOf);
        }

        @JvmStatic
        public static ByteString of(byte[] bArr, int i2, int i3) {
            Intrinsics.checkNotNullParameter(bArr, "<this>");
            int iResolveDefaultParameter = _UtilKt.resolveDefaultParameter(bArr, i3);
            _UtilKt.checkOffsetAndCount(bArr.length, i2, iResolveDefaultParameter);
            return new ByteString(ArraysKt___ArraysJvmKt.copyOfRange(bArr, i2, iResolveDefaultParameter + i2));
        }

        public static /* synthetic */ ByteString of$default(Companion companion, byte[] bArr, int i2, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i2 = 0;
            }
            if ((i4 & 2) != 0) {
                i3 = _UtilKt.getDEFAULT__ByteString_size();
            }
            companion.getClass();
            return of(bArr, i2, i3);
        }
    }

    public ByteString(byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
    }

    public static /* synthetic */ void copyInto$default(ByteString byteString, int i2, byte[] bArr, int i3, int i4, int i5, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copyInto");
        }
        if ((i5 & 1) != 0) {
            i2 = 0;
        }
        if ((i5 & 4) != 0) {
            i3 = 0;
        }
        byteString.copyInto(i2, i3, i4, bArr);
    }

    @JvmStatic
    public static final ByteString decodeBase64(String str) {
        Companion.getClass();
        return Companion.decodeBase64(str);
    }

    @JvmStatic
    public static final ByteString decodeHex(String str) {
        Companion.getClass();
        return Companion.decodeHex(str);
    }

    @JvmStatic
    public static final ByteString encodeString(String str, Charset charset) {
        Companion.getClass();
        return Companion.encodeString(str, charset);
    }

    @JvmStatic
    public static final ByteString encodeUtf8(String str) {
        Companion.getClass();
        return Companion.encodeUtf8(str);
    }

    public static int indexOf$default(ByteString byteString, ByteString other, int i2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: indexOf");
        }
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        byteString.getClass();
        Intrinsics.checkNotNullParameter(other, "other");
        return byteString.indexOf(i2, other.internalArray$okio());
    }

    public static /* synthetic */ int indexOf$default(ByteString byteString, byte[] bArr, int i2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: indexOf");
        }
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        return byteString.indexOf(i2, bArr);
    }

    public static int lastIndexOf$default(ByteString byteString, ByteString other, int i2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: lastIndexOf");
        }
        if ((i3 & 2) != 0) {
            i2 = _UtilKt.getDEFAULT__ByteString_size();
        }
        byteString.getClass();
        Intrinsics.checkNotNullParameter(other, "other");
        return byteString.lastIndexOf(i2, other.internalArray$okio());
    }

    public static /* synthetic */ int lastIndexOf$default(ByteString byteString, byte[] bArr, int i2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: lastIndexOf");
        }
        if ((i3 & 2) != 0) {
            i2 = _UtilKt.getDEFAULT__ByteString_size();
        }
        return byteString.lastIndexOf(i2, bArr);
    }

    @JvmStatic
    public static final ByteString of(ByteBuffer byteBuffer) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(byteBuffer, "<this>");
        byte[] bArr = new byte[byteBuffer.remaining()];
        byteBuffer.get(bArr);
        return new ByteString(bArr);
    }

    @JvmStatic
    public static final ByteString of(byte... bArr) {
        Companion.getClass();
        return Companion.of(bArr);
    }

    @JvmStatic
    public static final ByteString of(byte[] bArr, int i2, int i3) {
        Companion.getClass();
        return Companion.of(bArr, i2, i3);
    }

    @JvmStatic
    public static final ByteString read(InputStream inputStream, int i2) throws IOException {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(inputStream, "<this>");
        if (i2 < 0) {
            throw new IllegalArgumentException(j$a$$ExternalSyntheticOutline1.m(i2, "byteCount < 0: ").toString());
        }
        byte[] bArr = new byte[i2];
        int i3 = 0;
        while (i3 < i2) {
            int i4 = inputStream.read(bArr, i3, i2 - i3);
            if (i4 == -1) {
                throw new EOFException();
            }
            i3 += i4;
        }
        return new ByteString(bArr);
    }

    public static /* synthetic */ ByteString substring$default(ByteString byteString, int i2, int i3, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: substring");
        }
        if ((i4 & 1) != 0) {
            i2 = 0;
        }
        if ((i4 & 2) != 0) {
            i3 = _UtilKt.getDEFAULT__ByteString_size();
        }
        return byteString.substring(i2, i3);
    }

    public String base64() {
        return _Base64Kt.encodeBase64$default(this.data, null, 1, null);
    }

    @Override // java.lang.Comparable
    public final int compareTo(ByteString other) {
        Intrinsics.checkNotNullParameter(other, "other");
        int size$okio = getSize$okio();
        int size$okio2 = other.getSize$okio();
        int iMin = Math.min(size$okio, size$okio2);
        for (int i2 = 0; i2 < iMin; i2++) {
            int iInternalGet$okio = internalGet$okio(i2) & 255;
            int iInternalGet$okio2 = other.internalGet$okio(i2) & 255;
            if (iInternalGet$okio != iInternalGet$okio2) {
                return iInternalGet$okio < iInternalGet$okio2 ? -1 : 1;
            }
        }
        if (size$okio == size$okio2) {
            return 0;
        }
        return size$okio < size$okio2 ? -1 : 1;
    }

    public void copyInto(int i2, int i3, int i4, byte[] target) {
        Intrinsics.checkNotNullParameter(target, "target");
        ArraysKt___ArraysJvmKt.copyInto(this.data, target, i3, i2, i4 + i2);
    }

    public ByteString digest$okio(String algorithm) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(algorithm, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(algorithm);
        messageDigest.update(this.data, 0, getSize$okio());
        byte[] digestBytes = messageDigest.digest();
        Intrinsics.checkNotNullExpressionValue(digestBytes, "digestBytes");
        return new ByteString(digestBytes);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            int size$okio = byteString.getSize$okio();
            byte[] bArr = this.data;
            if (size$okio == bArr.length && byteString.rangeEquals(0, 0, bArr.length, bArr)) {
                return true;
            }
        }
        return false;
    }

    public int getSize$okio() {
        return this.data.length;
    }

    public int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Arrays.hashCode(this.data);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    public String hex() {
        byte[] bArr = this.data;
        char[] cArr = new char[bArr.length * 2];
        int i2 = 0;
        for (byte b2 : bArr) {
            int i3 = i2 + 1;
            cArr[i2] = _ByteStringKt.getHEX_DIGIT_CHARS()[(b2 >> 4) & 15];
            i2 += 2;
            cArr[i3] = _ByteStringKt.getHEX_DIGIT_CHARS()[b2 & 15];
        }
        return StringsKt__StringsJVMKt.concatToString(cArr);
    }

    public int indexOf(int i2, byte[] other) {
        Intrinsics.checkNotNullParameter(other, "other");
        byte[] bArr = this.data;
        int length = bArr.length - other.length;
        int iMax = Math.max(i2, 0);
        if (iMax > length) {
            return -1;
        }
        while (!_UtilKt.arrayRangeEquals(bArr, iMax, other, 0, other.length)) {
            if (iMax == length) {
                return -1;
            }
            iMax++;
        }
        return iMax;
    }

    public byte[] internalArray$okio() {
        return this.data;
    }

    public byte internalGet$okio(int i2) {
        return this.data[i2];
    }

    public int lastIndexOf(int i2, byte[] other) {
        Intrinsics.checkNotNullParameter(other, "other");
        int iResolveDefaultParameter = _UtilKt.resolveDefaultParameter(this, i2);
        byte[] bArr = this.data;
        for (int iMin = Math.min(iResolveDefaultParameter, bArr.length - other.length); -1 < iMin; iMin--) {
            if (_UtilKt.arrayRangeEquals(bArr, iMin, other, 0, other.length)) {
                return iMin;
            }
        }
        return -1;
    }

    public boolean rangeEquals(int i2, int i3, int i4, byte[] other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (i2 < 0) {
            return false;
        }
        byte[] bArr = this.data;
        return i2 <= bArr.length - i4 && i3 >= 0 && i3 <= other.length - i4 && _UtilKt.arrayRangeEquals(bArr, i2, other, i3, i4);
    }

    public boolean rangeEquals(ByteString other, int i2, int i3) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other.rangeEquals(0, i2, i3, this.data);
    }

    public final boolean startsWith(ByteString prefix) {
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        return rangeEquals(prefix, 0, prefix.getSize$okio());
    }

    public ByteString substring(int i2, int i3) {
        int iResolveDefaultParameter = _UtilKt.resolveDefaultParameter(this, i3);
        if (i2 < 0) {
            throw new IllegalArgumentException("beginIndex < 0");
        }
        byte[] bArr = this.data;
        if (iResolveDefaultParameter > bArr.length) {
            throw new IllegalArgumentException(SieveCache$$ExternalSyntheticOutline0.m(new StringBuilder("endIndex > length("), bArr.length, ')').toString());
        }
        if (iResolveDefaultParameter - i2 >= 0) {
            return (i2 == 0 && iResolveDefaultParameter == bArr.length) ? this : new ByteString(ArraysKt___ArraysJvmKt.copyOfRange(bArr, i2, iResolveDefaultParameter));
        }
        throw new IllegalArgumentException("endIndex < beginIndex");
    }

    public ByteString toAsciiLowercase() {
        byte b2;
        int i2 = 0;
        while (true) {
            byte[] bArr = this.data;
            if (i2 >= bArr.length) {
                return this;
            }
            byte b3 = bArr[i2];
            byte b4 = (byte) 65;
            if (b3 >= b4 && b3 <= (b2 = (byte) 90)) {
                byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(this, size)");
                bArrCopyOf[i2] = (byte) (b3 + 32);
                for (int i3 = i2 + 1; i3 < bArrCopyOf.length; i3++) {
                    byte b5 = bArrCopyOf[i3];
                    if (b5 >= b4 && b5 <= b2) {
                        bArrCopyOf[i3] = (byte) (b5 + 32);
                    }
                }
                return new ByteString(bArrCopyOf);
            }
            i2++;
        }
    }

    public byte[] toByteArray() {
        byte[] bArr = this.data;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(this, size)");
        return bArrCopyOf;
    }

    public String toString() {
        ByteString byteString = this;
        byte[] bArr = byteString.data;
        if (bArr.length == 0) {
            return "[size=0]";
        }
        int iCodePointIndexToCharIndex = _ByteStringKt.codePointIndexToCharIndex(bArr, 64);
        if (iCodePointIndexToCharIndex != -1) {
            String strUtf8 = byteString.utf8();
            String strSubstring = strUtf8.substring(0, iCodePointIndexToCharIndex);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            String strReplace$default = StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(strSubstring, "\\", "\\\\", false, 4, (Object) null), "\n", "\\n", false, 4, (Object) null), StringUtils.CR, "\\r", false, 4, (Object) null);
            if (iCodePointIndexToCharIndex >= strUtf8.length()) {
                return MinervaWrapper$$ExternalSyntheticLambda3.m("[text=", strReplace$default, AbstractJsonLexerKt.END_LIST);
            }
            return "[size=" + bArr.length + " text=" + strReplace$default + "…]";
        }
        if (bArr.length <= 64) {
            return "[hex=" + byteString.hex() + AbstractJsonLexerKt.END_LIST;
        }
        StringBuilder sb = new StringBuilder("[size=");
        sb.append(bArr.length);
        sb.append(" hex=");
        int iResolveDefaultParameter = _UtilKt.resolveDefaultParameter(byteString, 64);
        if (iResolveDefaultParameter > bArr.length) {
            throw new IllegalArgumentException(SieveCache$$ExternalSyntheticOutline0.m(new StringBuilder("endIndex > length("), bArr.length, ')').toString());
        }
        if (iResolveDefaultParameter < 0) {
            throw new IllegalArgumentException("endIndex < beginIndex");
        }
        if (iResolveDefaultParameter != bArr.length) {
            byteString = new ByteString(ArraysKt___ArraysJvmKt.copyOfRange(bArr, 0, iResolveDefaultParameter));
        }
        sb.append(byteString.hex());
        sb.append("…]");
        return sb.toString();
    }

    public final String utf8() {
        String str = this.utf8;
        if (str != null) {
            return str;
        }
        String utf8String = _JvmPlatformKt.toUtf8String(internalArray$okio());
        this.utf8 = utf8String;
        return utf8String;
    }

    public void write$okio(Buffer buffer, int i2, int i3) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        _ByteStringKt.commonWrite(this, buffer, i2, i3);
    }
}
