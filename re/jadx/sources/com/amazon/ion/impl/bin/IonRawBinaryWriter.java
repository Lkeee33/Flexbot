package com.amazon.ion.impl.bin;

import androidx.camera.view.PendingValue$$ExternalSyntheticOutline0;
import androidx.collection.SieveCacheKt;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import androidx.work.WorkInfo;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.ion.Decimal;
import com.amazon.ion.IonCatalog;
import com.amazon.ion.IonException;
import com.amazon.ion.IonType;
import com.amazon.ion.SymbolTable;
import com.amazon.ion.SymbolToken;
import com.amazon.ion.Timestamp;
import com.amazon.ion.impl._Private_RecyclingQueue;
import com.amazon.ion.impl._Private_RecyclingStack;
import com.amazon.ion.impl.bin.utf8.Utf8StringEncoder;
import com.amazon.ion.impl.bin.utf8.Utf8StringEncoderPool;
import com.amazon.rabbit.android.error.ErrorCode;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.fasterxml.jackson.dataformat.cbor.CBORConstants;
import com.google.common.base.Ascii;
import java.io.IOException;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Iterator;
import java.util.ListIterator;
import net.sf.scuba.smartcards.ISOFileInfo;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes24.dex */
final class IonRawBinaryWriter extends AbstractIonWriter implements _Private_IonRawWriter {
    private static final BigInteger BIG_INT_LONG_MAX_VALUE;
    private static final BigInteger BIG_INT_LONG_MIN_VALUE;
    private static final byte BLOB_TYPE = -96;
    private static final byte BOOL_FALSE = 16;
    private static final byte BOOL_TRUE = 17;
    private static final byte CLOB_TYPE = -112;
    private static final byte DECIMAL_NEGATIVE_ZERO_MANTISSA = -128;
    private static final byte DECIMAL_POS_ZERO = 80;
    private static final byte DECIMAL_TYPE = 80;
    private static final byte FLOAT_TYPE = 64;
    private static final byte INT_ZERO = 32;
    private static final byte[] IVM = bytes(224, 1, 0, 234);
    private static final int MAX_ANNOTATION_LENGTH = 127;
    private static final byte NEG_INT_TYPE = 48;
    private static final byte[] NULLS;
    private static final byte NULL_NULL;
    private static final byte POS_INT_TYPE = 32;
    private static final int SID_UNASSIGNED = -1;
    private static final byte STRING_TYPE = -128;
    private static final byte[] STRING_TYPED_PREALLOCATED_2;
    private static final byte[] STRING_TYPED_PREALLOCATED_3;
    private static final byte STRING_TYPE_EXTENDED_LENGTH = -114;
    private static final byte SYMBOL_TYPE = 112;
    private static final byte TIMESTAMP_TYPE = 96;
    private static final byte VARINT_NEG_ZERO = -64;
    private final BlockAllocator allocator;
    ThrowingRunnable autoFlush;
    boolean autoFlushEnabled;
    private final WriteBuffer buffer;
    private boolean closed;
    private final _Private_RecyclingStack<ContainerInfo> containers;
    private final IntList currentAnnotationSids;
    private int currentFieldSid;
    private int depth;
    boolean flushAfterCurrentValue;
    private boolean hasTopLevelSymbolTableAnnotation;
    private boolean hasWrittenValuesSinceConstructed;
    private boolean hasWrittenValuesSinceFinished;
    private final boolean isFloatBinary32Enabled;
    private final OutputStream out;
    private final _Private_RecyclingQueue<PatchPoint> patchPoints;
    private final PreallocationMode preallocationMode;
    private final StreamCloseMode streamCloseMode;
    private final StreamFlushMode streamFlushMode;
    final Utf8StringEncoder utf8StringEncoder;

    public class ContainerInfo {
        public ContainerType type = null;
        public long position = -1;
        public long length = -1;
        public int patchIndex = -1;

        public ContainerInfo() {
        }

        public void appendPatch(final long j2, final int i2, final long j3) {
            if (this.patchIndex == -1) {
                this.patchIndex = IonRawBinaryWriter.this.patchPoints.push(new _Private_RecyclingQueue.Recycler() { // from class: com.amazon.ion.impl.bin.IonRawBinaryWriter$ContainerInfo$$ExternalSyntheticLambda0
                    @Override // com.amazon.ion.impl._Private_RecyclingQueue.Recycler
                    public final void recycle(Object obj) {
                        ((IonRawBinaryWriter.PatchPoint) obj).initialize(j2, i2, j3);
                    }
                });
            } else {
                ((PatchPoint) IonRawBinaryWriter.this.patchPoints.get(this.patchIndex)).initialize(j2, i2, j3);
            }
        }

        public ContainerInfo initialize(ContainerType containerType, long j2) {
            this.type = containerType;
            this.position = j2;
            this.length = 0L;
            this.patchIndex = -1;
            return this;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("(CI ");
            sb.append(this.type);
            sb.append(" pos:");
            sb.append(this.position);
            sb.append(" len:");
            sb.append(this.length);
            sb.append(" patch:");
            return ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, this.patchIndex, sb);
        }
    }

    public enum ContainerType {
        SEQUENCE(true),
        STRUCT(true),
        VALUE(false),
        ANNOTATION(false);

        public final boolean allowedInStepOut;

        ContainerType(boolean z2) {
            this.allowedInStepOut = z2;
        }
    }

    public static class PatchPoint {
        public long oldPosition = -1;
        public int oldLength = -1;
        public long length = -1;

        public PatchPoint clear() {
            return initialize(-1L, -1, -1L);
        }

        public PatchPoint initialize(long j2, int i2, long j3) {
            this.oldPosition = j2;
            this.oldLength = i2;
            this.length = j3;
            return this;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("(PP old::(");
            sb.append(this.oldPosition);
            sb.append(" ");
            sb.append(this.oldLength);
            sb.append(") patch::(");
            return PendingValue$$ExternalSyntheticOutline0.m(this.length, CrashDetailKeys.CLOSED_PARENTHESIS, sb);
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'PREALLOCATE_0' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static abstract class PreallocationMode {
        private static final /* synthetic */ PreallocationMode[] $VALUES;
        public static final PreallocationMode PREALLOCATE_0;
        public static final PreallocationMode PREALLOCATE_1;
        public static final PreallocationMode PREALLOCATE_2;
        private final byte[] annotationsTypedPreallocatedBytes;
        private final byte[][] containerTypedPreallocatedBytes;
        private final int contentMaxLength;
        private final int typedLength;

        static {
            int i2 = 0;
            int i3 = 1;
            PreallocationMode preallocationMode = new PreallocationMode("PREALLOCATE_0", i2, i2, i3) { // from class: com.amazon.ion.impl.bin.IonRawBinaryWriter.PreallocationMode.1
                @Override // com.amazon.ion.impl.bin.IonRawBinaryWriter.PreallocationMode
                public void patchLength(WriteBuffer writeBuffer, long j2, long j3) {
                    throw new IllegalStateException("Cannot patch in PREALLOCATE 0 mode");
                }
            };
            PREALLOCATE_0 = preallocationMode;
            int i4 = 2;
            PreallocationMode preallocationMode2 = new PreallocationMode("PREALLOCATE_1", i3, 127, i4) { // from class: com.amazon.ion.impl.bin.IonRawBinaryWriter.PreallocationMode.2
                @Override // com.amazon.ion.impl.bin.IonRawBinaryWriter.PreallocationMode
                public void patchLength(WriteBuffer writeBuffer, long j2, long j3) {
                    writeBuffer.writeVarUIntDirect1At(j2, j3);
                }
            };
            PREALLOCATE_1 = preallocationMode2;
            PreallocationMode preallocationMode3 = new PreallocationMode("PREALLOCATE_2", i4, 16383, 3) { // from class: com.amazon.ion.impl.bin.IonRawBinaryWriter.PreallocationMode.3
                @Override // com.amazon.ion.impl.bin.IonRawBinaryWriter.PreallocationMode
                public void patchLength(WriteBuffer writeBuffer, long j2, long j3) {
                    writeBuffer.writeVarUIntDirect2At(j2, j3);
                }
            };
            PREALLOCATE_2 = preallocationMode3;
            $VALUES = new PreallocationMode[]{preallocationMode, preallocationMode2, preallocationMode3};
        }

        private PreallocationMode(String str, int i2, int i3, int i4) {
            super(str, i2);
            this.contentMaxLength = i3;
            this.typedLength = i4;
            this.containerTypedPreallocatedBytes = IonRawBinaryWriter.makeContainerTypedPreallocatedTable(i4);
            this.annotationsTypedPreallocatedBytes = IonRawBinaryWriter.makeTypedPreallocatedBytes(238, i4);
        }

        public static PreallocationMode valueOf(String str) {
            return (PreallocationMode) Enum.valueOf(PreallocationMode.class, str);
        }

        public static PreallocationMode[] values() {
            return (PreallocationMode[]) $VALUES.clone();
        }

        public static PreallocationMode withPadSize(int i2) {
            if (i2 == 0) {
                return PREALLOCATE_0;
            }
            if (i2 == 1) {
                return PREALLOCATE_1;
            }
            if (i2 == 2) {
                return PREALLOCATE_2;
            }
            throw new IllegalArgumentException(j$a$$ExternalSyntheticOutline1.m(i2, "No such preallocation mode for: "));
        }

        public int numberOfLengthBytes() {
            return this.typedLength - 1;
        }

        public abstract void patchLength(WriteBuffer writeBuffer, long j2, long j3);
    }

    public enum StreamCloseMode {
        NO_CLOSE,
        CLOSE
    }

    public enum StreamFlushMode {
        NO_FLUSH,
        FLUSH
    }

    @FunctionalInterface
    public interface ThrowingRunnable {
        void run() throws IOException;
    }

    static {
        byte[] bArr = new byte[IonType.values().length];
        NULLS = bArr;
        IonType ionType = IonType.NULL;
        bArr[ionType.ordinal()] = 15;
        bArr[IonType.BOOL.ordinal()] = Ascii.US;
        bArr[IonType.INT.ordinal()] = 47;
        bArr[IonType.FLOAT.ordinal()] = 79;
        bArr[IonType.DECIMAL.ordinal()] = 95;
        bArr[IonType.TIMESTAMP.ordinal()] = ISOFileInfo.FCI_BYTE;
        bArr[IonType.SYMBOL.ordinal()] = 127;
        bArr[IonType.STRING.ordinal()] = -113;
        bArr[IonType.CLOB.ordinal()] = CBORConstants.BYTE_ARRAY_INDEFINITE;
        bArr[IonType.BLOB.ordinal()] = -81;
        bArr[IonType.LIST.ordinal()] = -65;
        bArr[IonType.SEXP.ordinal()] = -49;
        bArr[IonType.STRUCT.ordinal()] = -33;
        NULL_NULL = bArr[ionType.ordinal()];
        BIG_INT_LONG_MAX_VALUE = BigInteger.valueOf(Long.MAX_VALUE);
        BIG_INT_LONG_MIN_VALUE = BigInteger.valueOf(Long.MIN_VALUE);
        STRING_TYPED_PREALLOCATED_2 = makeTypedPreallocatedBytes(142, 2);
        STRING_TYPED_PREALLOCATED_3 = makeTypedPreallocatedBytes(142, 3);
    }

    public IonRawBinaryWriter(BlockAllocatorProvider blockAllocatorProvider, int i2, OutputStream outputStream, AbstractIonWriter.WriteValueOptimization writeValueOptimization, StreamCloseMode streamCloseMode, StreamFlushMode streamFlushMode, PreallocationMode preallocationMode, boolean z2, boolean z3, ThrowingRunnable throwingRunnable) throws IOException {
        super(writeValueOptimization);
        this.utf8StringEncoder = Utf8StringEncoderPool.getInstance().getOrCreate();
        outputStream.getClass();
        BlockAllocator blockAllocatorVendAllocator = blockAllocatorProvider.vendAllocator(i2);
        this.allocator = blockAllocatorVendAllocator;
        this.out = outputStream;
        this.streamCloseMode = streamCloseMode;
        this.streamFlushMode = streamFlushMode;
        this.preallocationMode = preallocationMode;
        this.isFloatBinary32Enabled = z2;
        this.buffer = new WriteBuffer(blockAllocatorVendAllocator, new Runnable() { // from class: com.amazon.ion.impl.bin.IonRawBinaryWriter$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.endOfBlockSizeReached();
            }
        });
        this.patchPoints = new _Private_RecyclingQueue<>(512, new IonRawBinaryWriter$$ExternalSyntheticLambda3());
        this.containers = new _Private_RecyclingStack<>(10, new _Private_RecyclingStack.ElementFactory<ContainerInfo>() { // from class: com.amazon.ion.impl.bin.IonRawBinaryWriter.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.amazon.ion.impl._Private_RecyclingStack.ElementFactory
            public ContainerInfo newElement() {
                return IonRawBinaryWriter.this.new ContainerInfo();
            }
        });
        this.depth = 0;
        this.hasWrittenValuesSinceFinished = false;
        this.hasWrittenValuesSinceConstructed = false;
        this.currentFieldSid = -1;
        this.currentAnnotationSids = new IntList();
        this.hasTopLevelSymbolTableAnnotation = false;
        this.closed = false;
        this.autoFlushEnabled = z3;
        this.autoFlush = throwingRunnable;
    }

    private void addPatchPoint(ContainerInfo containerInfo, long j2, int i2, long j3) {
        ListIterator<ContainerInfo> it = this.containers.iterator();
        while (it.hasNext() && it.next().patchIndex == -1) {
        }
        while (it.hasPrevious()) {
            ContainerInfo containerInfoPrevious = it.previous();
            if (containerInfoPrevious.patchIndex == -1) {
                containerInfoPrevious.patchIndex = this.patchPoints.push(new IonRawBinaryWriter$$ExternalSyntheticLambda1());
            }
        }
        int iVarUIntLength = WriteBuffer.varUIntLength(j3);
        containerInfo.appendPatch(j2, i2, j3);
        updateLength(iVarUIntLength - i2);
    }

    private static byte[] bytes(int... iArr) {
        byte[] bArr = new byte[iArr.length];
        for (int i2 = 0; i2 < iArr.length; i2++) {
            bArr[i2] = (byte) iArr[i2];
        }
        return bArr;
    }

    private static void checkSid(int i2) {
        if (i2 < 0) {
            throw new IllegalArgumentException(j$a$$ExternalSyntheticOutline1.m(i2, "Invalid symbol with SID: "));
        }
    }

    private void clearAnnotations() {
        this.currentAnnotationSids.clear();
        this.hasTopLevelSymbolTableAnnotation = false;
    }

    private void finishValue() throws IOException {
        if (!this.containers.isEmpty() && this.containers.peek().type == ContainerType.ANNOTATION) {
            popContainer();
        }
        this.hasWrittenValuesSinceFinished = true;
        this.hasWrittenValuesSinceConstructed = true;
        if (this.flushAfterCurrentValue && this.depth == 0) {
            this.autoFlush.run();
            this.flushAfterCurrentValue = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$pushContainer$0(ContainerType containerType, ContainerInfo containerInfo) {
        containerInfo.initialize(containerType, this.buffer.position() + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[][] makeContainerTypedPreallocatedTable(int i2) {
        byte[][] bArr = new byte[IonType.values().length][];
        bArr[IonType.LIST.ordinal()] = makeTypedPreallocatedBytes(190, i2);
        bArr[IonType.SEXP.ordinal()] = makeTypedPreallocatedBytes(206, i2);
        bArr[IonType.STRUCT.ordinal()] = makeTypedPreallocatedBytes(ErrorCode.TE_UPLOAD_PHONE_NUMBER, i2);
        return bArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final byte[] makeTypedPreallocatedBytes(int i2, int i3) {
        byte[] bArr = new byte[i3];
        bArr[0] = (byte) i2;
        if (i3 > 1) {
            bArr[i3 - 1] = -128;
        }
        return bArr;
    }

    private void patchSingleByteTypedOptimisticValue(byte b2, ContainerInfo containerInfo) {
        long j2 = containerInfo.length;
        if (j2 <= 13) {
            this.buffer.writeUInt8At(containerInfo.position - 1, ((long) b2) | j2);
        } else {
            this.buffer.writeUInt8At(containerInfo.position - 1, b2 | 14);
            addPatchPoint(containerInfo, containerInfo.position, 0, containerInfo.length);
        }
    }

    private ContainerInfo popContainer() {
        IonRawBinaryWriter ionRawBinaryWriter;
        long j2;
        long j3;
        ContainerInfo containerInfoPop = this.containers.pop();
        if (containerInfoPop == null) {
            throw new IllegalStateException("Tried to pop container state without said container");
        }
        long j4 = containerInfoPop.length;
        if (containerInfoPop.type != ContainerType.VALUE) {
            long j5 = containerInfoPop.position;
            if (j4 <= 13) {
                int iNumberOfLengthBytes = this.preallocationMode.numberOfLengthBytes();
                this.buffer.shiftBytesLeft((int) j4, iNumberOfLengthBytes);
                this.buffer.writeLowerNibbleAt(j5 - 1, j4);
                j3 = j4 - ((long) iNumberOfLengthBytes);
                ionRawBinaryWriter = this;
            } else {
                if (j4 <= this.preallocationMode.contentMaxLength) {
                    j2 = j4;
                    this.preallocationMode.patchLength(this.buffer, j5, j2);
                    ionRawBinaryWriter = this;
                } else {
                    ionRawBinaryWriter = this;
                    j4 = j4;
                    ionRawBinaryWriter.addPatchPoint(containerInfoPop, j5, this.preallocationMode.numberOfLengthBytes(), j4);
                }
                j3 = j2;
            }
            ionRawBinaryWriter.updateLength(j3);
            return containerInfoPop;
        }
        ionRawBinaryWriter = this;
        j2 = j4;
        j3 = j2;
        ionRawBinaryWriter.updateLength(j3);
        return containerInfoPop;
    }

    private void prepareValue() {
        if (isInStruct() && this.currentFieldSid <= -1) {
            throw new IllegalStateException("IonWriter.setFieldName() must be called before writing a value into a struct.");
        }
        int i2 = this.currentFieldSid;
        if (i2 > -1) {
            checkSid(i2);
            writeVarUInt(this.currentFieldSid);
            this.currentFieldSid = -1;
        }
        if (this.currentAnnotationSids.isEmpty()) {
            return;
        }
        updateLength(this.preallocationMode.typedLength);
        pushContainer(ContainerType.ANNOTATION);
        this.buffer.writeBytes(this.preallocationMode.annotationsTypedPreallocatedBytes);
        long jPosition = this.buffer.position();
        this.buffer.writeVarUInt(0L);
        int iWriteVarUInt = 0;
        for (int i3 = 0; i3 < this.currentAnnotationSids.size(); i3++) {
            int i4 = this.currentAnnotationSids.get(i3);
            checkSid(i4);
            iWriteVarUInt += this.buffer.writeVarUInt(i4);
        }
        if (iWriteVarUInt > 127) {
            throw new IonException("Annotations too large: " + this.currentAnnotationSids);
        }
        updateLength(iWriteVarUInt + 1);
        this.buffer.writeVarUIntDirect1At(jPosition, iWriteVarUInt);
        this.currentAnnotationSids.clear();
        this.hasTopLevelSymbolTableAnnotation = false;
    }

    private void pushContainer(final ContainerType containerType) {
        this.containers.push(new _Private_RecyclingStack.Recycler() { // from class: com.amazon.ion.impl.bin.IonRawBinaryWriter$$ExternalSyntheticLambda0
            @Override // com.amazon.ion.impl._Private_RecyclingStack.Recycler
            public final void recycle(Object obj) {
                this.f$0.lambda$pushContainer$0(containerType, (IonRawBinaryWriter.ContainerInfo) obj);
            }
        });
    }

    private void reclaimPlaceholderPatchPoint(int i2) {
        if (i2 >= this.patchPoints.size() - 1) {
            this.patchPoints.remove();
        }
    }

    private void updateLength(long j2) {
        if (this.containers.isEmpty()) {
            return;
        }
        this.containers.peek().length += j2;
    }

    private void writeDecimalValue(BigDecimal bigDecimal) {
        boolean zIsNegativeZero = Decimal.isNegativeZero(bigDecimal);
        int iSignum = bigDecimal.signum();
        writeVarInt(-bigDecimal.scale());
        BigInteger bigIntegerUnscaledValue = bigDecimal.unscaledValue();
        if (bigIntegerUnscaledValue.compareTo(BIG_INT_LONG_MIN_VALUE) < 0 || bigIntegerUnscaledValue.compareTo(BIG_INT_LONG_MAX_VALUE) > 0) {
            if (iSignum <= 0) {
                bigIntegerUnscaledValue = bigIntegerUnscaledValue.negate();
            }
            byte[] byteArray = bigIntegerUnscaledValue.toByteArray();
            if (iSignum < 0) {
                byte b2 = byteArray[0];
                if ((b2 & 128) == 0) {
                    byteArray[0] = (byte) (b2 | 128);
                } else {
                    updateLength(1L);
                    this.buffer.writeUInt8(128L);
                }
            }
            updateLength(byteArray.length);
            this.buffer.writeBytes(byteArray);
            return;
        }
        long jLongValue = bigIntegerUnscaledValue.longValue();
        if (iSignum != 0 || zIsNegativeZero) {
            if (zIsNegativeZero) {
                updateLength(1L);
                this.buffer.writeByte((byte) -128);
                return;
            }
            if (jLongValue == Long.MIN_VALUE) {
                updateLength(9L);
                this.buffer.writeUInt8(128L);
                this.buffer.writeUInt64(jLongValue);
                return;
            }
            if (jLongValue >= -127 && jLongValue <= 127) {
                updateLength(1L);
                this.buffer.writeInt8(jLongValue);
                return;
            }
            if (jLongValue >= -32767 && jLongValue <= 32767) {
                updateLength(2L);
                this.buffer.writeInt16(jLongValue);
                return;
            }
            if (jLongValue >= -8388607 && jLongValue <= 8388607) {
                updateLength(3L);
                this.buffer.writeInt24(jLongValue);
                return;
            }
            if (jLongValue >= -2147483647L && jLongValue <= SieveCacheKt.NodeLinkMask) {
                updateLength(4L);
                this.buffer.writeInt32(jLongValue);
                return;
            }
            if (jLongValue >= -549755813887L && jLongValue <= 549755813887L) {
                updateLength(5L);
                this.buffer.writeInt40(jLongValue);
                return;
            }
            if (jLongValue >= -140737488355327L && jLongValue <= 140737488355327L) {
                updateLength(6L);
                this.buffer.writeInt48(jLongValue);
            } else if (jLongValue < -36028797018963967L || jLongValue > 36028797018963967L) {
                updateLength(8L);
                this.buffer.writeInt64(jLongValue);
            } else {
                updateLength(7L);
                this.buffer.writeInt56(jLongValue);
            }
        }
    }

    private void writeTypedBytes(int i2, byte[] bArr, int i3, int i4) {
        int iWriteVarUInt = i4 + 1;
        if (i4 < 14) {
            this.buffer.writeUInt8(i2 | i4);
        } else {
            this.buffer.writeUInt8(i2 | 14);
            iWriteVarUInt += this.buffer.writeVarUInt(i4);
        }
        updateLength(iWriteVarUInt);
        this.buffer.writeBytes(bArr, i3, i4);
    }

    private void writeTypedUInt(int i2, long j2) {
        if (j2 <= 255) {
            updateLength(2L);
            this.buffer.writeUInt8(i2 | 1);
            this.buffer.writeUInt8(j2);
            return;
        }
        if (j2 <= WebSocketProtocol.PAYLOAD_SHORT_MAX) {
            updateLength(3L);
            this.buffer.writeUInt8(i2 | 2);
            this.buffer.writeUInt16(j2);
            return;
        }
        if (j2 <= 16777215) {
            updateLength(4L);
            this.buffer.writeUInt8(i2 | 3);
            this.buffer.writeUInt24(j2);
            return;
        }
        if (j2 <= 4294967295L) {
            updateLength(5L);
            this.buffer.writeUInt8(i2 | 4);
            this.buffer.writeUInt32(j2);
            return;
        }
        if (j2 <= 1099511627775L) {
            updateLength(6L);
            this.buffer.writeUInt8(i2 | 5);
            this.buffer.writeUInt40(j2);
        } else if (j2 <= 281474976710655L) {
            updateLength(7L);
            this.buffer.writeUInt8(i2 | 6);
            this.buffer.writeUInt48(j2);
        } else if (j2 <= 72057594037927935L) {
            updateLength(8L);
            this.buffer.writeUInt8(i2 | 7);
            this.buffer.writeUInt56(j2);
        } else {
            updateLength(9L);
            this.buffer.writeUInt8(i2 | 8);
            this.buffer.writeUInt64(j2);
        }
    }

    private void writeVarInt(long j2) {
        updateLength(this.buffer.writeVarInt(j2));
    }

    private void writeVarUInt(long j2) {
        if (j2 < 0) {
            throw new IonException("Cannot write negative value as unsigned");
        }
        updateLength(this.buffer.writeVarUInt(j2));
    }

    @Override // com.amazon.ion.IonWriter
    public void addTypeAnnotation(String str) {
        throw new UnsupportedOperationException("Cannot add annotations on a low-level binary writer via string");
    }

    @Override // com.amazon.ion.impl.bin._Private_IonRawWriter
    public void addTypeAnnotationSymbol(int i2) {
        if (this.depth == 0 && i2 == 3) {
            this.hasTopLevelSymbolTableAnnotation = true;
        }
        this.currentAnnotationSids.add(i2);
    }

    public void addTypeAnnotationSymbol(SymbolToken symbolToken) {
        addTypeAnnotationSymbol(symbolToken.getSid());
    }

    @Override // com.amazon.ion.IonWriter, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.closed) {
            return;
        }
        try {
            try {
                finish();
            } finally {
                this.closed = true;
                if (this.streamCloseMode == StreamCloseMode.CLOSE) {
                    this.out.close();
                }
            }
        } catch (IllegalStateException unused) {
        }
        this.buffer.close();
        this.allocator.close();
        this.utf8StringEncoder.close();
    }

    public void endOfBlockSizeReached() {
        this.flushAfterCurrentValue = this.autoFlushEnabled;
    }

    @Override // com.amazon.ion.IonWriter
    public void finish() throws IOException {
        if (this.closed) {
            return;
        }
        if (!this.containers.isEmpty() || this.depth > 0) {
            throw new IllegalStateException("Cannot finish within container: " + this.containers);
        }
        if (this.patchPoints.isEmpty()) {
            this.buffer.writeTo(this.out);
        } else {
            Iterator<PatchPoint> itIterate = this.patchPoints.iterate();
            long j2 = 0;
            while (itIterate.hasNext()) {
                PatchPoint next = itIterate.next();
                if (next.length >= 0) {
                    this.buffer.writeTo(this.out, j2, next.oldPosition - j2);
                    WriteBuffer.writeVarUIntTo(this.out, next.length);
                    j2 = ((long) next.oldLength) + next.oldPosition;
                }
            }
            WriteBuffer writeBuffer = this.buffer;
            writeBuffer.writeTo(this.out, j2, writeBuffer.position() - j2);
        }
        this.patchPoints.clear();
        this.buffer.reset();
        if (this.streamFlushMode == StreamFlushMode.FLUSH) {
            this.out.flush();
        }
        this.hasWrittenValuesSinceFinished = false;
    }

    @Override // com.amazon.ion.IonWriter, java.io.Flushable
    public void flush() throws IOException {
    }

    @Override // com.amazon.ion.impl._Private_IonWriter
    public IonCatalog getCatalog() {
        throw new UnsupportedOperationException();
    }

    public WriteBuffer getCurrentBuffer() {
        return this.buffer;
    }

    @Override // com.amazon.ion.impl._Private_IonWriter
    public int getDepth() {
        return this.depth;
    }

    public int getFieldId() {
        return this.currentFieldSid;
    }

    @Override // com.amazon.ion.IonWriter
    public SymbolTable getSymbolTable() {
        return Symbols.systemSymbolTable();
    }

    public boolean hasAnnotations() {
        return !this.currentAnnotationSids.isEmpty();
    }

    public boolean hasTopLevelSymbolTableAnnotation() {
        return this.hasTopLevelSymbolTableAnnotation;
    }

    public boolean hasWrittenValuesSinceConstructed() {
        return this.hasWrittenValuesSinceConstructed;
    }

    public boolean hasWrittenValuesSinceFinished() {
        return this.hasWrittenValuesSinceFinished;
    }

    @Override // com.amazon.ion.impl._Private_IonWriter
    public boolean isFieldNameSet() {
        return this.currentFieldSid > -1;
    }

    public boolean isIVM(int i2) {
        return this.depth == 0 && i2 == 2 && !hasAnnotations();
    }

    @Override // com.amazon.ion.IonWriter
    public boolean isInStruct() {
        return !this.containers.isEmpty() && this.containers.peek().type == ContainerType.STRUCT;
    }

    public long position() {
        return this.buffer.position();
    }

    @Override // com.amazon.ion.IonWriter
    public void setFieldName(String str) {
        throw new UnsupportedOperationException("Cannot set field name on a low-level binary writer via string");
    }

    @Override // com.amazon.ion.impl.bin._Private_IonRawWriter
    public void setFieldNameSymbol(int i2) {
        if (!isInStruct()) {
            throw new IonException("Cannot set field name outside of struct context");
        }
        this.currentFieldSid = i2;
    }

    @Override // com.amazon.ion.IonWriter
    public void setFieldNameSymbol(SymbolToken symbolToken) {
        setFieldNameSymbol(symbolToken.getSid());
    }

    @Override // com.amazon.ion.impl.bin._Private_IonRawWriter
    public void setTypeAnnotationSymbols(int... iArr) {
        clearAnnotations();
        if (iArr != null) {
            for (int i2 : iArr) {
                addTypeAnnotationSymbol(i2);
            }
        }
    }

    @Override // com.amazon.ion.IonWriter
    public void setTypeAnnotationSymbols(SymbolToken... symbolTokenArr) {
        clearAnnotations();
        if (symbolTokenArr != null) {
            for (SymbolToken symbolToken : symbolTokenArr) {
                if (symbolToken == null) {
                    return;
                }
                addTypeAnnotationSymbol(symbolToken.getSid());
            }
        }
    }

    @Override // com.amazon.ion.IonWriter
    public void setTypeAnnotations(String... strArr) {
        throw new UnsupportedOperationException("Cannot set annotations on a low-level binary writer via string");
    }

    @Override // com.amazon.ion.IonWriter
    public void stepIn(IonType ionType) throws IOException {
        if (!IonType.isContainer(ionType)) {
            throw new IonException("Cannot step into " + ionType);
        }
        prepareValue();
        updateLength(this.preallocationMode.typedLength);
        pushContainer(ionType == IonType.STRUCT ? ContainerType.STRUCT : ContainerType.SEQUENCE);
        this.depth++;
        this.buffer.writeBytes(this.preallocationMode.containerTypedPreallocatedBytes[ionType.ordinal()]);
    }

    @Override // com.amazon.ion.IonWriter
    public void stepOut() throws IOException {
        if (this.currentFieldSid > -1) {
            throw new IonException("Cannot step out with field name set");
        }
        if (!this.currentAnnotationSids.isEmpty()) {
            throw new IonException("Cannot step out with field name set");
        }
        if (this.containers.isEmpty() || !this.containers.peek().type.allowedInStepOut) {
            throw new IonException("Cannot step out when not in container");
        }
        popContainer();
        this.depth--;
        finishValue();
    }

    public void truncate(long j2) {
        this.buffer.truncate(j2);
        Iterator<PatchPoint> itIterate = this.patchPoints.iterate();
        int i2 = 0;
        while (itIterate.hasNext()) {
            PatchPoint next = itIterate.next();
            if (next.length > -1 && next.oldPosition >= j2) {
                this.patchPoints.truncate(i2 - 1);
                return;
            }
            i2++;
        }
    }

    @Override // com.amazon.ion.IonWriter
    public void writeBlob(byte[] bArr) throws IOException {
        if (bArr == null) {
            writeNull(IonType.BLOB);
        } else {
            writeBlob(bArr, 0, bArr.length);
        }
    }

    @Override // com.amazon.ion.IonWriter
    public void writeBlob(byte[] bArr, int i2, int i3) throws IOException {
        if (bArr == null) {
            writeNull(IonType.BLOB);
            return;
        }
        prepareValue();
        writeTypedBytes(-96, bArr, i2, i3);
        finishValue();
    }

    @Override // com.amazon.ion.IonWriter
    public void writeBool(boolean z2) throws IOException {
        prepareValue();
        updateLength(1L);
        if (z2) {
            this.buffer.writeByte((byte) 17);
        } else {
            this.buffer.writeByte((byte) 16);
        }
        finishValue();
    }

    @Override // com.amazon.ion.impl._Private_ByteTransferSink
    public void writeBytes(byte[] bArr, int i2, int i3) throws IOException {
        prepareValue();
        updateLength(i3);
        this.buffer.writeBytes(bArr, i2, i3);
        finishValue();
    }

    @Override // com.amazon.ion.IonWriter
    public void writeClob(byte[] bArr) throws IOException {
        if (bArr == null) {
            writeNull(IonType.CLOB);
        } else {
            writeClob(bArr, 0, bArr.length);
        }
    }

    @Override // com.amazon.ion.IonWriter
    public void writeClob(byte[] bArr, int i2, int i3) throws IOException {
        if (bArr == null) {
            writeNull(IonType.CLOB);
            return;
        }
        prepareValue();
        writeTypedBytes(-112, bArr, i2, i3);
        finishValue();
    }

    @Override // com.amazon.ion.IonWriter
    public void writeDecimal(BigDecimal bigDecimal) throws IOException {
        if (bigDecimal == null) {
            writeNull(IonType.DECIMAL);
            return;
        }
        prepareValue();
        if (bigDecimal.signum() == 0 && bigDecimal.scale() == 0 && !Decimal.isNegativeZero(bigDecimal)) {
            updateLength(1L);
            this.buffer.writeUInt8(80L);
        } else {
            updateLength(1L);
            pushContainer(ContainerType.VALUE);
            this.buffer.writeByte((byte) 80);
            writeDecimalValue(bigDecimal);
            patchSingleByteTypedOptimisticValue((byte) 80, popContainer());
        }
        finishValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    @Override // com.amazon.ion.IonWriter
    public void writeFloat(double d2) throws IOException {
        prepareValue();
        if (this.isFloatBinary32Enabled) {
            float f2 = (float) d2;
            if (d2 == f2) {
                updateLength(5L);
                this.buffer.writeUInt8(68L);
                this.buffer.writeUInt32(Float.floatToRawIntBits(f2));
            } else {
                updateLength(9L);
                this.buffer.writeUInt8(72L);
                this.buffer.writeUInt64(Double.doubleToRawLongBits(d2));
            }
        } else {
            updateLength(9L);
            this.buffer.writeUInt8(72L);
            this.buffer.writeUInt64(Double.doubleToRawLongBits(d2));
        }
        finishValue();
    }

    @Override // com.amazon.ion.IonWriter
    public void writeInt(long j2) throws IOException {
        prepareValue();
        if (j2 == 0) {
            updateLength(1L);
            this.buffer.writeByte((byte) 32);
        } else if (j2 >= 0) {
            writeTypedUInt(32, j2);
        } else if (j2 == Long.MIN_VALUE) {
            updateLength(9L);
            this.buffer.writeUInt8(56L);
            this.buffer.writeUInt64(j2);
        } else {
            writeTypedUInt(48, -j2);
        }
        finishValue();
    }

    @Override // com.amazon.ion.IonWriter
    public void writeInt(BigInteger bigInteger) throws IOException {
        int i2;
        if (bigInteger == null) {
            writeNull(IonType.INT);
            return;
        }
        if (bigInteger.compareTo(BIG_INT_LONG_MIN_VALUE) >= 0 && bigInteger.compareTo(BIG_INT_LONG_MAX_VALUE) <= 0) {
            writeInt(bigInteger.longValue());
            return;
        }
        prepareValue();
        if (bigInteger.signum() < 0) {
            bigInteger = bigInteger.negate();
            i2 = 48;
        } else {
            i2 = 32;
        }
        byte[] byteArray = bigInteger.toByteArray();
        writeTypedBytes(i2, byteArray, 0, byteArray.length);
        finishValue();
    }

    @Override // com.amazon.ion.impl._Private_IonWriter
    public void writeIonVersionMarker() throws IOException {
        this.buffer.writeBytes(IVM);
    }

    @Override // com.amazon.ion.IonWriter
    public void writeNull() throws IOException {
        prepareValue();
        updateLength(1L);
        this.buffer.writeByte(NULL_NULL);
        finishValue();
    }

    @Override // com.amazon.ion.IonWriter
    public void writeNull(IonType ionType) throws IOException {
        byte b2 = NULL_NULL;
        if (ionType != null && (b2 = NULLS[ionType.ordinal()]) == 0) {
            throw new IllegalArgumentException("Cannot write a null for: " + ionType);
        }
        prepareValue();
        updateLength(1L);
        this.buffer.writeByte(b2);
        finishValue();
    }

    @Override // com.amazon.ion.IonWriter
    public void writeString(String str) throws IOException {
        if (str == null) {
            writeNull(IonType.STRING);
            return;
        }
        prepareValue();
        Utf8StringEncoder.Result resultEncode = this.utf8StringEncoder.encode(str);
        int encodedLength = resultEncode.getEncodedLength();
        byte[] buffer = resultEncode.getBuffer();
        long jPosition = this.buffer.position();
        if (encodedLength <= 13) {
            this.buffer.writeUInt8(encodedLength | WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT);
        } else {
            this.buffer.writeUInt8(-114L);
            this.buffer.writeVarUInt(encodedLength);
        }
        this.buffer.writeBytes(buffer, 0, encodedLength);
        updateLength(this.buffer.position() - jPosition);
        finishValue();
    }

    @Override // com.amazon.ion.impl.bin.AbstractIonWriter
    public void writeString(byte[] bArr, int i2, int i3) throws IOException {
        if (bArr == null) {
            writeNull(IonType.STRING);
            return;
        }
        prepareValue();
        writeTypedBytes(WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT, bArr, i2, i3);
        finishValue();
    }

    @Override // com.amazon.ion.IonWriter
    public void writeSymbol(String str) throws IOException {
        throw new UnsupportedOperationException("Symbol writing via string is not supported in low-level binary writer");
    }

    @Override // com.amazon.ion.impl.bin._Private_IonRawWriter
    public void writeSymbolToken(int i2) throws IOException {
        if (isIVM(i2)) {
            throw new IonException("Direct writing of IVM is not supported in low-level binary writer");
        }
        checkSid(i2);
        prepareValue();
        writeTypedUInt(112, i2);
        finishValue();
    }

    @Override // com.amazon.ion.IonWriter
    public void writeSymbolToken(SymbolToken symbolToken) throws IOException {
        if (symbolToken == null) {
            writeNull(IonType.SYMBOL);
        } else {
            writeSymbolToken(symbolToken.getSid());
        }
    }

    @Override // com.amazon.ion.IonWriter
    public void writeTimestamp(Timestamp timestamp) throws IOException {
        if (timestamp == null) {
            writeNull(IonType.TIMESTAMP);
            return;
        }
        prepareValue();
        updateLength(1L);
        pushContainer(ContainerType.VALUE);
        this.buffer.writeByte((byte) 96);
        Integer localOffset = timestamp.getLocalOffset();
        if (localOffset == null) {
            updateLength(1L);
            this.buffer.writeByte((byte) -64);
        } else {
            writeVarInt(localOffset.intValue());
        }
        writeVarUInt(timestamp.getZYear());
        int iOrdinal = timestamp.getPrecision().ordinal();
        if (iOrdinal >= Timestamp.Precision.MONTH.ordinal()) {
            writeVarUInt(timestamp.getZMonth());
        }
        if (iOrdinal >= Timestamp.Precision.DAY.ordinal()) {
            writeVarUInt(timestamp.getZDay());
        }
        if (iOrdinal >= Timestamp.Precision.MINUTE.ordinal()) {
            writeVarUInt(timestamp.getZHour());
            writeVarUInt(timestamp.getZMinute());
        }
        if (iOrdinal >= Timestamp.Precision.SECOND.ordinal()) {
            writeVarUInt(timestamp.getZSecond());
            BigDecimal zFractionalSecond = timestamp.getZFractionalSecond();
            if (zFractionalSecond != null) {
                BigInteger bigIntegerUnscaledValue = zFractionalSecond.unscaledValue();
                int i2 = -zFractionalSecond.scale();
                if (!bigIntegerUnscaledValue.equals(BigInteger.ZERO) || i2 <= -1) {
                    writeDecimalValue(zFractionalSecond);
                }
            }
        }
        patchSingleByteTypedOptimisticValue((byte) 96, popContainer());
        finishValue();
    }
}
