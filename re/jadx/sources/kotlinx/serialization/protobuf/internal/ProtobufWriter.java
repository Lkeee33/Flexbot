package kotlinx.serialization.protobuf.internal;

import androidx.work.WorkInfo;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.protobuf.ProtoIntegerType;

/* JADX INFO: compiled from: ProtobufWriter.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class ProtobufWriter {
    public final ByteArrayOutput out;

    /* JADX INFO: compiled from: ProtobufWriter.kt */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ProtoIntegerType.values().length];
            try {
                iArr[ProtoIntegerType.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProtoIntegerType.DEFAULT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ProtoIntegerType.SIGNED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public ProtobufWriter(ByteArrayOutput out) {
        Intrinsics.checkNotNullParameter(out, "out");
        this.out = out;
    }

    public static /* synthetic */ void encode32$default(ProtobufWriter protobufWriter, ByteArrayOutput byteArrayOutput, int i2, ProtoIntegerType protoIntegerType, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            protoIntegerType = ProtoIntegerType.DEFAULT;
        }
        protobufWriter.encode32(byteArrayOutput, i2, protoIntegerType);
    }

    public static /* synthetic */ void encode64$default(ProtobufWriter protobufWriter, ByteArrayOutput byteArrayOutput, long j2, ProtoIntegerType protoIntegerType, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            protoIntegerType = ProtoIntegerType.DEFAULT;
        }
        protobufWriter.encode64(byteArrayOutput, j2, protoIntegerType);
    }

    public final void encode32(ByteArrayOutput byteArrayOutput, int i2, ProtoIntegerType protoIntegerType) {
        int i3 = WhenMappings.$EnumSwitchMapping$0[protoIntegerType.ordinal()];
        if (i3 == 1) {
            this.out.writeInt(BytesKt.reverseBytes(i2));
            return;
        }
        if (i3 == 2) {
            long j2 = i2;
            byteArrayOutput.getClass();
            int iVarIntLength = ByteArrayOutput.varIntLength(j2);
            byteArrayOutput.ensureCapacity(iVarIntLength + 1);
            byteArrayOutput.encodeVarint(iVarIntLength, j2);
            return;
        }
        if (i3 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        int i4 = (i2 << 1) ^ (i2 >> 31);
        byteArrayOutput.ensureCapacity(5);
        if ((i4 & WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT) != 0) {
            long j3 = i4;
            byteArrayOutput.encodeVarint(ByteArrayOutput.varIntLength(j3), j3);
        } else {
            byte[] bArr = byteArrayOutput.array;
            int i5 = byteArrayOutput.position;
            byteArrayOutput.position = i5 + 1;
            bArr[i5] = (byte) i4;
        }
    }

    public final void encode64(ByteArrayOutput byteArrayOutput, long j2, ProtoIntegerType protoIntegerType) {
        int i2 = WhenMappings.$EnumSwitchMapping$0[protoIntegerType.ordinal()];
        if (i2 == 1) {
            this.out.writeLong(BytesKt.reverseBytes(j2));
            return;
        }
        if (i2 == 2) {
            byteArrayOutput.getClass();
            int iVarIntLength = ByteArrayOutput.varIntLength(j2);
            byteArrayOutput.ensureCapacity(iVarIntLength + 1);
            byteArrayOutput.encodeVarint(iVarIntLength, j2);
            return;
        }
        if (i2 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        long j3 = (j2 >> 63) ^ (j2 << 1);
        byteArrayOutput.getClass();
        int iVarIntLength2 = ByteArrayOutput.varIntLength(j3);
        byteArrayOutput.ensureCapacity(iVarIntLength2 + 1);
        byteArrayOutput.encodeVarint(iVarIntLength2, j3);
    }

    public final void writeBytes(byte[] buffer) {
        Intrinsics.checkNotNullParameter(buffer, "bytes");
        encode32$default(this, this.out, buffer.length, null, 2, null);
        ByteArrayOutput byteArrayOutput = this.out;
        byteArrayOutput.getClass();
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        int length = buffer.length;
        if (length == 0) {
            return;
        }
        byteArrayOutput.ensureCapacity(length);
        ArraysKt___ArraysJvmKt.copyInto(buffer, byteArrayOutput.array, byteArrayOutput.position, 0, length);
        byteArrayOutput.position += length;
    }

    public final void writeInt(int i2, int i3, ProtoIntegerType format) {
        Intrinsics.checkNotNullParameter(format, "format");
        int iWireIntWithTag = (format == ProtoIntegerType.FIXED ? ProtoWireType.i32 : ProtoWireType.VARINT).wireIntWithTag(i3);
        ByteArrayOutput byteArrayOutput = this.out;
        encode32$default(this, byteArrayOutput, iWireIntWithTag, null, 2, null);
        encode32(byteArrayOutput, i2, format);
    }

    public final void writeOutput(ByteArrayOutput output) {
        Intrinsics.checkNotNullParameter(output, "output");
        encode32$default(this, this.out, output.position, null, 2, null);
        ByteArrayOutput byteArrayOutput = this.out;
        byteArrayOutput.getClass();
        Intrinsics.checkNotNullParameter(output, "output");
        int i2 = output.position;
        byteArrayOutput.ensureCapacity(i2);
        ArraysKt___ArraysJvmKt.copyInto(output.array, byteArrayOutput.array, byteArrayOutput.position, 0, i2);
        byteArrayOutput.position += i2;
    }
}
