package kotlinx.serialization.protobuf.internal;

import androidx.work.WorkInfo;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.DoubleCompanionObject;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.protobuf.ProtoIntegerType;

/* JADX INFO: compiled from: ProtobufReader.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class ProtobufReader {
    public int currentId;
    public ProtoWireType currentType;
    public final ByteArrayInput input;
    public boolean pushBack;
    public int pushBackHeader;

    /* JADX INFO: compiled from: ProtobufReader.kt */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[ProtoWireType.values().length];
            try {
                iArr[ProtoWireType.VARINT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProtoWireType.i64.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ProtoWireType.SIZE_DELIMITED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ProtoWireType.i32.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ProtoIntegerType.values().length];
            try {
                iArr2[ProtoIntegerType.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[ProtoIntegerType.SIGNED.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[ProtoIntegerType.FIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public ProtobufReader(ByteArrayInput input) {
        Intrinsics.checkNotNullParameter(input, "input");
        this.input = input;
        this.currentId = -1;
        this.currentType = ProtoWireType.INVALID;
    }

    public static void checkLength(int i2) {
        if (i2 < 0) {
            throw new ProtobufDecodingException(j$a$$ExternalSyntheticOutline1.m(i2, "Unexpected negative length: "), null);
        }
    }

    public static /* synthetic */ int decode32$default(ProtobufReader protobufReader, ProtoIntegerType protoIntegerType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            protoIntegerType = ProtoIntegerType.DEFAULT;
        }
        return protobufReader.decode32(protoIntegerType);
    }

    public static /* synthetic */ long decode64$default(ProtobufReader protobufReader, ProtoIntegerType protoIntegerType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            protoIntegerType = ProtoIntegerType.DEFAULT;
        }
        return protobufReader.decode64(protoIntegerType);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0040  */
    /* JADX WARN: Code duplicated, block: B:25:0x0045  */
    /* JADX WARN: Code duplicated, block: B:30:0x005d A[LOOP:0: B:23:0x0041->B:30:0x005d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:38:0x0051 A[SYNTHETIC] */
    public final int decode32(ProtoIntegerType protoIntegerType) {
        int i2;
        int i3;
        int i4 = WhenMappings.$EnumSwitchMapping$1[protoIntegerType.ordinal()];
        ByteArrayInput byteArrayInput = this.input;
        if (i4 == 1) {
            return (int) byteArrayInput.readVarint64(false);
        }
        if (i4 != 2) {
            if (i4 == 3) {
                return readIntLittleEndian();
            }
            throw new NoWhenBranchMatchedException();
        }
        int i5 = byteArrayInput.position;
        int i6 = byteArrayInput.endIndex;
        if (i5 == i6) {
            throw new SerializationException("Unexpected EOF");
        }
        byte[] bArr = byteArrayInput.array;
        int i7 = i5 + 1;
        int i8 = bArr[i5];
        if (i8 >= 0) {
            byteArrayInput.position = i7;
        } else {
            if (i6 - i5 <= 1) {
                i2 = 0;
                for (int i9 = 0; i9 < 32; i9 += 7) {
                    i3 = byteArrayInput.read();
                    i2 |= (i3 & 127) << i9;
                    if ((i3 & 128) == 0) {
                        i8 = i2;
                    }
                }
                throw new SerializationException("Input stream is malformed: Varint too long (exceeded 32 bits)");
            }
            int i10 = i5 + 2;
            int i11 = (bArr[i7] << 7) ^ i8;
            if (i11 >= 0) {
                i2 = 0;
                while (i9 < 32) {
                    i3 = byteArrayInput.read();
                    i2 |= (i3 & 127) << i9;
                    if ((i3 & 128) == 0) {
                        i8 = i2;
                    }
                }
                throw new SerializationException("Input stream is malformed: Varint too long (exceeded 32 bits)");
            }
            byteArrayInput.position = i10;
            i8 = (i11 == true ? 1 : 0) ^ WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT;
        }
        return (((((i8 << 31) >> 31) ^ i8) == true ? 1 : 0) >> 1) ^ (Integer.MIN_VALUE & i8);
    }

    public final long decode64(ProtoIntegerType protoIntegerType) {
        int i2 = WhenMappings.$EnumSwitchMapping$1[protoIntegerType.ordinal()];
        ByteArrayInput byteArrayInput = this.input;
        if (i2 == 1) {
            return byteArrayInput.readVarint64(false);
        }
        if (i2 != 2) {
            if (i2 == 3) {
                return readLongLittleEndian();
            }
            throw new NoWhenBranchMatchedException();
        }
        long varint64 = byteArrayInput.readVarint64(false);
        return (varint64 & Long.MIN_VALUE) ^ ((((varint64 << 63) >> 63) ^ varint64) >> 1);
    }

    public final ByteArrayInput objectInput() {
        ProtoWireType protoWireType = ProtoWireType.SIZE_DELIMITED;
        if (this.currentType == protoWireType) {
            return objectTaglessInput();
        }
        throw new ProtobufDecodingException("Expected wire type " + protoWireType + ", but found " + this.currentType, null);
    }

    public final ByteArrayInput objectTaglessInput() {
        int iDecode32$default = decode32$default(this, null, 1, null);
        checkLength(iDecode32$default);
        ByteArrayInput byteArrayInput = this.input;
        byteArrayInput.ensureEnoughBytes(iDecode32$default);
        ByteArrayInput byteArrayInput2 = new ByteArrayInput(byteArrayInput.array, byteArrayInput.position + iDecode32$default);
        byteArrayInput2.position = byteArrayInput.position;
        byteArrayInput.position += iDecode32$default;
        return byteArrayInput2;
    }

    public final byte[] readByteArray() {
        ProtoWireType protoWireType = ProtoWireType.SIZE_DELIMITED;
        if (this.currentType == protoWireType) {
            return readByteArrayNoTag();
        }
        throw new ProtobufDecodingException("Expected wire type " + protoWireType + ", but found " + this.currentType, null);
    }

    public final byte[] readByteArrayNoTag() {
        int iDecode32$default = decode32$default(this, null, 1, null);
        checkLength(iDecode32$default);
        ByteArrayInput byteArrayInput = this.input;
        byteArrayInput.ensureEnoughBytes(iDecode32$default);
        byte[] bArr = new byte[iDecode32$default];
        int i2 = byteArrayInput.endIndex;
        int i3 = byteArrayInput.position;
        int i4 = i2 - i3;
        if (i4 < iDecode32$default) {
            iDecode32$default = i4;
        }
        ArraysKt___ArraysJvmKt.copyInto(byteArrayInput.array, bArr, 0, i3, i3 + iDecode32$default);
        byteArrayInput.position += iDecode32$default;
        return bArr;
    }

    public final double readDouble() {
        ProtoWireType protoWireType = ProtoWireType.i64;
        if (this.currentType == protoWireType) {
            DoubleCompanionObject doubleCompanionObject = DoubleCompanionObject.INSTANCE;
            return Double.longBitsToDouble(readLongLittleEndian());
        }
        throw new ProtobufDecodingException("Expected wire type " + protoWireType + ", but found " + this.currentType, null);
    }

    public final float readFloat() {
        ProtoWireType protoWireType = ProtoWireType.i32;
        if (this.currentType == protoWireType) {
            FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
            return Float.intBitsToFloat(readIntLittleEndian());
        }
        throw new ProtobufDecodingException("Expected wire type " + protoWireType + ", but found " + this.currentType, null);
    }

    public final int readInt(ProtoIntegerType format) {
        Intrinsics.checkNotNullParameter(format, "format");
        ProtoWireType protoWireType = format == ProtoIntegerType.FIXED ? ProtoWireType.i32 : ProtoWireType.VARINT;
        if (this.currentType == protoWireType) {
            return decode32(format);
        }
        throw new ProtobufDecodingException("Expected wire type " + protoWireType + ", but found " + this.currentType, null);
    }

    public final int readIntLittleEndian() {
        int i2 = 0;
        for (int i3 = 0; i3 < 4; i3++) {
            i2 |= (this.input.read() & 255) << (i3 * 8);
        }
        return i2;
    }

    public final long readLong(ProtoIntegerType format) {
        Intrinsics.checkNotNullParameter(format, "format");
        ProtoWireType protoWireType = format == ProtoIntegerType.FIXED ? ProtoWireType.i64 : ProtoWireType.VARINT;
        if (this.currentType == protoWireType) {
            return decode64(format);
        }
        throw new ProtobufDecodingException("Expected wire type " + protoWireType + ", but found " + this.currentType, null);
    }

    public final long readLongLittleEndian() {
        long j2 = 0;
        for (int i2 = 0; i2 < 8; i2++) {
            j2 |= ((long) (this.input.read() & 255)) << (i2 * 8);
        }
        return j2;
    }

    public final String readString() {
        ProtoWireType protoWireType = ProtoWireType.SIZE_DELIMITED;
        if (this.currentType != protoWireType) {
            throw new ProtobufDecodingException("Expected wire type " + protoWireType + ", but found " + this.currentType, null);
        }
        int iDecode32$default = decode32$default(this, null, 1, null);
        checkLength(iDecode32$default);
        ByteArrayInput byteArrayInput = this.input;
        byte[] bArr = byteArrayInput.array;
        int i2 = byteArrayInput.position;
        String strDecodeToString$default = StringsKt__StringsJVMKt.decodeToString$default(bArr, i2, i2 + iDecode32$default, false, 4, null);
        byteArrayInput.position += iDecode32$default;
        return strDecodeToString$default;
    }

    public final int readTag() {
        if (!this.pushBack) {
            this.pushBackHeader = (this.currentId << 3) | this.currentType.getTypeId();
            return updateIdAndType((int) this.input.readVarint64(true));
        }
        this.pushBack = false;
        int typeId = (this.currentId << 3) | this.currentType.getTypeId();
        int iUpdateIdAndType = updateIdAndType(this.pushBackHeader);
        this.pushBackHeader = typeId;
        return iUpdateIdAndType;
    }

    public final void skipElement() {
        int i2 = WhenMappings.$EnumSwitchMapping$0[this.currentType.ordinal()];
        if (i2 == 1) {
            readInt(ProtoIntegerType.DEFAULT);
            return;
        }
        if (i2 == 2) {
            readLong(ProtoIntegerType.FIXED);
            return;
        }
        if (i2 != 3) {
            if (i2 == 4) {
                readInt(ProtoIntegerType.FIXED);
                return;
            } else {
                throw new ProtobufDecodingException("Unsupported start group or end group wire type: " + this.currentType, null);
            }
        }
        ProtoWireType protoWireType = ProtoWireType.SIZE_DELIMITED;
        if (this.currentType != protoWireType) {
            throw new ProtobufDecodingException("Expected wire type " + protoWireType + ", but found " + this.currentType, null);
        }
        int iDecode32$default = decode32$default(this, null, 1, null);
        checkLength(iDecode32$default);
        ByteArrayInput byteArrayInput = this.input;
        byteArrayInput.ensureEnoughBytes(iDecode32$default);
        byteArrayInput.position += iDecode32$default;
    }

    public final int updateIdAndType(int i2) {
        if (i2 == -1) {
            this.currentId = -1;
            this.currentType = ProtoWireType.INVALID;
            return -1;
        }
        this.currentId = i2 >>> 3;
        ProtoWireType.INSTANCE.getClass();
        this.currentType = ProtoWireType.entryArray[i2 & 7];
        return this.currentId;
    }
}
