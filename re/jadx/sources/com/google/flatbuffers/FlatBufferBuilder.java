package com.google.flatbuffers;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* JADX INFO: loaded from: classes15.dex */
public class FlatBufferBuilder {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int DEFAULT_BUFFER_SIZE = 1024;
    private static final int MAX_BUFFER_SIZE = 2147483639;
    public ByteBuffer bb;
    public final HeapByteBufferFactory bb_factory;
    public boolean finished;
    public int minalign;
    public boolean nested;
    public int num_vtables;
    public int object_start;
    public int space;
    public final Utf8 utf8;
    public int vector_num_elems;
    public int[] vtable;
    public int vtable_in_use;
    public int[] vtables;

    public static abstract class ByteBufferFactory {
        public abstract ByteBuffer newByteBuffer(int i2);
    }

    public static final class HeapByteBufferFactory extends ByteBufferFactory {
        public static final HeapByteBufferFactory INSTANCE = new HeapByteBufferFactory();

        @Override // com.google.flatbuffers.FlatBufferBuilder.ByteBufferFactory
        public final ByteBuffer newByteBuffer(int i2) {
            return ByteBuffer.allocate(i2).order(ByteOrder.LITTLE_ENDIAN);
        }
    }

    public FlatBufferBuilder() {
        this(1024);
    }

    public FlatBufferBuilder(int i2) {
        HeapByteBufferFactory heapByteBufferFactory = HeapByteBufferFactory.INSTANCE;
        Utf8 utf8 = Utf8.getDefault();
        this.minalign = 1;
        this.vtable = null;
        this.vtable_in_use = 0;
        this.nested = false;
        this.finished = false;
        this.vtables = new int[16];
        this.num_vtables = 0;
        this.vector_num_elems = 0;
        i2 = i2 <= 0 ? 1024 : i2;
        this.bb_factory = heapByteBufferFactory;
        ByteBuffer byteBufferNewByteBuffer = heapByteBufferFactory.newByteBuffer(i2);
        this.bb = byteBufferNewByteBuffer;
        this.utf8 = utf8;
        this.space = byteBufferNewByteBuffer.capacity();
    }

    public static ByteBuffer growByteBuffer(ByteBuffer byteBuffer, ByteBufferFactory byteBufferFactory) {
        int i2;
        int iCapacity = byteBuffer.capacity();
        if (iCapacity == 0) {
            i2 = 1024;
        } else {
            i2 = 2147483639;
            if (iCapacity == 2147483639) {
                throw new AssertionError("FlatBuffers: cannot grow buffer beyond 2 gigabytes.");
            }
            if (((-1073741824) & iCapacity) == 0) {
                i2 = iCapacity << 1;
            }
        }
        byteBuffer.position(0);
        ByteBuffer byteBufferNewByteBuffer = byteBufferFactory.newByteBuffer(i2);
        byteBufferNewByteBuffer.position(byteBufferNewByteBuffer.clear().capacity() - iCapacity);
        byteBufferNewByteBuffer.put(byteBuffer);
        return byteBufferNewByteBuffer;
    }

    public static boolean isFieldPresent(Table table, int i2) {
        return table.__offset(i2) != 0;
    }

    public final void addBoolean(int i2, boolean z2) {
        if (z2) {
            prep(1, 0);
            ByteBuffer byteBuffer = this.bb;
            int i3 = this.space - 1;
            this.space = i3;
            byteBuffer.put(i3, z2 ? (byte) 1 : (byte) 0);
            this.vtable[i2] = offset();
        }
    }

    public final void addOffset(int i2) {
        prep(4, 0);
        int iOffset = (offset() - i2) + 4;
        ByteBuffer byteBuffer = this.bb;
        int i3 = this.space - 4;
        this.space = i3;
        byteBuffer.putInt(i3, iOffset);
    }

    public final void addOffset(int i2, int i3) {
        if (i3 != 0) {
            addOffset(i3);
            this.vtable[i2] = offset();
        }
    }

    public final void addShort(short s2) {
        prep(2, 0);
        ByteBuffer byteBuffer = this.bb;
        int i2 = this.space - 2;
        this.space = i2;
        byteBuffer.putShort(i2, s2);
    }

    public final int createString(String str) {
        Utf8 utf8 = this.utf8;
        int iEncodedLength = utf8.encodedLength(str);
        prep(1, 0);
        ByteBuffer byteBuffer = this.bb;
        int i2 = this.space - 1;
        this.space = i2;
        byteBuffer.put(i2, (byte) 0);
        startVector(1, iEncodedLength, 1);
        ByteBuffer byteBuffer2 = this.bb;
        int i3 = this.space - iEncodedLength;
        this.space = i3;
        byteBuffer2.position(i3);
        utf8.encodeUtf8(str, this.bb);
        return endVector();
    }

    public final int endTable() {
        int i2;
        if (this.vtable == null || !this.nested) {
            throw new AssertionError("FlatBuffers: endTable called without startTable");
        }
        prep(4, 0);
        ByteBuffer byteBuffer = this.bb;
        int i3 = this.space - 4;
        this.space = i3;
        byteBuffer.putInt(i3, 0);
        int iOffset = offset();
        int i4 = this.vtable_in_use - 1;
        while (i4 >= 0 && this.vtable[i4] == 0) {
            i4--;
        }
        for (int i5 = i4; i5 >= 0; i5--) {
            int i6 = this.vtable[i5];
            addShort((short) (i6 != 0 ? iOffset - i6 : 0));
        }
        addShort((short) (iOffset - this.object_start));
        addShort((short) ((i4 + 3) * 2));
        int i7 = 0;
        loop2: while (true) {
            if (i7 >= this.num_vtables) {
                i2 = 0;
                break;
            }
            int iCapacity = this.bb.capacity() - this.vtables[i7];
            int i8 = this.space;
            short s2 = this.bb.getShort(iCapacity);
            if (s2 == this.bb.getShort(i8)) {
                int i9 = 2;
                while (true) {
                    if (i9 >= s2) {
                        i2 = this.vtables[i7];
                        break loop2;
                    }
                    if (this.bb.getShort(iCapacity + i9) != this.bb.getShort(i8 + i9)) {
                        break;
                    }
                    i9 += 2;
                }
            }
            i7++;
        }
        if (i2 != 0) {
            int iCapacity2 = this.bb.capacity() - iOffset;
            this.space = iCapacity2;
            this.bb.putInt(iCapacity2, i2 - iOffset);
        } else {
            int i10 = this.num_vtables;
            int[] iArr = this.vtables;
            if (i10 == iArr.length) {
                this.vtables = Arrays.copyOf(iArr, i10 * 2);
            }
            int[] iArr2 = this.vtables;
            int i11 = this.num_vtables;
            this.num_vtables = i11 + 1;
            iArr2[i11] = offset();
            ByteBuffer byteBuffer2 = this.bb;
            byteBuffer2.putInt(byteBuffer2.capacity() - iOffset, offset() - iOffset);
        }
        this.nested = false;
        return iOffset;
    }

    public final int endVector() {
        if (!this.nested) {
            throw new AssertionError("FlatBuffers: endVector called without startVector");
        }
        this.nested = false;
        int i2 = this.vector_num_elems;
        ByteBuffer byteBuffer = this.bb;
        int i3 = this.space - 4;
        this.space = i3;
        byteBuffer.putInt(i3, i2);
        return offset();
    }

    public final void finish(int i2, boolean z2) {
        prep(this.minalign, (z2 ? 4 : 0) + 4);
        addOffset(i2);
        if (z2) {
            int iCapacity = this.bb.capacity() - this.space;
            prep(4, 0);
            ByteBuffer byteBuffer = this.bb;
            int i3 = this.space - 4;
            this.space = i3;
            byteBuffer.putInt(i3, iCapacity);
        }
        this.bb.position(this.space);
        this.finished = true;
    }

    public final int offset() {
        return this.bb.capacity() - this.space;
    }

    public final void prep(int i2, int i3) {
        if (i2 > this.minalign) {
            this.minalign = i2;
        }
        int i4 = ((~((this.bb.capacity() - this.space) + i3)) + 1) & (i2 - 1);
        while (this.space < i4 + i2 + i3) {
            int iCapacity = this.bb.capacity();
            ByteBuffer byteBuffer = this.bb;
            HeapByteBufferFactory heapByteBufferFactory = this.bb_factory;
            ByteBuffer byteBufferGrowByteBuffer = growByteBuffer(byteBuffer, heapByteBufferFactory);
            this.bb = byteBufferGrowByteBuffer;
            if (byteBuffer != byteBufferGrowByteBuffer) {
                heapByteBufferFactory.getClass();
            }
            this.space = (this.bb.capacity() - iCapacity) + this.space;
        }
        for (int i5 = 0; i5 < i4; i5++) {
            ByteBuffer byteBuffer2 = this.bb;
            int i6 = this.space - 1;
            this.space = i6;
            byteBuffer2.put(i6, (byte) 0);
        }
    }

    public final void startTable(int i2) {
        if (this.nested) {
            throw new AssertionError("FlatBuffers: object serialization must not be nested.");
        }
        int[] iArr = this.vtable;
        if (iArr == null || iArr.length < i2) {
            this.vtable = new int[i2];
        }
        this.vtable_in_use = i2;
        Arrays.fill(this.vtable, 0, i2, 0);
        this.nested = true;
        this.object_start = offset();
    }

    public final void startVector(int i2, int i3, int i4) {
        if (this.nested) {
            throw new AssertionError("FlatBuffers: object serialization must not be nested.");
        }
        this.vector_num_elems = i3;
        int i5 = i2 * i3;
        prep(4, i5);
        prep(i4, i5);
        this.nested = true;
    }
}
