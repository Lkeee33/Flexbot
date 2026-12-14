package com.amazon.weblab.mobile.model.flatbuffer;

import com.google.flatbuffers.BaseVector;
import com.google.flatbuffers.ByteVector;
import com.google.flatbuffers.Constants;
import com.google.flatbuffers.FlatBufferBuilder;
import com.google.flatbuffers.Table;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes18.dex */
public final class AssignmentV2 extends Table {

    public static final class Vector extends BaseVector {
        public Vector __assign(int i2, int i3, ByteBuffer byteBuffer) {
            __reset(i2, i3, byteBuffer);
            return this;
        }

        public AssignmentV2 get(int i2) {
            return get(new AssignmentV2(), i2);
        }

        public AssignmentV2 get(AssignmentV2 assignmentV2, int i2) {
            return assignmentV2.__assign(Table.__indirect(__element(i2), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        Constants.FLATBUFFERS_25_2_10();
    }

    public static void addName(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.addOffset(0, i2);
    }

    public static void addToken(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.addOffset(2, i2);
    }

    public static void addTreatment(FlatBufferBuilder flatBufferBuilder, int i2) {
        byte b2 = (byte) i2;
        if (b2 == 0) {
            flatBufferBuilder.getClass();
            return;
        }
        flatBufferBuilder.prep(1, 0);
        ByteBuffer byteBuffer = flatBufferBuilder.bb;
        int i3 = flatBufferBuilder.space - 1;
        flatBufferBuilder.space = i3;
        byteBuffer.put(i3, b2);
        flatBufferBuilder.vtable[1] = flatBufferBuilder.offset();
    }

    public static int createAssignmentV2(FlatBufferBuilder flatBufferBuilder, int i2, int i3, int i4) {
        flatBufferBuilder.startTable(3);
        addToken(flatBufferBuilder, i4);
        addName(flatBufferBuilder, i2);
        addTreatment(flatBufferBuilder, i3);
        return endAssignmentV2(flatBufferBuilder);
    }

    public static int createTokenVector(FlatBufferBuilder flatBufferBuilder, ByteBuffer byteBuffer) {
        flatBufferBuilder.getClass();
        int iRemaining = byteBuffer.remaining();
        flatBufferBuilder.startVector(1, iRemaining, 1);
        ByteBuffer byteBuffer2 = flatBufferBuilder.bb;
        int i2 = flatBufferBuilder.space - iRemaining;
        flatBufferBuilder.space = i2;
        byteBuffer2.position(i2);
        flatBufferBuilder.bb.put(byteBuffer);
        return flatBufferBuilder.endVector();
    }

    public static int createTokenVector(FlatBufferBuilder flatBufferBuilder, byte[] bArr) {
        flatBufferBuilder.getClass();
        int length = bArr.length;
        flatBufferBuilder.startVector(1, length, 1);
        ByteBuffer byteBuffer = flatBufferBuilder.bb;
        int i2 = flatBufferBuilder.space - length;
        flatBufferBuilder.space = i2;
        byteBuffer.position(i2);
        flatBufferBuilder.bb.put(bArr);
        return flatBufferBuilder.endVector();
    }

    public static int endAssignmentV2(FlatBufferBuilder flatBufferBuilder) {
        return flatBufferBuilder.endTable();
    }

    public static AssignmentV2 getRootAsAssignmentV2(ByteBuffer byteBuffer) {
        return getRootAsAssignmentV2(byteBuffer, new AssignmentV2());
    }

    public static AssignmentV2 getRootAsAssignmentV2(ByteBuffer byteBuffer, AssignmentV2 assignmentV2) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return assignmentV2.__assign(byteBuffer.position() + byteBuffer.getInt(byteBuffer.position()), byteBuffer);
    }

    public static void startAssignmentV2(FlatBufferBuilder flatBufferBuilder) {
        flatBufferBuilder.startTable(3);
    }

    public static void startTokenVector(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.startVector(1, i2, 1);
    }

    public AssignmentV2 __assign(int i2, ByteBuffer byteBuffer) {
        __init(i2, byteBuffer);
        return this;
    }

    public void __init(int i2, ByteBuffer byteBuffer) {
        __reset(i2, byteBuffer);
    }

    public String name() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer nameAsByteBuffer() {
        return __vector_as_bytebuffer(4, 1);
    }

    public ByteBuffer nameInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 4, 1);
    }

    public byte token(int i2) {
        int i__offset = __offset(8);
        if (i__offset != 0) {
            return this.bb.get(__vector(i__offset) + i2);
        }
        return (byte) 0;
    }

    public ByteBuffer tokenAsByteBuffer() {
        return __vector_as_bytebuffer(8, 1);
    }

    public ByteBuffer tokenInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 8, 1);
    }

    public int tokenLength() {
        int i__offset = __offset(8);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public ByteVector tokenVector() {
        return tokenVector(new ByteVector());
    }

    public ByteVector tokenVector(ByteVector byteVector) {
        int i__offset = __offset(8);
        if (i__offset == 0) {
            return null;
        }
        byteVector.__reset(__vector(i__offset), 1, this.bb);
        return byteVector;
    }

    public int treatment() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return this.bb.get(i__offset + this.bb_pos) & 255;
        }
        return 0;
    }
}
