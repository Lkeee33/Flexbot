package com.amazon.weblab.mobile.model.flatbuffer;

import com.google.flatbuffers.BaseVector;
import com.google.flatbuffers.Constants;
import com.google.flatbuffers.FlatBufferBuilder;
import com.google.flatbuffers.Table;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes18.dex */
public final class Assignment extends Table {

    public static final class Vector extends BaseVector {
        public Vector __assign(int i2, int i3, ByteBuffer byteBuffer) {
            __reset(i2, i3, byteBuffer);
            return this;
        }

        public Assignment get(int i2) {
            return get(new Assignment(), i2);
        }

        public Assignment get(Assignment assignment, int i2) {
            return assignment.__assign(Table.__indirect(__element(i2), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        Constants.FLATBUFFERS_25_2_10();
    }

    public static void addCacheInsertionSecs(FlatBufferBuilder flatBufferBuilder, long j2) {
        if (j2 == 0) {
            flatBufferBuilder.getClass();
            return;
        }
        flatBufferBuilder.prep(8, 0);
        ByteBuffer byteBuffer = flatBufferBuilder.bb;
        int i2 = flatBufferBuilder.space - 8;
        flatBufferBuilder.space = i2;
        byteBuffer.putLong(i2, j2);
        flatBufferBuilder.vtable[3] = flatBufferBuilder.offset();
    }

    public static void addCanTrigger(FlatBufferBuilder flatBufferBuilder, boolean z2) {
        flatBufferBuilder.addBoolean(5, z2);
    }

    public static void addExpirationSecs(FlatBufferBuilder flatBufferBuilder, long j2) {
        if (j2 == 0) {
            flatBufferBuilder.getClass();
            return;
        }
        flatBufferBuilder.prep(8, 0);
        ByteBuffer byteBuffer = flatBufferBuilder.bb;
        int i2 = flatBufferBuilder.space - 8;
        flatBufferBuilder.space = i2;
        byteBuffer.putLong(i2, j2);
        flatBufferBuilder.vtable[4] = flatBufferBuilder.offset();
    }

    public static void addIsLocked(FlatBufferBuilder flatBufferBuilder, boolean z2) {
        flatBufferBuilder.addBoolean(7, z2);
    }

    public static void addName(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.addOffset(0, i2);
    }

    public static void addSampleTrigger(FlatBufferBuilder flatBufferBuilder, boolean z2) {
        flatBufferBuilder.addBoolean(6, z2);
    }

    public static void addTreatment(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.addOffset(1, i2);
    }

    public static void addVersion(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.addOffset(2, i2);
    }

    public static int createAssignment(FlatBufferBuilder flatBufferBuilder, int i2, int i3, int i4, long j2, long j3, boolean z2, boolean z3, boolean z4) {
        flatBufferBuilder.startTable(8);
        addExpirationSecs(flatBufferBuilder, j3);
        addCacheInsertionSecs(flatBufferBuilder, j2);
        addVersion(flatBufferBuilder, i4);
        addTreatment(flatBufferBuilder, i3);
        addName(flatBufferBuilder, i2);
        addIsLocked(flatBufferBuilder, z4);
        addSampleTrigger(flatBufferBuilder, z3);
        addCanTrigger(flatBufferBuilder, z2);
        return endAssignment(flatBufferBuilder);
    }

    public static int endAssignment(FlatBufferBuilder flatBufferBuilder) {
        return flatBufferBuilder.endTable();
    }

    public static Assignment getRootAsAssignment(ByteBuffer byteBuffer) {
        return getRootAsAssignment(byteBuffer, new Assignment());
    }

    public static Assignment getRootAsAssignment(ByteBuffer byteBuffer, Assignment assignment) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return assignment.__assign(byteBuffer.position() + byteBuffer.getInt(byteBuffer.position()), byteBuffer);
    }

    public static void startAssignment(FlatBufferBuilder flatBufferBuilder) {
        flatBufferBuilder.startTable(8);
    }

    public Assignment __assign(int i2, ByteBuffer byteBuffer) {
        __init(i2, byteBuffer);
        return this;
    }

    public void __init(int i2, ByteBuffer byteBuffer) {
        __reset(i2, byteBuffer);
    }

    public long cacheInsertionSecs() {
        int i__offset = __offset(10);
        if (i__offset != 0) {
            return this.bb.getLong(i__offset + this.bb_pos);
        }
        return 0L;
    }

    public boolean canTrigger() {
        int i__offset = __offset(14);
        return (i__offset == 0 || this.bb.get(i__offset + this.bb_pos) == 0) ? false : true;
    }

    public long expirationSecs() {
        int i__offset = __offset(12);
        if (i__offset != 0) {
            return this.bb.getLong(i__offset + this.bb_pos);
        }
        return 0L;
    }

    public boolean isLocked() {
        int i__offset = __offset(18);
        return (i__offset == 0 || this.bb.get(i__offset + this.bb_pos) == 0) ? false : true;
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

    public boolean sampleTrigger() {
        int i__offset = __offset(16);
        return (i__offset == 0 || this.bb.get(i__offset + this.bb_pos) == 0) ? false : true;
    }

    public String treatment() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer treatmentAsByteBuffer() {
        return __vector_as_bytebuffer(6, 1);
    }

    public ByteBuffer treatmentInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 6, 1);
    }

    public String version() {
        int i__offset = __offset(8);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer versionAsByteBuffer() {
        return __vector_as_bytebuffer(8, 1);
    }

    public ByteBuffer versionInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 8, 1);
    }
}
