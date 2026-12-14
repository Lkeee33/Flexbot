package com.amazon.ion.impl.bin;

import androidx.compose.foundation.MarqueeAnimationMode$$ExternalSyntheticOutline0;
import androidx.room.AmbiguousColumnResolver$$ExternalSyntheticOutline0;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import java.io.Closeable;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes24.dex */
final class WriteBuffer implements Closeable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int BITS_PER_SURROGATE = 10;
    private static final char HIGH_SURROGATE_FIRST = 55296;
    private static final char HIGH_SURROGATE_LAST = 56319;
    private static final long INT16_SIGN_MASK = 32768;
    private static final long INT24_SIGN_MASK = 8388608;
    private static final long INT32_SIGN_MASK = 2147483648L;
    private static final long INT40_SIGN_MASK = 549755813888L;
    private static final long INT48_SIGN_MASK = 140737488355328L;
    private static final long INT56_SIGN_MASK = 36028797018963968L;
    private static final long INT64_SIGN_MASK = Long.MIN_VALUE;
    private static final long INT8_SIGN_MASK = 128;
    private static final char LOW_SURROGATE_FIRST = 56320;
    private static final char LOW_SURROGATE_LAST = 57343;
    private static final int SURROGATE_BASE = 65536;
    private static final int UINT_2_OCTET_SHIFT = 8;
    private static final int UINT_3_OCTET_SHIFT = 16;
    private static final int UINT_4_OCTET_SHIFT = 24;
    private static final int UINT_5_OCTET_SHIFT = 32;
    private static final int UINT_6_OCTET_SHIFT = 40;
    private static final int UINT_7_OCTET_SHIFT = 48;
    private static final int UINT_8_OCTET_SHIFT = 56;
    private static final int UTF8_2_OCTET_MIN_VALUE = 128;
    private static final int UTF8_2_OCTET_PREFIX_MASK = 192;
    private static final int UTF8_2_OCTET_SHIFT = 6;
    private static final int UTF8_3_OCTET_MIN_VALUE = 2048;
    private static final int UTF8_3_OCTET_PREFIX_MASK = 224;
    private static final int UTF8_3_OCTET_SHIFT = 12;
    private static final int UTF8_4_OCTET_PREFIX_MASK = 240;
    private static final int UTF8_4_OCTET_SHIFT = 18;
    private static final int UTF8_BITS_PER_FOLLOW_OCTET = 6;
    private static final int UTF8_FOLLOW_MASK = 63;
    private static final int UTF8_FOLLOW_PREFIX_MASK = 128;
    private static final long VAR_INT_10_OCTET_MIN_VALUE = 4611686018427387904L;
    private static final long VAR_INT_10_OCTET_SHIFT = 62;
    private static final long VAR_INT_2_OCTET_MIN_VALUE = 64;
    private static final long VAR_INT_3_OCTET_MIN_VALUE = 8192;
    private static final long VAR_INT_4_OCTET_MIN_VALUE = 1048576;
    private static final long VAR_INT_5_OCTET_MIN_VALUE = 134217728;
    private static final long VAR_INT_6_OCTET_MIN_VALUE = 17179869184L;
    private static final long VAR_INT_7_OCTET_MIN_VALUE = 2199023255552L;
    private static final long VAR_INT_8_OCTET_MIN_VALUE = 281474976710656L;
    private static final long VAR_INT_9_OCTET_MIN_VALUE = 36028797018963968L;
    private static final long VAR_INT_BITS_PER_OCTET = 7;
    private static final long VAR_INT_BITS_PER_SIGNED_OCTET = 6;
    private static final long VAR_INT_FINAL_OCTET_SIGNAL_MASK = 128;
    private static final long VAR_INT_MASK = 127;
    private static final long VAR_INT_SIGNBIT_OFF_MASK = 0;
    private static final long VAR_INT_SIGNBIT_ON_MASK = 64;
    private static final long VAR_INT_SIGNED_OCTET_MASK = 63;
    private static final long VAR_SINT_2_OCTET_SHIFT = 13;
    private static final long VAR_SINT_3_OCTET_SHIFT = 20;
    private static final long VAR_SINT_4_OCTET_SHIFT = 27;
    private static final long VAR_SINT_5_OCTET_SHIFT = 34;
    private static final long VAR_UINT_2_OCTET_MIN_VALUE = 128;
    private static final long VAR_UINT_2_OCTET_SHIFT = 7;
    private static final long VAR_UINT_3_OCTET_MIN_VALUE = 16384;
    private static final long VAR_UINT_3_OCTET_SHIFT = 14;
    private static final long VAR_UINT_4_OCTET_MIN_VALUE = 2097152;
    private static final long VAR_UINT_4_OCTET_SHIFT = 21;
    private static final long VAR_UINT_5_OCTET_MIN_VALUE = 268435456;
    private static final long VAR_UINT_5_OCTET_SHIFT = 28;
    private static final long VAR_UINT_6_OCTET_MIN_VALUE = 34359738368L;
    private static final long VAR_UINT_6_OCTET_SHIFT = 35;
    private static final long VAR_UINT_7_OCTET_MIN_VALUE = 4398046511104L;
    private static final long VAR_UINT_7_OCTET_SHIFT = 42;
    private static final long VAR_UINT_8_OCTET_MIN_VALUE = 562949953421312L;
    private static final long VAR_UINT_8_OCTET_SHIFT = 49;
    private static final long VAR_UINT_9_OCTET_MIN_VALUE = 72057594037927936L;
    private static final long VAR_UINT_9_OCTET_SHIFT = 56;
    private final BlockAllocator allocator;
    private final List<Block> blocks;
    private Block current;
    private Runnable endOfBlockCallBack;
    private int index;

    public WriteBuffer(BlockAllocator blockAllocator, Runnable runnable) {
        this.allocator = blockAllocator;
        ArrayList arrayList = new ArrayList();
        this.blocks = arrayList;
        allocateNewBlock();
        this.index = 0;
        this.current = (Block) arrayList.get(0);
        this.endOfBlockCallBack = runnable;
    }

    private void allocateNewBlock() {
        this.blocks.add(this.allocator.allocateBlock());
    }

    public static int fixedIntLength(long j2) {
        return ((64 - (j2 < 0 ? Long.numberOfLeadingZeros(~j2) : Long.numberOfLeadingZeros(j2))) / 8) + 1;
    }

    public static int fixedUIntLength(long j2) {
        return ((63 - Long.numberOfLeadingZeros(j2)) / 8) + 1;
    }

    public static int flexIntLength(long j2) {
        return ((64 - (j2 < 0 ? Long.numberOfLeadingZeros(~j2) : Long.numberOfLeadingZeros(j2))) / 7) + 1;
    }

    public static int flexUIntLength(long j2) {
        return ((63 - Long.numberOfLeadingZeros(j2)) / 7) + 1;
    }

    private int index(long j2) {
        return (int) (j2 / ((long) this.allocator.getBlockSize()));
    }

    private int offset(long j2) {
        return (int) (j2 % ((long) this.allocator.getBlockSize()));
    }

    private void shiftBytesLeftAcrossBlocks(int i2, int i3) {
        long jPosition = position();
        long j2 = jPosition - ((long) i2);
        long j3 = i3;
        long j4 = jPosition - j3;
        while (i2 > 0) {
            Block block = this.blocks.get(index(j2));
            int iOffset = offset(j2);
            long j5 = j2 - j3;
            Block block2 = this.blocks.get(index(j5));
            int iOffset2 = offset(j5);
            int iMin = Math.min(i2, Math.min(block.limit - iOffset, block2.limit - iOffset2));
            System.arraycopy(block.data, iOffset, block2.data, iOffset2, iMin);
            i2 -= iMin;
            j2 += (long) iMin;
        }
        int iIndex = index(j4);
        Block block3 = this.blocks.get(iIndex);
        block3.limit = offset(j4);
        for (int size = this.blocks.size() - 1; size > iIndex; size--) {
            this.blocks.remove(size).close();
        }
        this.current = block3;
        this.index = iIndex;
    }

    private void shiftBytesLeftWithinASingleBlock(int i2, int i3) {
        Block block = this.current;
        int i4 = block.limit - i2;
        byte[] bArr = block.data;
        System.arraycopy(bArr, i4, bArr, i4 - i3, i2);
        this.current.limit -= i3;
    }

    public static int varUIntLength(long j2) {
        if (j2 < 128) {
            return 1;
        }
        if (j2 < 16384) {
            return 2;
        }
        if (j2 < 2097152) {
            return 3;
        }
        if (j2 < VAR_UINT_5_OCTET_MIN_VALUE) {
            return 4;
        }
        if (j2 < VAR_UINT_6_OCTET_MIN_VALUE) {
            return 5;
        }
        if (j2 < VAR_UINT_7_OCTET_MIN_VALUE) {
            return 6;
        }
        if (j2 < VAR_UINT_8_OCTET_MIN_VALUE) {
            return 7;
        }
        return j2 < VAR_UINT_9_OCTET_MIN_VALUE ? 8 : 9;
    }

    private void writeBytesSlow(byte[] bArr, int i2, int i3) {
        while (i3 > 0) {
            Block block = this.current;
            int iMin = Math.min(i3, block.remaining());
            System.arraycopy(bArr, i2, block.data, block.limit, iMin);
            block.limit += iMin;
            i2 += iMin;
            i3 -= iMin;
            if (block.remaining() == 0) {
                if (this.index == this.blocks.size() - 1) {
                    allocateNewBlock();
                    this.endOfBlockCallBack.run();
                }
                int i4 = this.index + 1;
                this.index = i4;
                this.current = this.blocks.get(i4);
            }
        }
    }

    private int writeFixedIntOrUInt(long j2, int i2) {
        writeByte((byte) j2);
        if (i2 > 1) {
            writeByte((byte) (j2 >> 8));
            if (i2 > 2) {
                writeByte((byte) (j2 >> 16));
                if (i2 > 3) {
                    writeByte((byte) (j2 >> 24));
                    if (i2 > 4) {
                        writeByte((byte) (j2 >> 32));
                        if (i2 > 5) {
                            writeByte((byte) (j2 >> 40));
                            if (i2 > 6) {
                                writeByte((byte) (j2 >> 48));
                                if (i2 > 7) {
                                    writeByte((byte) (j2 >> VAR_UINT_9_OCTET_SHIFT));
                                }
                            }
                        }
                    }
                }
            }
        }
        return i2;
    }

    private int writeFlexIntOrUInt(long j2, int i2) {
        int i3;
        if (i2 == 1) {
            writeByte((byte) (((byte) (j2 << 1)) | 1));
            return i2;
        }
        if (i2 == 2) {
            writeByte((byte) (((byte) (j2 << 2)) | 2));
            writeByte((byte) (j2 >> 6));
            return i2;
        }
        if (i2 == 3) {
            writeByte((byte) (((byte) (j2 << 3)) | 4));
            writeByte((byte) (j2 >> 5));
            writeByte((byte) (j2 >> VAR_SINT_2_OCTET_SHIFT));
            return i2;
        }
        if (i2 == 4) {
            writeByte((byte) (((byte) (j2 << 4)) | 8));
            writeByte((byte) (j2 >> 4));
            writeByte((byte) (j2 >> 12));
            writeByte((byte) (j2 >> 20));
            return i2;
        }
        int i4 = 0;
        while (true) {
            i3 = i2 - 1;
            if (i4 >= i3 / 8) {
                break;
            }
            writeByte((byte) 0);
            i4++;
        }
        int i5 = i3 % 8;
        byte b2 = (byte) (1 << i5);
        int i6 = i5 + 1;
        writeByte((byte) (b2 | ((byte) (j2 << i6))));
        int i7 = 1;
        for (int i8 = i4 + 1; i8 < i2; i8++) {
            writeByte((byte) (j2 >> ((i7 * 8) - i6)));
            i7++;
        }
        return i2;
    }

    private void writeUInt16Slow(long j2) {
        writeByte((byte) (j2 >> 8));
        writeByte((byte) j2);
    }

    private void writeUInt24Slow(long j2) {
        writeByte((byte) (j2 >> 16));
        writeByte((byte) (j2 >> 8));
        writeByte((byte) j2);
    }

    private void writeUInt32Slow(long j2) {
        writeByte((byte) (j2 >> 24));
        writeByte((byte) (j2 >> 16));
        writeByte((byte) (j2 >> 8));
        writeByte((byte) j2);
    }

    private void writeUInt40Slow(long j2) {
        writeByte((byte) (j2 >> 32));
        writeByte((byte) (j2 >> 24));
        writeByte((byte) (j2 >> 16));
        writeByte((byte) (j2 >> 8));
        writeByte((byte) j2);
    }

    private void writeUInt48Slow(long j2) {
        writeByte((byte) (j2 >> 40));
        writeByte((byte) (j2 >> 32));
        writeByte((byte) (j2 >> 24));
        writeByte((byte) (j2 >> 16));
        writeByte((byte) (j2 >> 8));
        writeByte((byte) j2);
    }

    private void writeUInt56Slow(long j2) {
        writeByte((byte) (j2 >> 48));
        writeByte((byte) (j2 >> 40));
        writeByte((byte) (j2 >> 32));
        writeByte((byte) (j2 >> 24));
        writeByte((byte) (j2 >> 16));
        writeByte((byte) (j2 >> 8));
        writeByte((byte) j2);
    }

    private void writeUInt64Slow(long j2) {
        writeByte((byte) (j2 >> VAR_UINT_9_OCTET_SHIFT));
        writeByte((byte) (j2 >> 48));
        writeByte((byte) (j2 >> 40));
        writeByte((byte) (j2 >> 32));
        writeByte((byte) (j2 >> 24));
        writeByte((byte) (j2 >> 16));
        writeByte((byte) (j2 >> 8));
        writeByte((byte) j2);
    }

    private int writeUTF8Slow(CharSequence charSequence, int i2, int i3) {
        int i4 = 0;
        while (i3 > 0) {
            char cCharAt = charSequence.charAt(i2);
            if (cCharAt >= 56320 && cCharAt <= 57343) {
                throw new IllegalArgumentException(j$a$$ExternalSyntheticOutline1.m(cCharAt, "Unpaired low surrogate: "));
            }
            if (cCharAt >= 55296 && cCharAt <= 56319) {
                i2++;
                i3--;
                if (i3 == 0) {
                    throw new IllegalArgumentException(MarqueeAnimationMode$$ExternalSyntheticOutline0.m("Unpaired low surrogate at end of character sequence: ", cCharAt));
                }
                char cCharAt2 = charSequence.charAt(i2);
                if (cCharAt2 < 56320 || cCharAt2 > 57343) {
                    throw new IllegalArgumentException("Low surrogate with unpaired high surrogate: " + cCharAt + " + " + ((int) cCharAt2));
                }
                int i5 = (((cCharAt - 55296) << 10) | (cCharAt2 - 56320)) + 65536;
                writeByte((byte) ((i5 >> 18) | 240));
                writeByte((byte) (((i5 >> 12) & 63) | 128));
                writeByte((byte) (((i5 >> 6) & 63) | 128));
                writeByte((byte) ((i5 & 63) | 128));
                i4 += 4;
            } else if (cCharAt < 128) {
                writeByte((byte) cCharAt);
                i4++;
            } else if (cCharAt < 2048) {
                writeByte((byte) ((cCharAt >> 6) | 192));
                writeByte((byte) ((cCharAt & '?') | 128));
                i4 += 2;
            } else {
                writeByte((byte) ((cCharAt >> '\f') | 224));
                writeByte((byte) (((cCharAt >> 6) & 63) | 128));
                writeByte((byte) ((cCharAt & '?') | 128));
                i4 += 3;
            }
            i2++;
            i3--;
        }
        return i4;
    }

    private int writeUTF8UpTo2Byte(CharSequence charSequence, int i2, int i3) {
        if (i3 * 2 > remaining()) {
            return writeUTF8Slow(charSequence, i2, i3);
        }
        Block block = this.current;
        int i4 = block.limit;
        char cCharAt = 0;
        int i5 = 0;
        while (i3 > 0) {
            cCharAt = charSequence.charAt(i2);
            if (cCharAt >= 2048) {
                break;
            }
            if (cCharAt < 128) {
                block.data[i4] = (byte) cCharAt;
                i5++;
                i4++;
            } else {
                byte[] bArr = block.data;
                int i6 = i4 + 1;
                bArr[i4] = (byte) ((cCharAt >> 6) | 192);
                i4 += 2;
                bArr[i6] = (byte) (128 | (cCharAt & '?'));
                i5 += 2;
            }
            i2++;
            i3--;
        }
        block.limit = i4;
        if (i3 <= 0) {
            return i5;
        }
        if (cCharAt < 56320 || cCharAt > 57343) {
            return i5 + ((cCharAt < 55296 || cCharAt > 56319) ? writeUTF8UpTo3Byte(charSequence, i2, i3) : writeUTF8Slow(charSequence, i2, i3));
        }
        throw new IllegalArgumentException(MarqueeAnimationMode$$ExternalSyntheticOutline0.m("Unpaired low surrogate: ", cCharAt));
    }

    private int writeUTF8UpTo3Byte(CharSequence charSequence, int i2, int i3) {
        if (i3 * 3 > remaining()) {
            return writeUTF8Slow(charSequence, i2, i3);
        }
        Block block = this.current;
        int i4 = block.limit;
        int i5 = 0;
        while (i3 > 0) {
            char cCharAt = charSequence.charAt(i2);
            if (cCharAt >= 56320 && cCharAt <= 57343) {
                throw new IllegalArgumentException(MarqueeAnimationMode$$ExternalSyntheticOutline0.m("Unpaired low surrogate: ", cCharAt));
            }
            if (cCharAt >= 55296 && cCharAt <= 56319) {
                break;
            }
            if (cCharAt < 128) {
                block.data[i4] = (byte) cCharAt;
                i5++;
                i4++;
            } else if (cCharAt < 2048) {
                byte[] bArr = block.data;
                int i6 = i4 + 1;
                bArr[i4] = (byte) ((cCharAt >> 6) | 192);
                i4 += 2;
                bArr[i6] = (byte) ((cCharAt & '?') | 128);
                i5 += 2;
            } else {
                byte[] bArr2 = block.data;
                bArr2[i4] = (byte) ((cCharAt >> '\f') | 224);
                int i7 = i4 + 2;
                bArr2[i4 + 1] = (byte) (((cCharAt >> 6) & 63) | 128);
                i4 += 3;
                bArr2[i7] = (byte) ((cCharAt & '?') | 128);
                i5 += 3;
            }
            i2++;
            i3--;
        }
        block.limit = i4;
        return i3 > 0 ? i5 + writeUTF8Slow(charSequence, i2, i3) : i5;
    }

    private int writeVarIntSlow(long j2, long j3) {
        int i2;
        if (j2 >= 4611686018427387904L) {
            writeUInt8(((j2 >> VAR_INT_10_OCTET_SHIFT) & VAR_INT_SIGNED_OCTET_MASK) | j3);
            i2 = 2;
        } else {
            i2 = 1;
        }
        if (j2 >= 36028797018963968L) {
            long j4 = j2 >> VAR_UINT_9_OCTET_SHIFT;
            writeUInt8(i2 == 1 ? (j4 & VAR_INT_SIGNED_OCTET_MASK) | j3 : j4 & VAR_INT_MASK);
            i2++;
        }
        if (j2 >= VAR_INT_8_OCTET_MIN_VALUE) {
            long j5 = j2 >> VAR_UINT_8_OCTET_SHIFT;
            writeUInt8(i2 == 1 ? (j5 & VAR_INT_SIGNED_OCTET_MASK) | j3 : j5 & VAR_INT_MASK);
            i2++;
        }
        if (j2 >= VAR_INT_7_OCTET_MIN_VALUE) {
            long j6 = j2 >> VAR_UINT_7_OCTET_SHIFT;
            writeUInt8(i2 == 1 ? (j6 & VAR_INT_SIGNED_OCTET_MASK) | j3 : j6 & VAR_INT_MASK);
            i2++;
        }
        if (j2 >= VAR_INT_6_OCTET_MIN_VALUE) {
            long j7 = j2 >> VAR_UINT_6_OCTET_SHIFT;
            writeUInt8(i2 == 1 ? (j7 & VAR_INT_SIGNED_OCTET_MASK) | j3 : j7 & VAR_INT_MASK);
            i2++;
        }
        if (j2 >= VAR_INT_5_OCTET_MIN_VALUE) {
            long j8 = j2 >> VAR_UINT_5_OCTET_SHIFT;
            writeUInt8(i2 == 1 ? (j8 & VAR_INT_SIGNED_OCTET_MASK) | j3 : j8 & VAR_INT_MASK);
            i2++;
        }
        if (j2 >= 1048576) {
            long j9 = j2 >> VAR_UINT_4_OCTET_SHIFT;
            writeUInt8(i2 == 1 ? (j9 & VAR_INT_SIGNED_OCTET_MASK) | j3 : j9 & VAR_INT_MASK);
            i2++;
        }
        if (j2 >= 8192) {
            long j10 = j2 >> VAR_UINT_3_OCTET_SHIFT;
            writeUInt8(i2 == 1 ? (j10 & VAR_INT_SIGNED_OCTET_MASK) | j3 : j10 & VAR_INT_MASK);
            i2++;
        }
        if (j2 >= 64) {
            long j11 = j2 >> 7;
            writeUInt8(i2 == 1 ? (j11 & VAR_INT_SIGNED_OCTET_MASK) | j3 : j11 & VAR_INT_MASK);
            i2++;
        }
        writeUInt8((i2 == 1 ? (j2 & VAR_INT_SIGNED_OCTET_MASK) | j3 : j2 & VAR_INT_MASK) | 128);
        return i2;
    }

    private int writeVarUIntDirect2(long j2) {
        Block block = this.current;
        byte[] bArr = block.data;
        int i2 = block.limit;
        bArr[i2] = (byte) ((j2 >> 7) & VAR_INT_MASK);
        bArr[i2 + 1] = (byte) ((j2 & VAR_INT_MASK) | 128);
        block.limit = i2 + 2;
        return 2;
    }

    private void writeVarUIntDirect2StraddlingAt(int i2, int i3, long j2) {
        this.blocks.get(i2).data[i3] = (byte) ((j2 >> 7) & VAR_INT_MASK);
        this.blocks.get(i2 + 1).data[0] = (byte) ((j2 & VAR_INT_MASK) | 128);
    }

    private int writeVarUIntDirect3(long j2) {
        Block block = this.current;
        byte[] bArr = block.data;
        int i2 = block.limit;
        bArr[i2] = (byte) ((j2 >> VAR_UINT_3_OCTET_SHIFT) & VAR_INT_MASK);
        bArr[i2 + 1] = (byte) ((j2 >> 7) & VAR_INT_MASK);
        bArr[i2 + 2] = (byte) ((j2 & VAR_INT_MASK) | 128);
        block.limit = i2 + 3;
        return 3;
    }

    private int writeVarUIntDirect4(long j2) {
        Block block = this.current;
        byte[] bArr = block.data;
        int i2 = block.limit;
        bArr[i2] = (byte) ((j2 >> VAR_UINT_4_OCTET_SHIFT) & VAR_INT_MASK);
        bArr[i2 + 1] = (byte) ((j2 >> VAR_UINT_3_OCTET_SHIFT) & VAR_INT_MASK);
        bArr[i2 + 2] = (byte) ((j2 >> 7) & VAR_INT_MASK);
        bArr[i2 + 3] = (byte) ((j2 & VAR_INT_MASK) | 128);
        block.limit = i2 + 4;
        return 4;
    }

    private int writeVarUIntDirect5(long j2) {
        Block block = this.current;
        byte[] bArr = block.data;
        int i2 = block.limit;
        bArr[i2] = (byte) ((j2 >> VAR_UINT_5_OCTET_SHIFT) & VAR_INT_MASK);
        bArr[i2 + 1] = (byte) ((j2 >> VAR_UINT_4_OCTET_SHIFT) & VAR_INT_MASK);
        bArr[i2 + 2] = (byte) ((j2 >> VAR_UINT_3_OCTET_SHIFT) & VAR_INT_MASK);
        bArr[i2 + 3] = (byte) ((j2 >> 7) & VAR_INT_MASK);
        bArr[i2 + 4] = (byte) ((j2 & VAR_INT_MASK) | 128);
        block.limit = i2 + 5;
        return 5;
    }

    private int writeVarUIntSlow(long j2) {
        int i2;
        if (j2 >= VAR_UINT_9_OCTET_MIN_VALUE) {
            writeUInt8((j2 >> VAR_UINT_9_OCTET_SHIFT) & VAR_INT_MASK);
            i2 = 2;
        } else {
            i2 = 1;
        }
        if (j2 >= VAR_UINT_8_OCTET_MIN_VALUE) {
            writeUInt8((j2 >> VAR_UINT_8_OCTET_SHIFT) & VAR_INT_MASK);
            i2++;
        }
        if (j2 >= VAR_UINT_7_OCTET_MIN_VALUE) {
            writeUInt8((j2 >> VAR_UINT_7_OCTET_SHIFT) & VAR_INT_MASK);
            i2++;
        }
        if (j2 >= VAR_UINT_6_OCTET_MIN_VALUE) {
            writeUInt8((j2 >> VAR_UINT_6_OCTET_SHIFT) & VAR_INT_MASK);
            i2++;
        }
        if (j2 >= VAR_UINT_5_OCTET_MIN_VALUE) {
            writeUInt8((j2 >> VAR_UINT_5_OCTET_SHIFT) & VAR_INT_MASK);
            i2++;
        }
        if (j2 >= 2097152) {
            writeUInt8((j2 >> VAR_UINT_4_OCTET_SHIFT) & VAR_INT_MASK);
            i2++;
        }
        if (j2 >= 16384) {
            writeUInt8((j2 >> VAR_UINT_3_OCTET_SHIFT) & VAR_INT_MASK);
            i2++;
        }
        if (j2 >= 128) {
            writeUInt8((j2 >> 7) & VAR_INT_MASK);
            i2++;
        }
        writeUInt8((j2 & VAR_INT_MASK) | 128);
        return i2;
    }

    public static void writeVarUIntTo(OutputStream outputStream, long j2) throws IOException {
        if (j2 >= VAR_UINT_9_OCTET_MIN_VALUE) {
            outputStream.write((int) ((j2 >> VAR_UINT_9_OCTET_SHIFT) & VAR_INT_MASK));
        }
        if (j2 >= VAR_UINT_8_OCTET_MIN_VALUE) {
            outputStream.write((int) ((j2 >> VAR_UINT_8_OCTET_SHIFT) & VAR_INT_MASK));
        }
        if (j2 >= VAR_UINT_7_OCTET_MIN_VALUE) {
            outputStream.write((int) ((j2 >> VAR_UINT_7_OCTET_SHIFT) & VAR_INT_MASK));
        }
        if (j2 >= VAR_UINT_6_OCTET_MIN_VALUE) {
            outputStream.write((int) ((j2 >> VAR_UINT_6_OCTET_SHIFT) & VAR_INT_MASK));
        }
        if (j2 >= VAR_UINT_5_OCTET_MIN_VALUE) {
            outputStream.write((int) ((j2 >> VAR_UINT_5_OCTET_SHIFT) & VAR_INT_MASK));
        }
        if (j2 >= 2097152) {
            outputStream.write((int) ((j2 >> VAR_UINT_4_OCTET_SHIFT) & VAR_INT_MASK));
        }
        if (j2 >= 16384) {
            outputStream.write((int) ((j2 >> VAR_UINT_3_OCTET_SHIFT) & VAR_INT_MASK));
        }
        if (j2 >= 128) {
            outputStream.write((int) ((j2 >> 7) & VAR_INT_MASK));
        }
        outputStream.write((int) (((j2 & VAR_INT_MASK) | 128) & 255));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Iterator<Block> it = this.blocks.iterator();
        while (it.hasNext()) {
            it.next().close();
        }
        this.blocks.clear();
    }

    public long position() {
        return (((long) this.index) * ((long) this.allocator.getBlockSize())) + ((long) this.current.limit);
    }

    public int remaining() {
        return this.current.remaining();
    }

    public void reset() {
        close();
        allocateNewBlock();
        this.index = 0;
        this.current = this.blocks.get(0);
    }

    public void shiftBytesLeft(int i2, int i3) {
        if (i3 == 0) {
            return;
        }
        if (this.current.limit >= i2 + i3) {
            shiftBytesLeftWithinASingleBlock(i2, i3);
        } else {
            shiftBytesLeftAcrossBlocks(i2, i3);
        }
    }

    public void truncate(long j2) {
        int iIndex = index(j2);
        int iOffset = offset(j2);
        Block block = this.blocks.get(iIndex);
        this.index = iIndex;
        block.limit = iOffset;
        this.current = block;
    }

    public void writeByte(byte b2) {
        if (remaining() < 1) {
            if (this.index == this.blocks.size() - 1) {
                allocateNewBlock();
            }
            int i2 = this.index + 1;
            this.index = i2;
            this.current = this.blocks.get(i2);
        }
        Block block = this.current;
        byte[] bArr = block.data;
        int i3 = block.limit;
        bArr[i3] = b2;
        block.limit = i3 + 1;
    }

    public void writeBytes(byte[] bArr) {
        writeBytes(bArr, 0, bArr.length);
    }

    public void writeBytes(byte[] bArr, int i2, int i3) {
        if (i3 > remaining()) {
            writeBytesSlow(bArr, i2, i3);
            return;
        }
        Block block = this.current;
        System.arraycopy(bArr, i2, block.data, block.limit, i3);
        block.limit += i3;
    }

    public int writeFixedInt(long j2) {
        return writeFixedIntOrUInt(j2, fixedIntLength(j2));
    }

    public int writeFixedUInt(long j2) {
        if (j2 >= 0) {
            return writeFixedIntOrUInt(j2, fixedUIntLength(j2));
        }
        throw new IllegalArgumentException(AmbiguousColumnResolver$$ExternalSyntheticOutline0.m(j2, "Attempted to write a FlexUInt for "));
    }

    public int writeFlexInt(long j2) {
        return writeFlexIntOrUInt(j2, flexIntLength(j2));
    }

    public int writeFlexUInt(long j2) {
        if (j2 >= 0) {
            return writeFlexIntOrUInt(j2, flexUIntLength(j2));
        }
        throw new IllegalArgumentException(AmbiguousColumnResolver$$ExternalSyntheticOutline0.m(j2, "Attempted to write a FlexUInt for "));
    }

    public void writeInt16(long j2) {
        if (j2 < 0) {
            j2 = (-j2) | 32768;
        }
        writeUInt16(j2);
    }

    public void writeInt24(long j2) {
        if (j2 < 0) {
            j2 = (-j2) | INT24_SIGN_MASK;
        }
        writeUInt24(j2);
    }

    public void writeInt32(long j2) {
        if (j2 < 0) {
            j2 = (-j2) | INT32_SIGN_MASK;
        }
        writeUInt32(j2);
    }

    public void writeInt40(long j2) {
        if (j2 < 0) {
            j2 = (-j2) | INT40_SIGN_MASK;
        }
        writeUInt40(j2);
    }

    public void writeInt48(long j2) {
        if (j2 < 0) {
            j2 = (-j2) | INT48_SIGN_MASK;
        }
        writeUInt48(j2);
    }

    public void writeInt56(long j2) {
        if (j2 < 0) {
            j2 = (-j2) | 36028797018963968L;
        }
        writeUInt56(j2);
    }

    public void writeInt64(long j2) {
        if (j2 < 0) {
            j2 = (-j2) | Long.MIN_VALUE;
        }
        writeUInt64(j2);
    }

    public void writeInt8(long j2) {
        if (j2 < 0) {
            j2 = (-j2) | 128;
        }
        writeUInt8(j2);
    }

    public void writeLowerNibbleAt(long j2, long j3) {
        int iIndex = index(j2);
        int iOffset = offset(j2);
        byte[] bArr = this.blocks.get(iIndex).data;
        bArr[iOffset] = (byte) ((((long) bArr[iOffset]) & 240) | j3);
    }

    public void writeTo(OutputStream outputStream) throws IOException {
        for (int i2 = 0; i2 <= this.index; i2++) {
            Block block = this.blocks.get(i2);
            outputStream.write(block.data, 0, block.limit);
        }
    }

    public void writeTo(OutputStream outputStream, long j2, long j3) throws IOException {
        while (j3 > 0) {
            int iIndex = index(j2);
            int iOffset = offset(j2);
            Block block = this.blocks.get(iIndex);
            int iMin = (int) Math.min(block.data.length - iOffset, j3);
            outputStream.write(block.data, iOffset, iMin);
            long j4 = iMin;
            j2 += j4;
            j3 -= j4;
        }
    }

    public void writeUInt16(long j2) {
        if (remaining() < 2) {
            writeUInt16Slow(j2);
            return;
        }
        Block block = this.current;
        byte[] bArr = block.data;
        int i2 = block.limit;
        bArr[i2] = (byte) (j2 >> 8);
        bArr[i2 + 1] = (byte) j2;
        block.limit = i2 + 2;
    }

    public void writeUInt24(long j2) {
        if (remaining() < 3) {
            writeUInt24Slow(j2);
            return;
        }
        Block block = this.current;
        byte[] bArr = block.data;
        int i2 = block.limit;
        bArr[i2] = (byte) (j2 >> 16);
        bArr[i2 + 1] = (byte) (j2 >> 8);
        bArr[i2 + 2] = (byte) j2;
        block.limit = i2 + 3;
    }

    public void writeUInt32(long j2) {
        if (remaining() < 4) {
            writeUInt32Slow(j2);
            return;
        }
        Block block = this.current;
        byte[] bArr = block.data;
        int i2 = block.limit;
        bArr[i2] = (byte) (j2 >> 24);
        bArr[i2 + 1] = (byte) (j2 >> 16);
        bArr[i2 + 2] = (byte) (j2 >> 8);
        bArr[i2 + 3] = (byte) j2;
        block.limit = i2 + 4;
    }

    public void writeUInt40(long j2) {
        if (remaining() < 5) {
            writeUInt40Slow(j2);
            return;
        }
        Block block = this.current;
        byte[] bArr = block.data;
        int i2 = block.limit;
        bArr[i2] = (byte) (j2 >> 32);
        bArr[i2 + 1] = (byte) (j2 >> 24);
        bArr[i2 + 2] = (byte) (j2 >> 16);
        bArr[i2 + 3] = (byte) (j2 >> 8);
        bArr[i2 + 4] = (byte) j2;
        block.limit = i2 + 5;
    }

    public void writeUInt48(long j2) {
        if (remaining() < 6) {
            writeUInt48Slow(j2);
            return;
        }
        Block block = this.current;
        byte[] bArr = block.data;
        int i2 = block.limit;
        bArr[i2] = (byte) (j2 >> 40);
        bArr[i2 + 1] = (byte) (j2 >> 32);
        bArr[i2 + 2] = (byte) (j2 >> 24);
        bArr[i2 + 3] = (byte) (j2 >> 16);
        bArr[i2 + 4] = (byte) (j2 >> 8);
        bArr[i2 + 5] = (byte) j2;
        block.limit = i2 + 6;
    }

    public void writeUInt56(long j2) {
        if (remaining() < 7) {
            writeUInt56Slow(j2);
            return;
        }
        Block block = this.current;
        byte[] bArr = block.data;
        int i2 = block.limit;
        bArr[i2] = (byte) (j2 >> 48);
        bArr[i2 + 1] = (byte) (j2 >> 40);
        bArr[i2 + 2] = (byte) (j2 >> 32);
        bArr[i2 + 3] = (byte) (j2 >> 24);
        bArr[i2 + 4] = (byte) (j2 >> 16);
        bArr[i2 + 5] = (byte) (j2 >> 8);
        bArr[i2 + 6] = (byte) j2;
        block.limit = i2 + 7;
    }

    public void writeUInt64(long j2) {
        if (remaining() < 8) {
            writeUInt64Slow(j2);
            return;
        }
        Block block = this.current;
        byte[] bArr = block.data;
        int i2 = block.limit;
        bArr[i2] = (byte) (j2 >> VAR_UINT_9_OCTET_SHIFT);
        bArr[i2 + 1] = (byte) (j2 >> 48);
        bArr[i2 + 2] = (byte) (j2 >> 40);
        bArr[i2 + 3] = (byte) (j2 >> 32);
        bArr[i2 + 4] = (byte) (j2 >> 24);
        bArr[i2 + 5] = (byte) (j2 >> 16);
        bArr[i2 + 6] = (byte) (j2 >> 8);
        bArr[i2 + 7] = (byte) j2;
        block.limit = i2 + 8;
    }

    public void writeUInt8(long j2) {
        writeByte((byte) j2);
    }

    public void writeUInt8At(long j2, long j3) {
        this.blocks.get(index(j2)).data[offset(j2)] = (byte) j3;
    }

    public int writeUTF8(CharSequence charSequence) {
        return writeUTF8(charSequence, 0, charSequence.length());
    }

    public int writeUTF8(CharSequence charSequence, int i2, int i3) {
        int iWriteUTF8UpTo3Byte;
        if (i3 > remaining()) {
            return writeUTF8Slow(charSequence, i2, i3);
        }
        Block block = this.current;
        int i4 = block.limit;
        int i5 = 0;
        char cCharAt = 0;
        while (i3 > 0) {
            cCharAt = charSequence.charAt(i2);
            if (cCharAt >= 128) {
                break;
            }
            block.data[i4] = (byte) cCharAt;
            i5++;
            i2++;
            i3--;
            i4++;
        }
        block.limit = i4;
        if (i3 <= 0) {
            return i5;
        }
        if (cCharAt < 2048) {
            iWriteUTF8UpTo3Byte = writeUTF8UpTo2Byte(charSequence, i2, i3);
        } else {
            if (cCharAt >= 56320 && cCharAt <= 57343) {
                throw new IllegalArgumentException(MarqueeAnimationMode$$ExternalSyntheticOutline0.m("Unpaired low surrogate: ", cCharAt));
            }
            iWriteUTF8UpTo3Byte = (cCharAt < 55296 || cCharAt > 56319) ? writeUTF8UpTo3Byte(charSequence, i2, i3) : writeUTF8Slow(charSequence, i2, i3);
        }
        return i5 + iWriteUTF8UpTo3Byte;
    }

    public int writeVarInt(long j2) {
        long j3 = j2 < 0 ? 64L : 0L;
        if (j2 < 0) {
            j2 = -j2;
        }
        if (j2 < 64) {
            writeUInt8((j2 & VAR_INT_SIGNED_OCTET_MASK) | 128 | j3);
            return 1;
        }
        long j4 = j2 < 0 ? 1L : 0L;
        int iRemaining = remaining();
        if (j2 < 8192 && iRemaining >= 2) {
            return writeVarUIntDirect2(j2 | (j4 << VAR_SINT_2_OCTET_SHIFT));
        }
        if (j2 < 1048576 && iRemaining >= 3) {
            return writeVarUIntDirect3(j2 | (j4 << 20));
        }
        if (j2 >= VAR_INT_5_OCTET_MIN_VALUE || iRemaining < 4) {
            return (j2 >= VAR_INT_6_OCTET_MIN_VALUE || iRemaining < 5) ? writeVarIntSlow(j2, j3) : writeVarUIntDirect5(j2 | (j4 << VAR_SINT_5_OCTET_SHIFT));
        }
        return writeVarUIntDirect4(j2 | (j4 << VAR_SINT_4_OCTET_SHIFT));
    }

    public int writeVarUInt(long j2) {
        if (j2 < 128) {
            writeUInt8((j2 & VAR_INT_MASK) | 128);
            return 1;
        }
        if (j2 < 16384) {
            return remaining() < 2 ? writeVarUIntSlow(j2) : writeVarUIntDirect2(j2);
        }
        if (j2 < 2097152) {
            return remaining() < 3 ? writeVarUIntSlow(j2) : writeVarUIntDirect3(j2);
        }
        if (j2 < VAR_UINT_5_OCTET_MIN_VALUE) {
            return remaining() < 4 ? writeVarUIntSlow(j2) : writeVarUIntDirect4(j2);
        }
        if (j2 < VAR_UINT_6_OCTET_MIN_VALUE && remaining() >= 5) {
            return writeVarUIntDirect5(j2);
        }
        return writeVarUIntSlow(j2);
    }

    public void writeVarUIntDirect1At(long j2, long j3) {
        writeUInt8At(j2, (j3 & VAR_INT_MASK) | 128);
    }

    public void writeVarUIntDirect2At(long j2, long j3) {
        int iIndex = index(j2);
        int iOffset = offset(j2);
        if (iOffset + 2 > this.allocator.getBlockSize()) {
            writeVarUIntDirect2StraddlingAt(iIndex, iOffset, j3);
            return;
        }
        byte[] bArr = this.blocks.get(iIndex).data;
        bArr[iOffset] = (byte) ((j3 >> 7) & VAR_INT_MASK);
        bArr[iOffset + 1] = (byte) ((j3 & VAR_INT_MASK) | 128);
    }
}
