package com.amazon.weblab.mobile.model.flatbuffer;

import com.google.flatbuffers.BaseVector;
import com.google.flatbuffers.Constants;
import com.google.flatbuffers.FlatBufferBuilder;
import com.google.flatbuffers.Table;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes18.dex */
public final class AssignmentsByAppIdV2 extends Table {

    public static final class Vector extends BaseVector {
        public Vector __assign(int i2, int i3, ByteBuffer byteBuffer) {
            __reset(i2, i3, byteBuffer);
            return this;
        }

        public AssignmentsByAppIdV2 get(int i2) {
            return get(new AssignmentsByAppIdV2(), i2);
        }

        public AssignmentsByAppIdV2 get(AssignmentsByAppIdV2 assignmentsByAppIdV2, int i2) {
            return assignmentsByAppIdV2.__assign(Table.__indirect(__element(i2), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        Constants.FLATBUFFERS_25_2_10();
    }

    public static void addAppIdAssignments(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.addOffset(0, i2);
    }

    public static int createAppIdAssignmentsVector(FlatBufferBuilder flatBufferBuilder, int[] iArr) {
        flatBufferBuilder.startVector(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            flatBufferBuilder.addOffset(iArr[length]);
        }
        return flatBufferBuilder.endVector();
    }

    public static int createAssignmentsByAppIdV2(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.startTable(1);
        addAppIdAssignments(flatBufferBuilder, i2);
        return endAssignmentsByAppIdV2(flatBufferBuilder);
    }

    public static int endAssignmentsByAppIdV2(FlatBufferBuilder flatBufferBuilder) {
        return flatBufferBuilder.endTable();
    }

    public static void finishAssignmentsByAppIdV2Buffer(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.finish(i2, false);
    }

    public static void finishSizePrefixedAssignmentsByAppIdV2Buffer(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.finish(i2, true);
    }

    public static AssignmentsByAppIdV2 getRootAsAssignmentsByAppIdV2(ByteBuffer byteBuffer) {
        return getRootAsAssignmentsByAppIdV2(byteBuffer, new AssignmentsByAppIdV2());
    }

    public static AssignmentsByAppIdV2 getRootAsAssignmentsByAppIdV2(ByteBuffer byteBuffer, AssignmentsByAppIdV2 assignmentsByAppIdV2) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return assignmentsByAppIdV2.__assign(byteBuffer.position() + byteBuffer.getInt(byteBuffer.position()), byteBuffer);
    }

    public static void startAppIdAssignmentsVector(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.startVector(4, i2, 4);
    }

    public static void startAssignmentsByAppIdV2(FlatBufferBuilder flatBufferBuilder) {
        flatBufferBuilder.startTable(1);
    }

    public AssignmentsByAppIdV2 __assign(int i2, ByteBuffer byteBuffer) {
        __init(i2, byteBuffer);
        return this;
    }

    public void __init(int i2, ByteBuffer byteBuffer) {
        __reset(i2, byteBuffer);
    }

    public AssignmentsV2 appIdAssignments(int i2) {
        return appIdAssignments(new AssignmentsV2(), i2);
    }

    public AssignmentsV2 appIdAssignments(AssignmentsV2 assignmentsV2, int i2) {
        int i__offset = __offset(4);
        if (i__offset == 0) {
            return null;
        }
        return assignmentsV2.__assign(__indirect((i2 * 4) + __vector(i__offset)), this.bb);
    }

    public int appIdAssignmentsLength() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public AssignmentsV2.Vector appIdAssignmentsVector() {
        return appIdAssignmentsVector(new AssignmentsV2.Vector());
    }

    public AssignmentsV2.Vector appIdAssignmentsVector(AssignmentsV2.Vector vector) {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return vector.__assign(__vector(i__offset), 4, this.bb);
        }
        return null;
    }
}
