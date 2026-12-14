package com.amazon.weblab.mobile.model.flatbuffer;

import com.google.flatbuffers.BaseVector;
import com.google.flatbuffers.Constants;
import com.google.flatbuffers.FlatBufferBuilder;
import com.google.flatbuffers.Table;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes18.dex */
public final class Assignments extends Table {

    public static final class Vector extends BaseVector {
        public Vector __assign(int i2, int i3, ByteBuffer byteBuffer) {
            __reset(i2, i3, byteBuffer);
            return this;
        }

        public Assignments get(int i2) {
            return get(new Assignments(), i2);
        }

        public Assignments get(Assignments assignments, int i2) {
            return assignments.__assign(Table.__indirect(__element(i2), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        Constants.FLATBUFFERS_25_2_10();
    }

    public static void addAppVersion(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.addOffset(0, i2);
    }

    public static void addMarketplaceId(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.addOffset(2, i2);
    }

    public static void addSessionId(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.addOffset(1, i2);
    }

    public static void addTreatmentAssignments(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.addOffset(3, i2);
    }

    public static int createAssignments(FlatBufferBuilder flatBufferBuilder, int i2, int i3, int i4, int i5) {
        flatBufferBuilder.startTable(4);
        addTreatmentAssignments(flatBufferBuilder, i5);
        addMarketplaceId(flatBufferBuilder, i4);
        addSessionId(flatBufferBuilder, i3);
        addAppVersion(flatBufferBuilder, i2);
        return endAssignments(flatBufferBuilder);
    }

    public static int createTreatmentAssignmentsVector(FlatBufferBuilder flatBufferBuilder, int[] iArr) {
        flatBufferBuilder.startVector(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            flatBufferBuilder.addOffset(iArr[length]);
        }
        return flatBufferBuilder.endVector();
    }

    public static int endAssignments(FlatBufferBuilder flatBufferBuilder) {
        return flatBufferBuilder.endTable();
    }

    public static void finishAssignmentsBuffer(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.finish(i2, false);
    }

    public static void finishSizePrefixedAssignmentsBuffer(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.finish(i2, true);
    }

    public static Assignments getRootAsAssignments(ByteBuffer byteBuffer) {
        return getRootAsAssignments(byteBuffer, new Assignments());
    }

    public static Assignments getRootAsAssignments(ByteBuffer byteBuffer, Assignments assignments) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return assignments.__assign(byteBuffer.position() + byteBuffer.getInt(byteBuffer.position()), byteBuffer);
    }

    public static void startAssignments(FlatBufferBuilder flatBufferBuilder) {
        flatBufferBuilder.startTable(4);
    }

    public static void startTreatmentAssignmentsVector(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.startVector(4, i2, 4);
    }

    public Assignments __assign(int i2, ByteBuffer byteBuffer) {
        __init(i2, byteBuffer);
        return this;
    }

    public void __init(int i2, ByteBuffer byteBuffer) {
        __reset(i2, byteBuffer);
    }

    public String appVersion() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer appVersionAsByteBuffer() {
        return __vector_as_bytebuffer(4, 1);
    }

    public ByteBuffer appVersionInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 4, 1);
    }

    public String marketplaceId() {
        int i__offset = __offset(8);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer marketplaceIdAsByteBuffer() {
        return __vector_as_bytebuffer(8, 1);
    }

    public ByteBuffer marketplaceIdInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 8, 1);
    }

    public String sessionId() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer sessionIdAsByteBuffer() {
        return __vector_as_bytebuffer(6, 1);
    }

    public ByteBuffer sessionIdInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 6, 1);
    }

    public Assignment treatmentAssignments(int i2) {
        return treatmentAssignments(new Assignment(), i2);
    }

    public Assignment treatmentAssignments(Assignment assignment, int i2) {
        int i__offset = __offset(10);
        if (i__offset == 0) {
            return null;
        }
        return assignment.__assign(__indirect((i2 * 4) + __vector(i__offset)), this.bb);
    }

    public int treatmentAssignmentsLength() {
        int i__offset = __offset(10);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public Assignment.Vector treatmentAssignmentsVector() {
        return treatmentAssignmentsVector(new Assignment.Vector());
    }

    public Assignment.Vector treatmentAssignmentsVector(Assignment.Vector vector) {
        int i__offset = __offset(10);
        if (i__offset != 0) {
            return vector.__assign(__vector(i__offset), 4, this.bb);
        }
        return null;
    }
}
