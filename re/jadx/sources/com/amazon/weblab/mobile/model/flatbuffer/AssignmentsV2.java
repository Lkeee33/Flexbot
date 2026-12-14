package com.amazon.weblab.mobile.model.flatbuffer;

import com.google.flatbuffers.BaseVector;
import com.google.flatbuffers.Constants;
import com.google.flatbuffers.FlatBufferBuilder;
import com.google.flatbuffers.Table;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes18.dex */
public final class AssignmentsV2 extends Table {

    public static final class Vector extends BaseVector {
        public Vector __assign(int i2, int i3, ByteBuffer byteBuffer) {
            __reset(i2, i3, byteBuffer);
            return this;
        }

        public AssignmentsV2 get(int i2) {
            return get(new AssignmentsV2(), i2);
        }

        public AssignmentsV2 get(AssignmentsV2 assignmentsV2, int i2) {
            return assignmentsV2.__assign(Table.__indirect(__element(i2), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        Constants.FLATBUFFERS_25_2_10();
    }

    public static void addAppVersion(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.addOffset(0, i2);
    }

    public static void addDirectedCustomerId(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.addOffset(3, i2);
    }

    public static void addMarketplaceId(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.addOffset(4, i2);
    }

    public static void addOsVersion(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.addOffset(1, i2);
    }

    public static void addSessionId(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.addOffset(2, i2);
    }

    public static void addTreatmentAssignments(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.addOffset(5, i2);
    }

    public static int createAssignmentsV2(FlatBufferBuilder flatBufferBuilder, int i2, int i3, int i4, int i5, int i6, int i7) {
        flatBufferBuilder.startTable(6);
        addTreatmentAssignments(flatBufferBuilder, i7);
        addMarketplaceId(flatBufferBuilder, i6);
        addDirectedCustomerId(flatBufferBuilder, i5);
        addSessionId(flatBufferBuilder, i4);
        addOsVersion(flatBufferBuilder, i3);
        addAppVersion(flatBufferBuilder, i2);
        return endAssignmentsV2(flatBufferBuilder);
    }

    public static int createTreatmentAssignmentsVector(FlatBufferBuilder flatBufferBuilder, int[] iArr) {
        flatBufferBuilder.startVector(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            flatBufferBuilder.addOffset(iArr[length]);
        }
        return flatBufferBuilder.endVector();
    }

    public static int endAssignmentsV2(FlatBufferBuilder flatBufferBuilder) {
        return flatBufferBuilder.endTable();
    }

    public static AssignmentsV2 getRootAsAssignmentsV2(ByteBuffer byteBuffer) {
        return getRootAsAssignmentsV2(byteBuffer, new AssignmentsV2());
    }

    public static AssignmentsV2 getRootAsAssignmentsV2(ByteBuffer byteBuffer, AssignmentsV2 assignmentsV2) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return assignmentsV2.__assign(byteBuffer.position() + byteBuffer.getInt(byteBuffer.position()), byteBuffer);
    }

    public static void startAssignmentsV2(FlatBufferBuilder flatBufferBuilder) {
        flatBufferBuilder.startTable(6);
    }

    public static void startTreatmentAssignmentsVector(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.startVector(4, i2, 4);
    }

    public AssignmentsV2 __assign(int i2, ByteBuffer byteBuffer) {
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

    public String directedCustomerId() {
        int i__offset = __offset(10);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer directedCustomerIdAsByteBuffer() {
        return __vector_as_bytebuffer(10, 1);
    }

    public ByteBuffer directedCustomerIdInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 10, 1);
    }

    public String marketplaceId() {
        int i__offset = __offset(12);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer marketplaceIdAsByteBuffer() {
        return __vector_as_bytebuffer(12, 1);
    }

    public ByteBuffer marketplaceIdInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 12, 1);
    }

    public String osVersion() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer osVersionAsByteBuffer() {
        return __vector_as_bytebuffer(6, 1);
    }

    public ByteBuffer osVersionInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 6, 1);
    }

    public String sessionId() {
        int i__offset = __offset(8);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer sessionIdAsByteBuffer() {
        return __vector_as_bytebuffer(8, 1);
    }

    public ByteBuffer sessionIdInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 8, 1);
    }

    public AssignmentV2 treatmentAssignments(int i2) {
        return treatmentAssignments(new AssignmentV2(), i2);
    }

    public AssignmentV2 treatmentAssignments(AssignmentV2 assignmentV2, int i2) {
        int i__offset = __offset(14);
        if (i__offset == 0) {
            return null;
        }
        return assignmentV2.__assign(__indirect((i2 * 4) + __vector(i__offset)), this.bb);
    }

    public int treatmentAssignmentsLength() {
        int i__offset = __offset(14);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public AssignmentV2.Vector treatmentAssignmentsVector() {
        return treatmentAssignmentsVector(new AssignmentV2.Vector());
    }

    public AssignmentV2.Vector treatmentAssignmentsVector(AssignmentV2.Vector vector) {
        int i__offset = __offset(14);
        if (i__offset != 0) {
            return vector.__assign(__vector(i__offset), 4, this.bb);
        }
        return null;
    }
}
