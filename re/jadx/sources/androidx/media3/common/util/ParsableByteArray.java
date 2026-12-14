package androidx.media3.common.util;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.camera.video.Recorder$$ExternalSyntheticLambda17;
import androidx.room.AmbiguousColumnResolver$$ExternalSyntheticOutline0;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableSet;
import com.google.common.primitives.Chars;
import com.google.common.primitives.Ints;
import com.google.common.primitives.UnsignedBytes;
import com.google.common.primitives.UnsignedInts;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import net.sf.scuba.smartcards.ISO7816;

/* JADX INFO: loaded from: classes22.dex */
@UnstableApi
public final class ParsableByteArray {
    public static final int INVALID_CODE_POINT = 1114112;
    private byte[] data;
    private int limit;
    private int position;
    private static final char[] CR_AND_LF = {'\r', '\n'};
    private static final char[] LF = {'\n'};
    private static final ImmutableSet<Charset> SUPPORTED_CHARSETS_FOR_READLINE = ImmutableSet.of(StandardCharsets.US_ASCII, StandardCharsets.UTF_8, StandardCharsets.UTF_16, StandardCharsets.UTF_16BE, StandardCharsets.UTF_16LE);
    private static final AtomicBoolean shouldEnforceLimitOnLegacyMethods = new AtomicBoolean();

    public ParsableByteArray() {
        this.data = Util.EMPTY_BYTE_ARRAY;
    }

    public ParsableByteArray(int i2) {
        this.data = new byte[i2];
        this.limit = i2;
    }

    public ParsableByteArray(byte[] bArr) {
        this.data = bArr;
        this.limit = bArr.length;
    }

    public ParsableByteArray(byte[] bArr, int i2) {
        this.data = bArr;
        this.limit = i2;
    }

    private static int decodeUtf8CodeUnit(int i2, int i3, int i4, int i5) {
        byte b2 = (byte) i4;
        return Ints.fromBytes((byte) 0, UnsignedBytes.checkedCast(((i2 & 7) << 2) | ((i3 & 48) >> 4)), UnsignedBytes.checkedCast(((((byte) i3) & 15) << 4) | ((b2 & 60) >> 2)), UnsignedBytes.checkedCast(((b2 & 3) << 6) | (((byte) i5) & 63)));
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0087  */
    /* JADX WARN: Code duplicated, block: B:39:0x008f  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a0 A[SYNTHETIC] */
    private int findNextLineTerminator(Charset charset) {
        int i2;
        byte[] bArr;
        if (charset.equals(StandardCharsets.UTF_8) || charset.equals(StandardCharsets.US_ASCII)) {
            i2 = 1;
        } else {
            if (!charset.equals(StandardCharsets.UTF_16) && !charset.equals(StandardCharsets.UTF_16LE) && !charset.equals(StandardCharsets.UTF_16BE)) {
                throw new IllegalArgumentException("Unsupported charset: " + charset);
            }
            i2 = 2;
        }
        int i3 = this.position;
        while (true) {
            int i4 = this.limit;
            if (i3 >= i4 - (i2 - 1)) {
                return i4;
            }
            if ((!charset.equals(StandardCharsets.UTF_8) && !charset.equals(StandardCharsets.US_ASCII)) || !Util.isLinebreak(this.data[i3])) {
                if (charset.equals(StandardCharsets.UTF_16) || charset.equals(StandardCharsets.UTF_16BE)) {
                    byte[] bArr2 = this.data;
                    if (bArr2[i3] != 0 || !Util.isLinebreak(bArr2[i3 + 1])) {
                        if (charset.equals(StandardCharsets.UTF_16LE)) {
                            bArr = this.data;
                            if (bArr[i3 + 1] != 0 || !Util.isLinebreak(bArr[i3])) {
                            }
                        }
                        i3 += i2;
                    }
                } else {
                    if (charset.equals(StandardCharsets.UTF_16LE)) {
                        bArr = this.data;
                        if (bArr[i3 + 1] != 0) {
                            continue;
                        }
                    }
                    i3 += i2;
                }
            }
            return i3;
        }
    }

    private static int getSmallestCodeUnitSize(Charset charset) {
        Preconditions.checkArgument(SUPPORTED_CHARSETS_FOR_READLINE.contains(charset), "Unsupported charset: %s", charset);
        return (charset.equals(StandardCharsets.UTF_8) || charset.equals(StandardCharsets.US_ASCII)) ? 1 : 2;
    }

    private static boolean isUtf8ContinuationByte(byte b2) {
        return (b2 & 192) == 128;
    }

    private void maybeAssertAtLeastBytesLeftForLegacyMethod(int i2) {
        if (!shouldEnforceLimitOnLegacyMethods.get() || bytesLeft() >= i2) {
            return;
        }
        StringBuilder sbM = Recorder$$ExternalSyntheticLambda17.m(i2, "bytesNeeded= ", ", bytesLeft=");
        sbM.append(bytesLeft());
        throw new IndexOutOfBoundsException(sbM.toString());
    }

    private char peekChar(ByteOrder byteOrder, int i2) {
        maybeAssertAtLeastBytesLeftForLegacyMethod(2);
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            byte[] bArr = this.data;
            int i3 = this.position;
            return Chars.fromBytes(bArr[i3 + i2], bArr[i3 + i2 + 1]);
        }
        byte[] bArr2 = this.data;
        int i4 = this.position;
        return Chars.fromBytes(bArr2[i4 + i2 + 1], bArr2[i4 + i2]);
    }

    private int peekCodePointAndSize(Charset charset) {
        int codePoint;
        Preconditions.checkArgument(SUPPORTED_CHARSETS_FOR_READLINE.contains(charset), "Unsupported charset: %s", charset);
        if (bytesLeft() < getSmallestCodeUnitSize(charset)) {
            throw new IndexOutOfBoundsException("position=" + this.position + ", limit=" + this.limit);
        }
        byte b2 = 1;
        if (charset.equals(StandardCharsets.US_ASCII)) {
            byte b3 = this.data[this.position];
            if ((b3 & 128) == 0) {
                codePoint = UnsignedBytes.toInt(b3);
                return (codePoint << 8) | b2;
            }
            return 0;
        }
        if (charset.equals(StandardCharsets.UTF_8)) {
            byte bPeekUtf8CodeUnitSize = peekUtf8CodeUnitSize();
            if (bPeekUtf8CodeUnitSize == 1) {
                codePoint = UnsignedBytes.toInt(this.data[this.position]);
            } else if (bPeekUtf8CodeUnitSize == 2) {
                byte[] bArr = this.data;
                int i2 = this.position;
                codePoint = decodeUtf8CodeUnit(0, 0, bArr[i2], bArr[i2 + 1]);
            } else {
                if (bPeekUtf8CodeUnitSize != 3) {
                    if (bPeekUtf8CodeUnitSize == 4) {
                        byte[] bArr2 = this.data;
                        int i3 = this.position;
                        codePoint = decodeUtf8CodeUnit(bArr2[i3], bArr2[i3 + 1], bArr2[i3 + 2], bArr2[i3 + 3]);
                    }
                    return 0;
                }
                byte[] bArr3 = this.data;
                int i4 = this.position;
                codePoint = decodeUtf8CodeUnit(0, bArr3[i4] & 15, bArr3[i4 + 1], bArr3[i4 + 2]);
            }
            b2 = bPeekUtf8CodeUnitSize;
        } else {
            ByteOrder byteOrder = charset.equals(StandardCharsets.UTF_16LE) ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN;
            char cPeekChar = peekChar(byteOrder, 0);
            if (!Character.isHighSurrogate(cPeekChar) || bytesLeft() < 4) {
                codePoint = cPeekChar;
                b2 = 2;
            } else {
                codePoint = Character.toCodePoint(cPeekChar, peekChar(byteOrder, 2));
                b2 = 4;
            }
        }
        return (codePoint << 8) | b2;
    }

    private byte peekUtf8CodeUnitSize() {
        byte b2 = this.data[this.position];
        if ((b2 & 128) == 0) {
            return (byte) 1;
        }
        if ((b2 & ISO7816.INS_CREATE_FILE) == 192 && bytesLeft() >= 2 && isUtf8ContinuationByte(this.data[this.position + 1])) {
            return (byte) 2;
        }
        if ((this.data[this.position] & 240) == 224 && bytesLeft() >= 3 && isUtf8ContinuationByte(this.data[this.position + 1]) && isUtf8ContinuationByte(this.data[this.position + 2])) {
            return (byte) 3;
        }
        return ((this.data[this.position] & 248) == 240 && bytesLeft() >= 4 && isUtf8ContinuationByte(this.data[this.position + 1]) && isUtf8ContinuationByte(this.data[this.position + 2]) && isUtf8ContinuationByte(this.data[this.position + 3])) ? (byte) 4 : (byte) 0;
    }

    private char readCharacterIfInList(Charset charset, char[] cArr) {
        int iPeekCodePointAndSize;
        if (bytesLeft() < getSmallestCodeUnitSize(charset) || (iPeekCodePointAndSize = peekCodePointAndSize(charset)) == 0) {
            return (char) 0;
        }
        int iCheckedCast = UnsignedInts.checkedCast(iPeekCodePointAndSize >>> 8);
        if (Character.isSupplementaryCodePoint(iCheckedCast)) {
            return (char) 0;
        }
        char cCheckedCast = Chars.checkedCast(iCheckedCast);
        if (!Chars.contains(cArr, cCheckedCast)) {
            return (char) 0;
        }
        this.position = Ints.checkedCast(iPeekCodePointAndSize & 255) + this.position;
        return cCheckedCast;
    }

    @VisibleForTesting
    public static void setShouldEnforceLimitOnLegacyMethods(boolean z2) {
        shouldEnforceLimitOnLegacyMethods.set(z2);
    }

    private void skipLineTerminator(Charset charset) {
        if (readCharacterIfInList(charset, CR_AND_LF) == '\r') {
            readCharacterIfInList(charset, LF);
        }
    }

    public int bytesLeft() {
        return Math.max(this.limit - this.position, 0);
    }

    public int capacity() {
        return this.data.length;
    }

    public void ensureCapacity(int i2) {
        if (i2 > capacity()) {
            this.data = Arrays.copyOf(this.data, i2);
        }
    }

    public byte[] getData() {
        return this.data;
    }

    public int getPosition() {
        return this.position;
    }

    public int limit() {
        return this.limit;
    }

    public char peekChar() {
        return peekChar(ByteOrder.BIG_ENDIAN, 0);
    }

    @Deprecated
    public char peekChar(Charset charset) {
        int iPeekUnsignedByte;
        Preconditions.checkArgument(SUPPORTED_CHARSETS_FOR_READLINE.contains(charset), "Unsupported charset: %s", charset);
        if (bytesLeft() != 0) {
            if (charset.equals(StandardCharsets.US_ASCII)) {
                iPeekUnsignedByte = peekUnsignedByte();
            } else if (charset.equals(StandardCharsets.UTF_8)) {
                if ((this.data[this.position] & 128) == 0) {
                    iPeekUnsignedByte = peekUnsignedByte();
                }
            } else if (bytesLeft() >= 2) {
                return peekChar(charset.equals(StandardCharsets.UTF_16LE) ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN, 0);
            }
            return (char) iPeekUnsignedByte;
        }
        return (char) 0;
    }

    public int peekCodePoint(Charset charset) {
        int iPeekCodePointAndSize = peekCodePointAndSize(charset);
        return iPeekCodePointAndSize != 0 ? Ints.checkedCast(iPeekCodePointAndSize >>> 8) : INVALID_CODE_POINT;
    }

    public int peekInt() {
        if (bytesLeft() >= 4) {
            int i2 = readInt();
            this.position -= 4;
            return i2;
        }
        throw new IndexOutOfBoundsException("position=" + this.position + ", limit=" + this.limit);
    }

    public int peekUnsignedByte() {
        maybeAssertAtLeastBytesLeftForLegacyMethod(1);
        return this.data[this.position] & 255;
    }

    public int peekUnsignedInt24() {
        if (bytesLeft() >= 3) {
            int unsignedInt24 = readUnsignedInt24();
            this.position -= 3;
            return unsignedInt24;
        }
        throw new IndexOutOfBoundsException("position=" + this.position + ", limit=" + this.limit);
    }

    public void readBytes(ParsableBitArray parsableBitArray, int i2) {
        readBytes(parsableBitArray.data, 0, i2);
        parsableBitArray.setPosition(0);
    }

    public void readBytes(ByteBuffer byteBuffer, int i2) {
        maybeAssertAtLeastBytesLeftForLegacyMethod(i2);
        byteBuffer.put(this.data, this.position, i2);
        this.position += i2;
    }

    public void readBytes(byte[] bArr, int i2, int i3) {
        maybeAssertAtLeastBytesLeftForLegacyMethod(i3);
        System.arraycopy(this.data, this.position, bArr, i2, i3);
        this.position += i3;
    }

    @Nullable
    public String readDelimiterTerminatedString(char c2) {
        if (bytesLeft() == 0) {
            return null;
        }
        int i2 = this.position;
        while (i2 < this.limit && this.data[i2] != c2) {
            i2++;
        }
        byte[] bArr = this.data;
        int i3 = this.position;
        String strFromUtf8Bytes = Util.fromUtf8Bytes(bArr, i3, i2 - i3);
        this.position = i2;
        if (i2 < this.limit) {
            this.position = i2 + 1;
        }
        return strFromUtf8Bytes;
    }

    public double readDouble() {
        return Double.longBitsToDouble(readLong());
    }

    public float readFloat() {
        return Float.intBitsToFloat(readInt());
    }

    public int readInt() {
        maybeAssertAtLeastBytesLeftForLegacyMethod(4);
        byte[] bArr = this.data;
        int i2 = this.position;
        int i3 = i2 + 1;
        this.position = i3;
        int i4 = (bArr[i2] & 255) << 24;
        int i5 = i2 + 2;
        this.position = i5;
        int i6 = ((bArr[i3] & 255) << 16) | i4;
        int i7 = i2 + 3;
        this.position = i7;
        int i8 = i6 | ((bArr[i5] & 255) << 8);
        this.position = i2 + 4;
        return (bArr[i7] & 255) | i8;
    }

    public int readInt24() {
        maybeAssertAtLeastBytesLeftForLegacyMethod(3);
        byte[] bArr = this.data;
        int i2 = this.position;
        int i3 = i2 + 1;
        this.position = i3;
        int i4 = ((bArr[i2] & 255) << 24) >> 8;
        int i5 = i2 + 2;
        this.position = i5;
        int i6 = ((bArr[i3] & 255) << 8) | i4;
        this.position = i2 + 3;
        return (bArr[i5] & 255) | i6;
    }

    @Nullable
    public String readLine() {
        return readLine(StandardCharsets.UTF_8);
    }

    @Nullable
    public String readLine(Charset charset) {
        Preconditions.checkArgument(SUPPORTED_CHARSETS_FOR_READLINE.contains(charset), "Unsupported charset: %s", charset);
        if (bytesLeft() == 0) {
            return null;
        }
        if (!charset.equals(StandardCharsets.US_ASCII)) {
            readUtfCharsetFromBom();
        }
        String string = readString(findNextLineTerminator(charset) - this.position, charset);
        if (this.position == this.limit) {
            return string;
        }
        skipLineTerminator(charset);
        return string;
    }

    public int readLittleEndianInt() {
        maybeAssertAtLeastBytesLeftForLegacyMethod(4);
        byte[] bArr = this.data;
        int i2 = this.position;
        int i3 = i2 + 1;
        this.position = i3;
        int i4 = bArr[i2] & 255;
        int i5 = i2 + 2;
        this.position = i5;
        int i6 = ((bArr[i3] & 255) << 8) | i4;
        int i7 = i2 + 3;
        this.position = i7;
        int i8 = i6 | ((bArr[i5] & 255) << 16);
        this.position = i2 + 4;
        return ((bArr[i7] & 255) << 24) | i8;
    }

    public int readLittleEndianInt24() {
        maybeAssertAtLeastBytesLeftForLegacyMethod(3);
        byte[] bArr = this.data;
        int i2 = this.position;
        int i3 = i2 + 1;
        this.position = i3;
        int i4 = bArr[i2] & 255;
        int i5 = i2 + 2;
        this.position = i5;
        int i6 = ((bArr[i3] & 255) << 8) | i4;
        this.position = i2 + 3;
        return ((bArr[i5] & 255) << 16) | i6;
    }

    public long readLittleEndianLong() {
        maybeAssertAtLeastBytesLeftForLegacyMethod(8);
        byte[] bArr = this.data;
        int i2 = this.position;
        int i3 = i2 + 1;
        this.position = i3;
        long j2 = ((long) bArr[i2]) & 255;
        int i4 = i2 + 2;
        this.position = i4;
        long j3 = j2 | ((((long) bArr[i3]) & 255) << 8);
        int i5 = i2 + 3;
        this.position = i5;
        long j4 = j3 | ((((long) bArr[i4]) & 255) << 16);
        int i6 = i2 + 4;
        this.position = i6;
        long j5 = j4 | ((((long) bArr[i5]) & 255) << 24);
        int i7 = i2 + 5;
        this.position = i7;
        long j6 = j5 | ((((long) bArr[i6]) & 255) << 32);
        int i8 = i2 + 6;
        this.position = i8;
        long j7 = j6 | ((((long) bArr[i7]) & 255) << 40);
        int i9 = i2 + 7;
        this.position = i9;
        long j8 = j7 | ((((long) bArr[i8]) & 255) << 48);
        this.position = i2 + 8;
        return ((((long) bArr[i9]) & 255) << 56) | j8;
    }

    public short readLittleEndianShort() {
        maybeAssertAtLeastBytesLeftForLegacyMethod(2);
        byte[] bArr = this.data;
        int i2 = this.position;
        int i3 = i2 + 1;
        this.position = i3;
        int i4 = bArr[i2] & 255;
        this.position = i2 + 2;
        return (short) (((bArr[i3] & 255) << 8) | i4);
    }

    public long readLittleEndianUnsignedInt() {
        maybeAssertAtLeastBytesLeftForLegacyMethod(4);
        byte[] bArr = this.data;
        int i2 = this.position;
        int i3 = i2 + 1;
        this.position = i3;
        long j2 = ((long) bArr[i2]) & 255;
        int i4 = i2 + 2;
        this.position = i4;
        long j3 = j2 | ((((long) bArr[i3]) & 255) << 8);
        int i5 = i2 + 3;
        this.position = i5;
        long j4 = j3 | ((((long) bArr[i4]) & 255) << 16);
        this.position = i2 + 4;
        return ((((long) bArr[i5]) & 255) << 24) | j4;
    }

    public int readLittleEndianUnsignedInt24() {
        maybeAssertAtLeastBytesLeftForLegacyMethod(3);
        byte[] bArr = this.data;
        int i2 = this.position;
        int i3 = i2 + 1;
        this.position = i3;
        int i4 = bArr[i2] & 255;
        int i5 = i2 + 2;
        this.position = i5;
        int i6 = ((bArr[i3] & 255) << 8) | i4;
        this.position = i2 + 3;
        return ((bArr[i5] & 255) << 16) | i6;
    }

    public int readLittleEndianUnsignedIntToInt() {
        int littleEndianInt = readLittleEndianInt();
        if (littleEndianInt >= 0) {
            return littleEndianInt;
        }
        throw new IllegalStateException(j$a$$ExternalSyntheticOutline1.m(littleEndianInt, "Top bit not zero: "));
    }

    public int readLittleEndianUnsignedShort() {
        maybeAssertAtLeastBytesLeftForLegacyMethod(2);
        byte[] bArr = this.data;
        int i2 = this.position;
        int i3 = i2 + 1;
        this.position = i3;
        int i4 = bArr[i2] & 255;
        this.position = i2 + 2;
        return ((bArr[i3] & 255) << 8) | i4;
    }

    public long readLong() {
        maybeAssertAtLeastBytesLeftForLegacyMethod(8);
        byte[] bArr = this.data;
        int i2 = this.position;
        int i3 = i2 + 1;
        this.position = i3;
        long j2 = (((long) bArr[i2]) & 255) << 56;
        int i4 = i2 + 2;
        this.position = i4;
        long j3 = j2 | ((((long) bArr[i3]) & 255) << 48);
        int i5 = i2 + 3;
        this.position = i5;
        long j4 = j3 | ((((long) bArr[i4]) & 255) << 40);
        int i6 = i2 + 4;
        this.position = i6;
        long j5 = j4 | ((((long) bArr[i5]) & 255) << 32);
        int i7 = i2 + 5;
        this.position = i7;
        long j6 = j5 | ((((long) bArr[i6]) & 255) << 24);
        int i8 = i2 + 6;
        this.position = i8;
        long j7 = j6 | ((((long) bArr[i7]) & 255) << 16);
        int i9 = i2 + 7;
        this.position = i9;
        long j8 = j7 | ((((long) bArr[i8]) & 255) << 8);
        this.position = i2 + 8;
        return (((long) bArr[i9]) & 255) | j8;
    }

    @Nullable
    public String readNullTerminatedString() {
        return readDelimiterTerminatedString((char) 0);
    }

    public String readNullTerminatedString(int i2) {
        maybeAssertAtLeastBytesLeftForLegacyMethod(i2);
        if (i2 == 0) {
            return "";
        }
        int i3 = this.position;
        int i4 = (i3 + i2) - 1;
        String strFromUtf8Bytes = Util.fromUtf8Bytes(this.data, i3, (i4 >= this.limit || this.data[i4] != 0) ? i2 : i2 - 1);
        this.position += i2;
        return strFromUtf8Bytes;
    }

    public short readShort() {
        maybeAssertAtLeastBytesLeftForLegacyMethod(2);
        byte[] bArr = this.data;
        int i2 = this.position;
        int i3 = i2 + 1;
        this.position = i3;
        int i4 = (bArr[i2] & 255) << 8;
        this.position = i2 + 2;
        return (short) ((bArr[i3] & 255) | i4);
    }

    public String readString(int i2) {
        return readString(i2, StandardCharsets.UTF_8);
    }

    public String readString(int i2, Charset charset) {
        maybeAssertAtLeastBytesLeftForLegacyMethod(i2);
        String str = new String(this.data, this.position, i2, charset);
        this.position += i2;
        return str;
    }

    public int readSynchSafeInt() {
        return readUnsignedByte() | (readUnsignedByte() << 21) | (readUnsignedByte() << 14) | (readUnsignedByte() << 7);
    }

    public int readUnsignedByte() {
        maybeAssertAtLeastBytesLeftForLegacyMethod(1);
        byte[] bArr = this.data;
        int i2 = this.position;
        this.position = i2 + 1;
        return bArr[i2] & 255;
    }

    public int readUnsignedFixedPoint1616() {
        maybeAssertAtLeastBytesLeftForLegacyMethod(4);
        byte[] bArr = this.data;
        int i2 = this.position;
        int i3 = i2 + 1;
        this.position = i3;
        int i4 = (bArr[i2] & 255) << 8;
        this.position = i2 + 2;
        int i5 = (bArr[i3] & 255) | i4;
        this.position = i2 + 4;
        return i5;
    }

    public long readUnsignedInt() {
        maybeAssertAtLeastBytesLeftForLegacyMethod(4);
        byte[] bArr = this.data;
        int i2 = this.position;
        int i3 = i2 + 1;
        this.position = i3;
        long j2 = (((long) bArr[i2]) & 255) << 24;
        int i4 = i2 + 2;
        this.position = i4;
        long j3 = j2 | ((((long) bArr[i3]) & 255) << 16);
        int i5 = i2 + 3;
        this.position = i5;
        long j4 = j3 | ((((long) bArr[i4]) & 255) << 8);
        this.position = i2 + 4;
        return (((long) bArr[i5]) & 255) | j4;
    }

    public int readUnsignedInt24() {
        maybeAssertAtLeastBytesLeftForLegacyMethod(3);
        byte[] bArr = this.data;
        int i2 = this.position;
        int i3 = i2 + 1;
        this.position = i3;
        int i4 = (bArr[i2] & 255) << 16;
        int i5 = i2 + 2;
        this.position = i5;
        int i6 = ((bArr[i3] & 255) << 8) | i4;
        this.position = i2 + 3;
        return (bArr[i5] & 255) | i6;
    }

    public int readUnsignedIntToInt() {
        int i2 = readInt();
        if (i2 >= 0) {
            return i2;
        }
        throw new IllegalStateException(j$a$$ExternalSyntheticOutline1.m(i2, "Top bit not zero: "));
    }

    public int readUnsignedLeb128ToInt() {
        return Ints.checkedCast(readUnsignedLeb128ToLong());
    }

    public long readUnsignedLeb128ToLong() {
        long j2 = 0;
        for (int i2 = 0; i2 < 9; i2++) {
            if (this.position == this.limit) {
                throw new IllegalStateException("Attempting to read a byte over the limit.");
            }
            long unsignedByte = readUnsignedByte();
            j2 |= (127 & unsignedByte) << (i2 * 7);
            if ((unsignedByte & 128) == 0) {
                return j2;
            }
        }
        return j2;
    }

    public long readUnsignedLongToLong() {
        long j2 = readLong();
        if (j2 >= 0) {
            return j2;
        }
        throw new IllegalStateException(AmbiguousColumnResolver$$ExternalSyntheticOutline0.m(j2, "Top bit not zero: "));
    }

    public int readUnsignedShort() {
        maybeAssertAtLeastBytesLeftForLegacyMethod(2);
        byte[] bArr = this.data;
        int i2 = this.position;
        int i3 = i2 + 1;
        this.position = i3;
        int i4 = (bArr[i2] & 255) << 8;
        this.position = i2 + 2;
        return (bArr[i3] & 255) | i4;
    }

    public long readUtf8EncodedLong() {
        int i2;
        maybeAssertAtLeastBytesLeftForLegacyMethod(1);
        long j2 = this.data[this.position];
        int i3 = 7;
        while (true) {
            if (i3 >= 0) {
                int i4 = 1 << i3;
                if ((((long) i4) & j2) == 0) {
                    if (i3 < 6) {
                        j2 &= (long) (i4 - 1);
                        i2 = 7 - i3;
                        break;
                    }
                    if (i3 == 7) {
                        i2 = 1;
                        break;
                    }
                } else {
                    i3--;
                }
            }
            i2 = 0;
            break;
        }
        if (i2 == 0) {
            throw new NumberFormatException(AmbiguousColumnResolver$$ExternalSyntheticOutline0.m(j2, "Invalid UTF-8 sequence first byte: "));
        }
        maybeAssertAtLeastBytesLeftForLegacyMethod(i2);
        for (int i5 = 1; i5 < i2; i5++) {
            byte b2 = this.data[this.position + i5];
            if ((b2 & 192) != 128) {
                throw new NumberFormatException(AmbiguousColumnResolver$$ExternalSyntheticOutline0.m(j2, "Invalid UTF-8 sequence continuation byte: "));
            }
            j2 = (j2 << 6) | ((long) (b2 & 63));
        }
        this.position += i2;
        return j2;
    }

    @Nullable
    public Charset readUtfCharsetFromBom() {
        if (bytesLeft() >= 3) {
            byte[] bArr = this.data;
            int i2 = this.position;
            if (bArr[i2] == -17 && bArr[i2 + 1] == -69 && bArr[i2 + 2] == -65) {
                this.position = i2 + 3;
                return StandardCharsets.UTF_8;
            }
        }
        if (bytesLeft() < 2) {
            return null;
        }
        byte[] bArr2 = this.data;
        int i3 = this.position;
        byte b2 = bArr2[i3];
        if (b2 == -2 && bArr2[i3 + 1] == -1) {
            this.position = i3 + 2;
            return StandardCharsets.UTF_16BE;
        }
        if (b2 != -1 || bArr2[i3 + 1] != -2) {
            return null;
        }
        this.position = i3 + 2;
        return StandardCharsets.UTF_16LE;
    }

    public void reset(int i2) {
        reset(capacity() < i2 ? new byte[i2] : this.data, i2);
    }

    public void reset(byte[] bArr) {
        reset(bArr, bArr.length);
    }

    public void reset(byte[] bArr, int i2) {
        this.data = bArr;
        this.limit = i2;
        this.position = 0;
    }

    public void setLimit(int i2) {
        Preconditions.checkArgument(i2 >= 0 && i2 <= this.data.length);
        this.limit = i2;
    }

    public void setPosition(int i2) {
        Preconditions.checkArgument(i2 >= 0 && i2 <= this.limit);
        this.position = i2;
    }

    public void skipBytes(int i2) {
        setPosition(this.position + i2);
    }

    public void skipLeb128() {
        while ((readUnsignedByte() & 128) != 0) {
        }
    }
}
