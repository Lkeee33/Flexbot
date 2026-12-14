package com.amazon.ion.impl;

import com.amazon.ion.BufferConfiguration;
import com.amazon.ion.IonBufferConfiguration;
import com.amazon.ion.IonCursor;
import com.amazon.ion.IonException;
import com.amazon.ion.IonType;
import com.amazon.ion.IvmNotificationConsumer;
import com.amazon.ion.SystemSymbols;
import com.amazon.ion.util.IonStreamUtils;
import com.amazonaws.services.s3.model.InstructionFileId;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes24.dex */
class IonCursorBinary implements IonCursor {
    private static final int CONTAINER_STACK_INITIAL_CAPACITY = 8;
    private static final int DELIMITED_MARKER = -1;
    private static final IonBufferConfiguration[] FIXED_SIZE_CONFIGURATIONS;
    private static final int HIGHEST_BIT_BITMASK = 128;
    private static final int IVM_FINAL_BYTE = 234;
    private static final int IVM_REMAINING_LENGTH = 3;
    private static final int IVM_START_BYTE = 224;
    private static final int LOWER_SEVEN_BITS_BITMASK = 127;
    private static final int MAXIMUM_SUPPORTED_VAR_UINT_BYTES = 9;
    private static final int SINGLE_BYTE_MASK = 255;
    private static final int VALUE_BITS_PER_VARUINT_BYTE = 7;
    final Marker annotationSequenceMarker;
    byte[] buffer;
    java.nio.ByteBuffer byteBuffer;
    private long checkpoint;
    private CheckpointLocation checkpointLocation;
    int containerIndex;
    Marker[] containerStack;
    private final BufferConfiguration.DataHandler dataHandler;
    IonCursor.Event event;
    int fieldSid;
    boolean hasAnnotations;
    boolean isSlowMode;
    boolean isValueIncomplete;
    private IvmNotificationConsumer ivmConsumer;
    private long lastReportedByteTotal;
    long limit;
    private int majorVersion;
    int minorVersion;
    private long offset;
    Marker parent;
    private long peekIndex;
    private RefillableState refillableState;
    private final long startOffset;
    private IonTypeID[] typeIds;
    final Marker valueMarker;
    long valuePreHeaderIndex;
    IonTypeID valueTid;
    private static final int LIST_TYPE_ORDINAL = IonType.LIST.ordinal();
    private static final IvmNotificationConsumer NO_OP_IVM_NOTIFICATION_CONSUMER = new IonCursorBinary$$ExternalSyntheticLambda0();
    private static final RefillableState TERMINATED_STATE = new RefillableState(null, -1, -1, State.TERMINATED);

    /* JADX INFO: renamed from: com.amazon.ion.impl.IonCursorBinary$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$amazon$ion$impl$IonCursorBinary$CheckpointLocation;
        static final /* synthetic */ int[] $SwitchMap$com$amazon$ion$impl$IonCursorBinary$State;

        static {
            int[] iArr = new int[CheckpointLocation.values().length];
            $SwitchMap$com$amazon$ion$impl$IonCursorBinary$CheckpointLocation = iArr;
            try {
                iArr[CheckpointLocation.BEFORE_UNANNOTATED_TYPE_ID.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$amazon$ion$impl$IonCursorBinary$CheckpointLocation[CheckpointLocation.BEFORE_ANNOTATED_TYPE_ID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$amazon$ion$impl$IonCursorBinary$CheckpointLocation[CheckpointLocation.AFTER_SCALAR_HEADER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$amazon$ion$impl$IonCursorBinary$CheckpointLocation[CheckpointLocation.AFTER_CONTAINER_HEADER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[State.values().length];
            $SwitchMap$com$amazon$ion$impl$IonCursorBinary$State = iArr2;
            try {
                iArr2[State.SEEK.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$amazon$ion$impl$IonCursorBinary$State[State.FILL.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$amazon$ion$impl$IonCursorBinary$State[State.FILL_DELIMITED.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$amazon$ion$impl$IonCursorBinary$State[State.SEEK_DELIMITED.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$amazon$ion$impl$IonCursorBinary$State[State.TERMINATED.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public enum CheckpointLocation {
        BEFORE_UNANNOTATED_TYPE_ID,
        BEFORE_ANNOTATED_TYPE_ID,
        AFTER_SCALAR_HEADER,
        AFTER_CONTAINER_HEADER
    }

    public static class RefillableState {
        long capacity;
        final InputStream inputStream;
        final int maximumBufferSize;
        BufferConfiguration.OversizedValueHandler oversizedValueHandler;
        State state;
        int fillDepth = -1;
        long totalDiscardedBytes = 0;
        long bytesRequested = 0;
        boolean isSkippingCurrentValue = false;
        int individualBytesSkippedWithoutBuffering = 0;

        public RefillableState(InputStream inputStream, int i2, int i3, State state) {
            this.inputStream = inputStream;
            this.capacity = i2;
            this.maximumBufferSize = i3;
            this.state = state;
        }
    }

    public enum State {
        FILL,
        FILL_DELIMITED,
        SEEK,
        SEEK_DELIMITED,
        READY,
        TERMINATED
    }

    static {
        int iLogBase2 = logBase2(IonBufferConfiguration.DEFAULT.getInitialBufferSize());
        FIXED_SIZE_CONFIGURATIONS = new IonBufferConfiguration[iLogBase2 + 1];
        for (int i2 = 0; i2 <= iLogBase2; i2++) {
            int iMax = Math.max(8, (int) Math.pow(2.0d, i2));
            FIXED_SIZE_CONFIGURATIONS[i2] = IonBufferConfiguration.Builder.from(IonBufferConfiguration.DEFAULT).withInitialBufferSize(iMax).withMaximumBufferSize(iMax).build();
        }
    }

    public IonCursorBinary(IonBufferConfiguration ionBufferConfiguration, InputStream inputStream, byte[] bArr, int i2, int i3) {
        this.containerStack = new Marker[8];
        this.containerIndex = -1;
        this.parent = null;
        this.annotationSequenceMarker = new Marker(-1, 0);
        this.hasAnnotations = false;
        this.valueMarker = new Marker(-1, 0);
        this.valuePreHeaderIndex = 0L;
        this.valueTid = null;
        this.ivmConsumer = NO_OP_IVM_NOTIFICATION_CONSUMER;
        this.event = IonCursor.Event.NEEDS_DATA;
        this.majorVersion = -1;
        this.minorVersion = 0;
        this.fieldSid = -1;
        this.typeIds = IonTypeID.TYPE_IDS_NO_IVM;
        this.checkpointLocation = CheckpointLocation.BEFORE_UNANNOTATED_TYPE_ID;
        this.isValueIncomplete = false;
        this.lastReportedByteTotal = 0L;
        if (ionBufferConfiguration == IonBufferConfiguration.DEFAULT) {
            this.dataHandler = null;
            if (inputStream instanceof ByteArrayInputStream) {
                ionBufferConfiguration = getFixedSizeConfigurationFor((ByteArrayInputStream) inputStream, i3);
            }
        } else {
            validate(ionBufferConfiguration);
            this.dataHandler = getDataHandler(ionBufferConfiguration);
        }
        this.peekIndex = 0L;
        this.checkpoint = 0L;
        for (int i4 = 0; i4 < 8; i4++) {
            this.containerStack[i4] = new Marker(-1, -1);
        }
        byte[] bArr2 = new byte[ionBufferConfiguration.getInitialBufferSize()];
        this.buffer = bArr2;
        this.startOffset = 0L;
        this.offset = 0L;
        this.limit = 0L;
        if (i3 > 0) {
            System.arraycopy(bArr, i2, bArr2, 0, i3);
            this.limit = i3;
        }
        this.byteBuffer = java.nio.ByteBuffer.wrap(this.buffer, 0, ionBufferConfiguration.getInitialBufferSize());
        this.isSlowMode = true;
        this.refillableState = new RefillableState(inputStream, ionBufferConfiguration.getInitialBufferSize(), ionBufferConfiguration.getMaximumBufferSize(), State.READY);
        registerOversizedValueHandler(ionBufferConfiguration.getOversizedValueHandler());
    }

    public IonCursorBinary(IonBufferConfiguration ionBufferConfiguration, byte[] bArr, int i2, int i3) {
        this.containerStack = new Marker[8];
        this.containerIndex = -1;
        this.parent = null;
        this.annotationSequenceMarker = new Marker(-1, 0);
        this.hasAnnotations = false;
        this.valueMarker = new Marker(-1, 0);
        this.valuePreHeaderIndex = 0L;
        this.valueTid = null;
        this.ivmConsumer = NO_OP_IVM_NOTIFICATION_CONSUMER;
        this.event = IonCursor.Event.NEEDS_DATA;
        this.majorVersion = -1;
        this.minorVersion = 0;
        this.fieldSid = -1;
        this.typeIds = IonTypeID.TYPE_IDS_NO_IVM;
        this.checkpointLocation = CheckpointLocation.BEFORE_UNANNOTATED_TYPE_ID;
        this.isValueIncomplete = false;
        this.lastReportedByteTotal = 0L;
        this.dataHandler = getDataHandler(ionBufferConfiguration);
        long j2 = i2;
        this.peekIndex = j2;
        this.valuePreHeaderIndex = j2;
        this.checkpoint = j2;
        for (int i4 = 0; i4 < 8; i4++) {
            this.containerStack[i4] = new Marker(-1, -1);
        }
        this.buffer = bArr;
        this.startOffset = j2;
        this.offset = j2;
        this.limit = i2 + i3;
        this.byteBuffer = java.nio.ByteBuffer.wrap(bArr, i2, i3);
        this.isSlowMode = false;
        this.refillableState = null;
    }

    private long availableAt(long j2) {
        return this.limit - j2;
    }

    private long calculateEndIndex_1_0(IonTypeID ionTypeID, boolean z2) {
        long jUncheckedReadVarUInt_1_0;
        if (ionTypeID.variableLength) {
            long j2 = this.peekIndex;
            if (j2 >= this.limit) {
                throw new IonException("Malformed data: declared length exceeds the number of bytes remaining in the stream.");
            }
            byte[] bArr = this.buffer;
            long j3 = 1 + j2;
            this.peekIndex = j3;
            byte b2 = bArr[(int) j2];
            if (b2 < 0) {
                jUncheckedReadVarUInt_1_0 = ((long) (b2 & 127)) + j3;
            } else {
                jUncheckedReadVarUInt_1_0 = uncheckedReadVarUInt_1_0(b2) + this.peekIndex;
                if (jUncheckedReadVarUInt_1_0 < 0) {
                    throw new IonException("Unsupported value: declared length is too long.");
                }
            }
        } else {
            jUncheckedReadVarUInt_1_0 = ((long) ionTypeID.length) + this.peekIndex;
        }
        IonType ionType = ionTypeID.type;
        if (ionType != null && ionType.ordinal() >= LIST_TYPE_ORDINAL) {
            this.event = IonCursor.Event.START_CONTAINER;
            return jUncheckedReadVarUInt_1_0;
        }
        if (ionTypeID.isNopPad) {
            uncheckedSeekPastNopPad(jUncheckedReadVarUInt_1_0, z2);
            return jUncheckedReadVarUInt_1_0;
        }
        this.event = IonCursor.Event.START_SCALAR;
        return jUncheckedReadVarUInt_1_0;
    }

    private long calculateEndIndex_1_1(IonTypeID ionTypeID, boolean z2) {
        throw new UnsupportedOperationException();
    }

    private boolean checkContainerEnd() {
        long j2 = this.parent.endIndex;
        long j3 = this.peekIndex;
        if (j2 > j3) {
            return false;
        }
        if (j2 == -1) {
            return this.isSlowMode ? slowIsDelimitedEnd_1_1() : uncheckedIsDelimitedEnd_1_1();
        }
        if (j2 != j3) {
            throw new IonException("Contained values overflowed the parent container length.");
        }
        this.event = IonCursor.Event.END_CONTAINER;
        this.valueTid = null;
        this.fieldSid = -1;
        return true;
    }

    private boolean ensureCapacity(long j2) {
        if (j2 < 0) {
            throw new IonException("The number of bytes required cannot be represented in a Java long.");
        }
        if (freeSpaceAt(this.offset) >= j2) {
            return true;
        }
        RefillableState refillableState = this.refillableState;
        int i2 = refillableState.maximumBufferSize;
        int i3 = (int) this.offset;
        long j3 = i2;
        if (j2 > j3) {
            refillableState.isSkippingCurrentValue = true;
            return false;
        }
        long j4 = refillableState.capacity;
        long j5 = j2 - j4;
        if (j5 > 0) {
            int iMin = (int) Math.min(Math.max(2 * j4, nextPowerOfTwo((int) (j4 + j5))), j3);
            byte[] bArr = new byte[iMin];
            moveBytesToStartOfBuffer(bArr, i3);
            long j6 = iMin;
            this.refillableState.capacity = j6;
            this.buffer = bArr;
            this.byteBuffer = java.nio.ByteBuffer.wrap(bArr, (int) this.offset, (int) j6);
        } else {
            moveBytesToStartOfBuffer(this.buffer, i3);
        }
        return true;
    }

    private boolean fillAt(long j2, long j3) {
        long jAvailableAt = j3 - availableAt(j2);
        if (jAvailableAt > 0) {
            RefillableState refillableState = this.refillableState;
            long j4 = (j2 - this.offset) + j3;
            refillableState.bytesRequested = j4;
            jAvailableAt = ensureCapacity(j4) ? refill(this.refillableState.bytesRequested) : 0L;
        }
        if (jAvailableAt > 0) {
            this.refillableState.state = State.FILL;
            return false;
        }
        RefillableState refillableState2 = this.refillableState;
        refillableState2.bytesRequested = 0L;
        refillableState2.state = State.READY;
        return true;
    }

    private long freeSpaceAt(long j2) {
        return this.refillableState.capacity - j2;
    }

    private static BufferConfiguration.DataHandler getDataHandler(IonBufferConfiguration ionBufferConfiguration) {
        BufferConfiguration.DataHandler dataHandler = ionBufferConfiguration.getDataHandler();
        if (dataHandler == IonBufferConfiguration.DEFAULT.getDataHandler()) {
            return null;
        }
        return dataHandler;
    }

    private static IonBufferConfiguration getFixedSizeConfigurationFor(ByteArrayInputStream byteArrayInputStream, int i2) {
        int iMax = Math.max(0, byteArrayInputStream.available());
        if (i2 > 0) {
            iMax += i2;
        }
        IonBufferConfiguration ionBufferConfiguration = IonBufferConfiguration.DEFAULT;
        return ionBufferConfiguration.getInitialBufferSize() > iMax ? FIXED_SIZE_CONFIGURATIONS[logBase2(iMax)] : ionBufferConfiguration;
    }

    private void growContainerStack() {
        Marker[] markerArr = this.containerStack;
        int length = markerArr.length * 2;
        Marker[] markerArr2 = new Marker[length];
        System.arraycopy(markerArr, 0, markerArr2, 0, markerArr.length);
        for (int length2 = this.containerStack.length; length2 < length; length2++) {
            markerArr2[length2] = new Marker(-1, -1);
        }
        this.containerStack = markerArr2;
    }

    private boolean isAwaitingMoreData() {
        if (this.isSlowMode) {
            return slowIsAwaitingMoreData();
        }
        return this.valueMarker.endIndex > this.limit;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$static$0(int i2, int i3) {
    }

    private static int logBase2(int i2) {
        return 32 - Integer.numberOfLeadingZeros(i2 == 0 ? 0 : i2 - 1);
    }

    private void moveBytesToStartOfBuffer(byte[] bArr, int i2) {
        long jAvailableAt = availableAt(i2);
        if (jAvailableAt > 0) {
            System.arraycopy(this.buffer, i2, bArr, 0, (int) jAvailableAt);
        }
        if (i2 > 0) {
            shiftIndicesLeft(i2);
        }
        this.offset = 0L;
        this.limit = jAvailableAt;
    }

    public static int nextPowerOfTwo(int i2) {
        long unsignedLong = Integer.toUnsignedLong(Integer.highestOneBit(i2));
        long j2 = i2;
        if (unsignedLong != j2) {
            j2 = unsignedLong << 1;
        }
        return (int) j2;
    }

    private void prohibitEmptyOrderedStruct_1_0(Marker marker) {
        IonTypeID ionTypeID = marker.typeId;
        if (ionTypeID.type == IonType.STRUCT && ionTypeID.lowerNibble == 1 && marker.endIndex == this.peekIndex) {
            throw new IonException("Ordered struct must not be empty.");
        }
    }

    private void pushContainer() {
        int i2 = this.containerIndex + 1;
        this.containerIndex = i2;
        if (i2 >= this.containerStack.length) {
            growContainerStack();
        }
        this.parent = this.containerStack[this.containerIndex];
    }

    private int readByteWithoutBuffering() {
        int i2;
        try {
            i2 = this.refillableState.inputStream.read();
        } catch (EOFException unused) {
            i2 = -1;
        } catch (IOException e2) {
            IonStreamUtils.throwAsIonException(e2);
            i2 = -1;
        }
        if (i2 >= 0) {
            this.refillableState.individualBytesSkippedWithoutBuffering++;
        }
        return i2;
    }

    private void readIvm() {
        long j2 = this.limit;
        long j3 = this.peekIndex;
        long j4 = 3 + j3;
        if (j2 < j4) {
            throw new IonException("Incomplete Ion version marker.");
        }
        byte[] bArr = this.buffer;
        long j5 = 1 + j3;
        this.peekIndex = j5;
        byte b2 = bArr[(int) j3];
        this.majorVersion = b2;
        long j6 = j3 + 2;
        this.peekIndex = j6;
        byte b3 = bArr[(int) j5];
        this.minorVersion = b3;
        this.peekIndex = j4;
        if ((bArr[(int) j6] & 255) != IVM_FINAL_BYTE) {
            throw new IonException("Invalid Ion version marker.");
        }
        if (b2 != 1) {
            throw new IonException(String.format("Unsupported Ion version: %d.%d", Integer.valueOf(this.majorVersion), Integer.valueOf(this.minorVersion)));
        }
        if (b3 != 0) {
            throw new IonException(String.format("Unsupported Ion version: %d.%d", Integer.valueOf(this.majorVersion), Integer.valueOf(this.minorVersion)));
        }
        this.typeIds = IonTypeID.TYPE_IDS_1_0;
        this.ivmConsumer.ivmEncountered(b2, b3);
    }

    private long refill(long j2) {
        long jAvailableAt;
        int i2 = -1;
        do {
            try {
                InputStream inputStream = this.refillableState.inputStream;
                byte[] bArr = this.buffer;
                long j3 = this.limit;
                i2 = inputStream.read(bArr, (int) j3, (int) freeSpaceAt(j3));
            } catch (EOFException unused) {
                i2 = -1;
            } catch (IOException e2) {
                IonStreamUtils.throwAsIonException(e2);
            }
            if (i2 > 0) {
                this.limit += (long) i2;
            }
            jAvailableAt = j2 - availableAt(this.offset);
            if (jAvailableAt <= 0) {
                break;
            }
        } while (i2 >= 0);
        return jAvailableAt;
    }

    private void reportConsumedData() {
        long totalOffset = (this.peekIndex - this.valuePreHeaderIndex) + getTotalOffset();
        this.dataHandler.onData((int) (totalOffset - this.lastReportedByteTotal));
        this.lastReportedByteTotal = totalOffset;
    }

    private void reset() {
        Marker marker = this.valueMarker;
        marker.typeId = null;
        marker.startIndex = -1L;
        marker.endIndex = -1L;
        this.fieldSid = -1;
        this.hasAnnotations = false;
    }

    private void resumeSlowMode() {
        this.refillableState.fillDepth = -1;
        this.isSlowMode = true;
    }

    private void seekPastDelimitedContainer_1_1() {
        throw new UnsupportedOperationException();
    }

    private void seekPastOversizedValue() {
        this.refillableState.oversizedValueHandler.onOversizedValue();
        RefillableState refillableState = this.refillableState;
        if (refillableState.state != State.TERMINATED) {
            slowSeek((this.valueMarker.endIndex - this.offset) - ((long) refillableState.individualBytesSkippedWithoutBuffering));
            RefillableState refillableState2 = this.refillableState;
            long j2 = refillableState2.totalDiscardedBytes;
            long j3 = refillableState2.individualBytesSkippedWithoutBuffering;
            refillableState2.totalDiscardedBytes = j2 + j3;
            this.peekIndex = this.offset;
            shiftContainerEnds(j3);
            setCheckpointBeforeUnannotatedTypeId();
        }
        RefillableState refillableState3 = this.refillableState;
        refillableState3.isSkippingCurrentValue = false;
        refillableState3.individualBytesSkippedWithoutBuffering = 0;
    }

    private void setCheckpoint(CheckpointLocation checkpointLocation) {
        this.checkpointLocation = checkpointLocation;
        this.checkpoint = this.peekIndex;
    }

    private void setCheckpointBeforeUnannotatedTypeId() {
        reset();
        long j2 = this.peekIndex;
        this.offset = j2;
        this.checkpointLocation = CheckpointLocation.BEFORE_UNANNOTATED_TYPE_ID;
        this.checkpoint = j2;
    }

    private void setMarker(long j2, Marker marker) {
        Marker marker2 = this.parent;
        if (marker2 != null) {
            long j3 = marker2.endIndex;
            if (j2 > j3 && j3 > -1) {
                throw new IonException("Value exceeds the length of its parent container.");
            }
        }
        marker.startIndex = this.peekIndex;
        marker.endIndex = j2;
    }

    private void shiftContainerEnds(long j2) {
        for (int i2 = this.containerIndex; i2 >= 0; i2--) {
            Marker marker = this.containerStack[i2];
            long j3 = marker.endIndex;
            if (j3 > 0) {
                marker.endIndex = j3 - j2;
            }
        }
    }

    private void shiftIndicesLeft(int i2) {
        long j2 = i2;
        this.peekIndex = Math.max(this.peekIndex - j2, 0L);
        this.valuePreHeaderIndex -= j2;
        Marker marker = this.valueMarker;
        marker.startIndex -= j2;
        marker.endIndex -= j2;
        this.checkpoint -= j2;
        Marker marker2 = this.annotationSequenceMarker;
        long j3 = marker2.startIndex;
        if (j3 > -1) {
            marker2.startIndex = j3 - j2;
            marker2.endIndex -= j2;
        }
        shiftContainerEnds(j2);
        this.refillableState.totalDiscardedBytes += j2;
    }

    private boolean slowFillDelimitedContainer_1_1() {
        throw new UnsupportedOperationException();
    }

    private IonCursor.Event slowFillValue() {
        if (this.refillableState.state != State.READY && !slowMakeBufferReady()) {
            return this.event;
        }
        CheckpointLocation checkpointLocation = this.checkpointLocation;
        if (checkpointLocation != CheckpointLocation.AFTER_SCALAR_HEADER && checkpointLocation != CheckpointLocation.AFTER_CONTAINER_HEADER) {
            throw new IllegalStateException();
        }
        this.event = IonCursor.Event.NEEDS_DATA;
        if (this.valueMarker.endIndex == -1 && slowFillDelimitedContainer_1_1()) {
            return this.event;
        }
        long j2 = this.limit;
        Marker marker = this.valueMarker;
        long j3 = marker.endIndex;
        if (j2 >= j3 || fillAt(this.peekIndex, j3 - marker.startIndex)) {
            RefillableState refillableState = this.refillableState;
            if (refillableState.isSkippingCurrentValue) {
                this.event = IonCursor.Event.NEEDS_INSTRUCTION;
            } else {
                if (this.checkpointLocation == CheckpointLocation.AFTER_CONTAINER_HEADER) {
                    refillableState.fillDepth = this.containerIndex + 1;
                }
                this.event = IonCursor.Event.VALUE_READY;
            }
        }
        return this.event;
    }

    private boolean slowFindDelimitedEnd_1_1() {
        throw new UnsupportedOperationException();
    }

    private boolean slowIsAwaitingMoreData() {
        RefillableState refillableState = this.refillableState;
        State state = refillableState.state;
        if (state != State.TERMINATED) {
            return state == State.SEEK || state == State.SEEK_DELIMITED || refillableState.bytesRequested > 1 || this.peekIndex > this.checkpoint;
        }
        return false;
    }

    private boolean slowIsDelimitedEnd_1_1() {
        throw new UnsupportedOperationException();
    }

    private boolean slowMakeBufferReady() {
        boolean zFillAt;
        int i2 = AnonymousClass1.$SwitchMap$com$amazon$ion$impl$IonCursorBinary$State[this.refillableState.state.ordinal()];
        if (i2 == 1) {
            zFillAt = !slowSeek(this.refillableState.bytesRequested);
        } else if (i2 == 2) {
            zFillAt = fillAt(this.offset, this.refillableState.bytesRequested);
        } else if (i2 == 3) {
            this.refillableState.state = State.READY;
            zFillAt = slowFindDelimitedEnd_1_1();
        } else if (i2 == 4) {
            zFillAt = slowSeekToDelimitedEnd_1_1();
        } else {
            if (i2 != 5) {
                throw new IllegalStateException();
            }
            zFillAt = false;
        }
        if (!zFillAt) {
            this.event = IonCursor.Event.NEEDS_DATA;
        }
        return zFillAt;
    }

    private void slowNextToken() {
        this.peekIndex = this.checkpoint;
        this.event = IonCursor.Event.NEEDS_DATA;
        while (true) {
            if (this.refillableState.state != State.READY && !slowMakeBufferReady()) {
                return;
            }
            if (this.parent != null && checkContainerEnd()) {
                return;
            }
            int i2 = AnonymousClass1.$SwitchMap$com$amazon$ion$impl$IonCursorBinary$CheckpointLocation[this.checkpointLocation.ordinal()];
            if (i2 == 1) {
                if (this.dataHandler != null) {
                    reportConsumedData();
                }
                this.valueTid = null;
                this.hasAnnotations = false;
                Marker marker = this.parent;
                if (marker != null && marker.typeId.type == IonType.STRUCT) {
                    if (this.minorVersion == 0) {
                        if (slowReadFieldName_1_0()) {
                            return;
                        }
                    } else if (slowReadFieldName_1_1()) {
                        return;
                    }
                }
                this.valuePreHeaderIndex = this.peekIndex;
                int iSlowReadByte = slowReadByte();
                if (iSlowReadByte < 0) {
                    return;
                }
                if (iSlowReadByte == 224 && this.parent == null) {
                    if (!fillAt(this.peekIndex, 3L)) {
                        return;
                    }
                    readIvm();
                    setCheckpointBeforeUnannotatedTypeId();
                } else {
                    if (slowReadHeader(iSlowReadByte, false, this.valueMarker)) {
                        this.valueTid = this.valueMarker.typeId;
                        return;
                    }
                    this.valueTid = this.valueMarker.typeId;
                }
            } else {
                if (i2 == 2) {
                    this.valueTid = null;
                    int iSlowReadByte2 = slowReadByte();
                    if (iSlowReadByte2 < 0) {
                        return;
                    }
                    slowReadHeader(iSlowReadByte2, true, this.valueMarker);
                    this.valueTid = this.valueMarker.typeId;
                    return;
                }
                if (i2 == 3 || i2 == 4) {
                    if (slowSkipRemainingValueBytes()) {
                        return;
                    }
                }
            }
        }
    }

    private IonCursor.Event slowNextValue() {
        RefillableState refillableState = this.refillableState;
        if (refillableState.fillDepth <= this.containerIndex) {
            return slowOverflowableNextToken();
        }
        refillableState.fillDepth = -1;
        this.peekIndex = this.valueMarker.endIndex;
        setCheckpointBeforeUnannotatedTypeId();
        slowNextToken();
        return this.event;
    }

    private IonCursor.Event slowOverflowableNextToken() {
        while (true) {
            slowNextToken();
            if (!this.refillableState.isSkippingCurrentValue) {
                return this.event;
            }
            seekPastOversizedValue();
        }
    }

    private int slowPeekByte() {
        if (this.refillableState.isSkippingCurrentValue) {
            return readByteWithoutBuffering();
        }
        byte[] bArr = this.buffer;
        long j2 = this.peekIndex;
        this.peekIndex = 1 + j2;
        return bArr[(int) j2] & 255;
    }

    private boolean slowReadAnnotationWrapperHeader_1_0(IonTypeID ionTypeID) {
        long jSlowReadVarUInt_1_0;
        if (ionTypeID.variableLength) {
            if (!fillAt(this.peekIndex, 4L)) {
                return true;
            }
            jSlowReadVarUInt_1_0 = slowReadVarUInt_1_0();
            if (jSlowReadVarUInt_1_0 < 0) {
                return true;
            }
        } else {
            if (!fillAt(this.peekIndex, 3L)) {
                return true;
            }
            jSlowReadVarUInt_1_0 = ionTypeID.length;
        }
        setMarker(this.peekIndex + jSlowReadVarUInt_1_0, this.valueMarker);
        long jSlowReadVarUInt_1_1 = slowReadVarUInt_1_0();
        if (jSlowReadVarUInt_1_1 < 0 || !fillAt(this.peekIndex, jSlowReadVarUInt_1_1) || this.refillableState.isSkippingCurrentValue) {
            return true;
        }
        Marker marker = this.annotationSequenceMarker;
        marker.typeId = ionTypeID;
        long j2 = this.peekIndex;
        marker.startIndex = j2;
        long j3 = j2 + jSlowReadVarUInt_1_1;
        marker.endIndex = j3;
        this.peekIndex = j3;
        if (j3 < this.valueMarker.endIndex) {
            return false;
        }
        throw new IonException("Annotation wrapper must wrap a value.");
    }

    private boolean slowReadAnnotationWrapperHeader_1_1(IonTypeID ionTypeID) {
        throw new UnsupportedOperationException();
    }

    private int slowReadByte() {
        if (this.refillableState.isSkippingCurrentValue) {
            return readByteWithoutBuffering();
        }
        if (fillAt(this.peekIndex, 1L)) {
            return slowPeekByte();
        }
        return -1;
    }

    private boolean slowReadFieldName_1_0() {
        if (!fillAt(this.peekIndex, 2L)) {
            return true;
        }
        int iSlowReadVarUInt_1_0 = (int) slowReadVarUInt_1_0();
        this.fieldSid = iSlowReadVarUInt_1_0;
        return iSlowReadVarUInt_1_0 < 0;
    }

    private boolean slowReadFieldName_1_1() {
        throw new UnsupportedOperationException();
    }

    private boolean slowReadHeader(int i2, boolean z2, Marker marker) {
        IonTypeID ionTypeID = this.typeIds[i2];
        if (!ionTypeID.isValid) {
            throw new IonException("Invalid type ID.");
        }
        if (ionTypeID.type == IonTypeID.ION_TYPE_ANNOTATION_WRAPPER) {
            if (z2) {
                throw new IonException("Nested annotation wrappers are invalid.");
            }
            this.hasAnnotations = true;
            if (this.minorVersion != 0 ? slowReadAnnotationWrapperHeader_1_1(ionTypeID) : slowReadAnnotationWrapperHeader_1_0(ionTypeID)) {
                return true;
            }
            setCheckpoint(CheckpointLocation.BEFORE_ANNOTATED_TYPE_ID);
        } else if (slowReadValueHeader(ionTypeID, z2, marker)) {
            if (this.refillableState.isSkippingCurrentValue) {
                marker.typeId = ionTypeID;
            }
            return true;
        }
        marker.typeId = ionTypeID;
        CheckpointLocation checkpointLocation = this.checkpointLocation;
        if (checkpointLocation == CheckpointLocation.AFTER_SCALAR_HEADER) {
            return true;
        }
        if (checkpointLocation != CheckpointLocation.AFTER_CONTAINER_HEADER) {
            return false;
        }
        if (this.minorVersion == 0) {
            prohibitEmptyOrderedStruct_1_0(marker);
        }
        return true;
    }

    private boolean slowReadValueHeader(IonTypeID ionTypeID, boolean z2, Marker marker) {
        long jSlowReadVarUInt_1_0;
        long j2;
        if (ionTypeID.isDelimited) {
            j2 = -1;
            jSlowReadVarUInt_1_0 = 0;
        } else {
            if (!ionTypeID.variableLength) {
                jSlowReadVarUInt_1_0 = ionTypeID.length;
            } else {
                if (!fillAt(this.peekIndex, 2L)) {
                    return true;
                }
                jSlowReadVarUInt_1_0 = this.minorVersion == 0 ? slowReadVarUInt_1_0() : slowReadVarUInt_1_1();
                if (jSlowReadVarUInt_1_0 < 0) {
                    return true;
                }
            }
            j2 = 0;
        }
        IonType ionType = ionTypeID.type;
        if (ionType != null && ionType.ordinal() >= LIST_TYPE_ORDINAL) {
            setCheckpoint(CheckpointLocation.AFTER_CONTAINER_HEADER);
            this.event = IonCursor.Event.START_CONTAINER;
        } else if (!ionTypeID.isNopPad) {
            setCheckpoint(CheckpointLocation.AFTER_SCALAR_HEADER);
            this.event = IonCursor.Event.START_SCALAR;
        } else {
            if (slowSeekPastNopPad(jSlowReadVarUInt_1_0, z2)) {
                return true;
            }
            jSlowReadVarUInt_1_0 = 0;
        }
        if (j2 != -1) {
            RefillableState refillableState = this.refillableState;
            j2 = refillableState.isSkippingCurrentValue ? this.peekIndex + jSlowReadVarUInt_1_0 + ((long) refillableState.individualBytesSkippedWithoutBuffering) : this.peekIndex + jSlowReadVarUInt_1_0;
            if (j2 < 0) {
                throw new IonException("Unsupported value: declared length is too long.");
            }
        }
        if (z2) {
            validateAnnotationWrapperEndIndex(j2);
        }
        setMarker(j2, marker);
        return false;
    }

    private long slowReadVarUInt_1_0() {
        int i2 = 0;
        long j2 = 0;
        while (i2 < 9) {
            int iSlowReadByte = slowReadByte();
            if (iSlowReadByte < 0) {
                return -1L;
            }
            i2++;
            j2 = (j2 << 7) | ((long) (iSlowReadByte & 127));
            if ((iSlowReadByte & 128) != 0) {
                return j2;
            }
        }
        throw new IonException("Found a VarUInt that was too large to fit in a `long`");
    }

    private long slowReadVarUInt_1_1() {
        throw new UnsupportedOperationException();
    }

    private boolean slowSeek(long j2) {
        long jAvailableAt = j2 - availableAt(this.offset);
        if (jAvailableAt <= 0) {
            this.offset += j2;
            RefillableState refillableState = this.refillableState;
            refillableState.bytesRequested = 0L;
            refillableState.state = State.READY;
            return false;
        }
        this.offset = this.limit;
        long jSkip = 0;
        do {
            try {
                jSkip = this.refillableState.inputStream.skip(jAvailableAt);
            } catch (EOFException unused) {
                jSkip = 0;
            } catch (IOException e2) {
                IonStreamUtils.throwAsIonException(e2);
            }
            this.refillableState.totalDiscardedBytes += jSkip;
            shiftContainerEnds(jSkip);
            jAvailableAt -= jSkip;
            if (jAvailableAt <= 0) {
                break;
            }
        } while (jSkip > 0);
        if (jAvailableAt <= 0) {
            RefillableState refillableState2 = this.refillableState;
            refillableState2.bytesRequested = 0L;
            refillableState2.state = State.READY;
            return false;
        }
        RefillableState refillableState3 = this.refillableState;
        refillableState3.bytesRequested = jAvailableAt;
        refillableState3.state = State.SEEK;
        return true;
    }

    private boolean slowSeekPastNopPad(long j2, boolean z2) {
        if (z2) {
            throw new IonException("Invalid annotation wrapper: NOP pad may not occur inside an annotation wrapper.");
        }
        if (slowSeek((this.peekIndex + j2) - this.offset)) {
            this.event = IonCursor.Event.NEEDS_DATA;
            return true;
        }
        this.peekIndex = this.offset;
        setCheckpointBeforeUnannotatedTypeId();
        if (this.parent == null) {
            return false;
        }
        checkContainerEnd();
        return false;
    }

    private boolean slowSeekToDelimitedEnd_1_1() {
        throw new UnsupportedOperationException();
    }

    private boolean slowSkipRemainingDelimitedContainerElements_1_1() {
        throw new UnsupportedOperationException();
    }

    private boolean slowSkipRemainingValueBytes() {
        IonTypeID ionTypeID;
        long j2 = this.valueMarker.endIndex;
        if (j2 == -1 && (ionTypeID = this.valueTid) != null && ionTypeID.isDelimited) {
            seekPastDelimitedContainer_1_1();
            if (this.event == IonCursor.Event.NEEDS_DATA) {
                return true;
            }
        } else if (this.limit >= j2) {
            this.offset = j2;
        } else if (slowSeek(j2 - this.offset)) {
            return true;
        }
        long j3 = this.offset;
        this.peekIndex = j3;
        this.valuePreHeaderIndex = j3;
        RefillableState refillableState = this.refillableState;
        if (refillableState.fillDepth > this.containerIndex) {
            refillableState.fillDepth = -1;
        }
        setCheckpointBeforeUnannotatedTypeId();
        return false;
    }

    private IonCursor.Event slowStepIntoContainer() {
        if (this.refillableState.state != State.READY && !slowMakeBufferReady()) {
            return this.event;
        }
        if (this.checkpointLocation != CheckpointLocation.AFTER_CONTAINER_HEADER) {
            throw new IllegalStateException("Must be positioned on a container to step in.");
        }
        pushContainer();
        if (this.containerIndex == this.refillableState.fillDepth) {
            this.isSlowMode = false;
        }
        Marker marker = this.parent;
        Marker marker2 = this.valueMarker;
        marker.typeId = marker2.typeId;
        marker.endIndex = this.valueTid.isDelimited ? -1L : marker2.endIndex;
        setCheckpointBeforeUnannotatedTypeId();
        this.valueTid = null;
        this.hasAnnotations = false;
        IonCursor.Event event = IonCursor.Event.NEEDS_INSTRUCTION;
        this.event = event;
        return event;
    }

    private IonCursor.Event slowStepOutOfContainer() {
        if (this.parent == null) {
            throw new IllegalStateException("Cannot step out at top level.");
        }
        if (this.refillableState.state != State.READY && !slowMakeBufferReady()) {
            return this.event;
        }
        this.event = IonCursor.Event.NEEDS_DATA;
        long j2 = this.parent.endIndex;
        if (j2 == -1) {
            if (slowSkipRemainingDelimitedContainerElements_1_1()) {
                return this.event;
            }
        } else {
            if (slowSeek(j2 - this.offset)) {
                return this.event;
            }
            this.peekIndex = this.offset;
        }
        setCheckpointBeforeUnannotatedTypeId();
        int i2 = this.containerIndex - 1;
        this.containerIndex = i2;
        if (i2 >= 0) {
            this.parent = this.containerStack[i2];
        } else {
            this.parent = null;
            this.containerIndex = -1;
        }
        IonCursor.Event event = IonCursor.Event.NEEDS_INSTRUCTION;
        this.event = event;
        this.valueTid = null;
        this.hasAnnotations = false;
        return event;
    }

    private boolean uncheckedIsDelimitedEnd_1_1() {
        throw new UnsupportedOperationException();
    }

    private boolean uncheckedNextContainedToken() {
        Marker marker = this.parent;
        long j2 = marker.endIndex;
        if (j2 == -1) {
            return uncheckedIsDelimitedEnd_1_1();
        }
        long j3 = this.peekIndex;
        if (j2 == j3) {
            this.event = IonCursor.Event.END_CONTAINER;
            return true;
        }
        if (j2 < j3) {
            throw new IonException("Contained values overflowed the parent container length.");
        }
        if (marker.typeId.type == IonType.STRUCT) {
            if (this.minorVersion == 0) {
                byte[] bArr = this.buffer;
                this.peekIndex = 1 + j3;
                byte b2 = bArr[(int) j3];
                if (b2 < 0) {
                    this.fieldSid = b2 & 127;
                } else {
                    this.fieldSid = (int) uncheckedReadVarUInt_1_0(b2);
                }
            } else {
                uncheckedReadFieldName_1_1();
            }
        }
        this.valuePreHeaderIndex = this.peekIndex;
        return false;
    }

    private boolean uncheckedNextToken() {
        int i2;
        long j2 = this.peekIndex;
        long j3 = this.valueMarker.endIndex;
        if (j2 < j3) {
            this.peekIndex = j3;
        } else {
            IonTypeID ionTypeID = this.valueTid;
            if (ionTypeID != null && ionTypeID.isDelimited) {
                seekPastDelimitedContainer_1_1();
            }
        }
        this.valueTid = null;
        if (this.dataHandler != null) {
            reportConsumedData();
        }
        if (this.peekIndex >= this.limit) {
            setCheckpointBeforeUnannotatedTypeId();
            Marker marker = this.parent;
            if (marker != null && marker.endIndex == this.peekIndex) {
                this.event = IonCursor.Event.END_CONTAINER;
            }
            return false;
        }
        reset();
        if (this.parent == null) {
            long j4 = this.peekIndex;
            this.valuePreHeaderIndex = j4;
            byte[] bArr = this.buffer;
            this.peekIndex = 1 + j4;
            i2 = bArr[(int) j4] & 255;
            if (i2 == 224) {
                readIvm();
                return true;
            }
        } else {
            if (uncheckedNextContainedToken()) {
                return false;
            }
            long j5 = this.peekIndex;
            if (j5 >= this.limit) {
                throw new IonException("Malformed data: declared length exceeds the number of bytes remaining in the container.");
            }
            byte[] bArr2 = this.buffer;
            this.peekIndex = 1 + j5;
            i2 = bArr2[(int) j5] & 255;
        }
        if (uncheckedReadHeader(i2, false, this.valueMarker)) {
            this.valueTid = this.valueMarker.typeId;
            return false;
        }
        this.valueTid = this.valueMarker.typeId;
        return true;
    }

    private boolean uncheckedReadAnnotationWrapperHeader_1_0(IonTypeID ionTypeID) {
        int i2;
        long jUncheckedReadVarUInt_1_0;
        long j2;
        if (ionTypeID.variableLength) {
            long j3 = this.peekIndex;
            if (j3 >= this.limit) {
                throw new IonException("Malformed data: declared length exceeds the number of bytes remaining in the stream.");
            }
            byte[] bArr = this.buffer;
            this.peekIndex = j3 + 1;
            byte b2 = bArr[(int) j3];
            if (b2 < 0) {
                i2 = b2 & 127;
            } else {
                jUncheckedReadVarUInt_1_0 = uncheckedReadVarUInt_1_0(b2);
            }
            j2 = jUncheckedReadVarUInt_1_0 + this.peekIndex;
            setMarker(j2, this.valueMarker);
            if (j2 <= this.limit || j2 < 0) {
                throw new IonException("Malformed data: declared length exceeds the number of bytes remaining in the stream.");
            }
            byte[] bArr2 = this.buffer;
            long j4 = this.peekIndex;
            this.peekIndex = 1 + j4;
            byte b3 = bArr2[(int) j4];
            long jUncheckedReadVarUInt_1_1 = b3 < 0 ? b3 & 127 : uncheckedReadVarUInt_1_0(b3);
            Marker marker = this.annotationSequenceMarker;
            long j5 = this.peekIndex;
            marker.startIndex = j5;
            long j6 = j5 + jUncheckedReadVarUInt_1_1;
            marker.endIndex = j6;
            this.peekIndex = j6;
            if (j6 >= j2) {
                throw new IonException("Annotation wrapper must wrap a value.");
            }
            if (j6 >= 0) {
                return false;
            }
            throw new IonException("Malformed data: declared length exceeds the number of bytes remaining in the stream.");
        }
        i2 = ionTypeID.length;
        jUncheckedReadVarUInt_1_0 = i2;
        j2 = jUncheckedReadVarUInt_1_0 + this.peekIndex;
        setMarker(j2, this.valueMarker);
        if (j2 <= this.limit) {
        }
        throw new IonException("Malformed data: declared length exceeds the number of bytes remaining in the stream.");
    }

    private boolean uncheckedReadAnnotationWrapperHeader_1_1(IonTypeID ionTypeID) {
        throw new UnsupportedOperationException();
    }

    private void uncheckedReadFieldName_1_1() {
        throw new UnsupportedOperationException();
    }

    private boolean uncheckedReadHeader(int i2, boolean z2, Marker marker) {
        IonTypeID ionTypeID = this.typeIds[i2];
        if (!ionTypeID.isValid) {
            throw new IonException("Invalid type ID.");
        }
        if (ionTypeID.type == IonTypeID.ION_TYPE_ANNOTATION_WRAPPER) {
            if (z2) {
                throw new IonException("Nested annotation wrappers are invalid.");
            }
            if (this.minorVersion != 0 ? uncheckedReadAnnotationWrapperHeader_1_1(ionTypeID) : uncheckedReadAnnotationWrapperHeader_1_0(ionTypeID)) {
                return true;
            }
            this.hasAnnotations = true;
            byte[] bArr = this.buffer;
            long j2 = this.peekIndex;
            this.peekIndex = 1 + j2;
            return uncheckedReadHeader(bArr[(int) j2] & 255, true, this.valueMarker);
        }
        long jCalculateEndIndex_1_0 = this.minorVersion == 0 ? calculateEndIndex_1_0(ionTypeID, z2) : calculateEndIndex_1_1(ionTypeID, z2);
        if (z2) {
            validateAnnotationWrapperEndIndex(jCalculateEndIndex_1_0);
        }
        setMarker(jCalculateEndIndex_1_0, marker);
        if (jCalculateEndIndex_1_0 > this.limit) {
            this.isValueIncomplete = true;
        }
        marker.typeId = ionTypeID;
        IonCursor.Event event = this.event;
        if (event != IonCursor.Event.START_CONTAINER) {
            return event == IonCursor.Event.START_SCALAR;
        }
        if (this.minorVersion == 0) {
            prohibitEmptyOrderedStruct_1_0(marker);
        }
        return true;
    }

    private long uncheckedReadVarUInt_1_0(byte b2) {
        byte b3;
        long j2 = b2 & 127;
        do {
            long j3 = this.peekIndex;
            if (j3 >= this.limit) {
                throw new IonException("Malformed data: declared length exceeds the number of bytes remaining in the stream.");
            }
            byte[] bArr = this.buffer;
            this.peekIndex = 1 + j3;
            b3 = bArr[(int) j3];
            j2 = (j2 << 7) | ((long) (b3 & 127));
        } while (b3 >= 0);
        if (j2 >= 0) {
            return j2;
        }
        throw new IonException("Found a VarUInt that was too large to fit in a `long`");
    }

    private long uncheckedReadVarUInt_1_1() {
        throw new UnsupportedOperationException();
    }

    private void uncheckedSeekPastNopPad(long j2, boolean z2) {
        if (z2) {
            throw new IonException("Invalid annotation wrapper: NOP pad may not occur inside an annotation wrapper.");
        }
        if (j2 > this.limit) {
            throw new IonException("Invalid NOP pad.");
        }
        this.peekIndex = j2;
        if (this.parent != null) {
            checkContainerEnd();
        }
    }

    private void uncheckedStepIntoContainer() {
        IonTypeID ionTypeID = this.valueTid;
        if (ionTypeID == null || ionTypeID.type.ordinal() < LIST_TYPE_ORDINAL) {
            throw new IllegalStateException("Must be positioned on a container to step in.");
        }
        pushContainer();
        Marker marker = this.parent;
        IonTypeID ionTypeID2 = this.valueTid;
        marker.typeId = ionTypeID2;
        marker.endIndex = ionTypeID2.isDelimited ? -1L : this.valueMarker.endIndex;
        this.valueTid = null;
        this.event = IonCursor.Event.NEEDS_INSTRUCTION;
        reset();
    }

    private static void validate(IonBufferConfiguration ionBufferConfiguration) {
        if (ionBufferConfiguration == null) {
            throw new IllegalArgumentException("Buffer configuration must not be null.");
        }
        if (ionBufferConfiguration.getInitialBufferSize() < 1) {
            throw new IllegalArgumentException("Initial buffer size must be at least 1.");
        }
        if (ionBufferConfiguration.getMaximumBufferSize() < ionBufferConfiguration.getInitialBufferSize()) {
            throw new IllegalArgumentException("Maximum buffer size cannot be less than the initial buffer size.");
        }
    }

    private void validateAnnotationWrapperEndIndex(long j2) {
        long j3 = this.valueMarker.endIndex;
        if (j3 >= 0 && j2 != j3) {
            throw new IonException("Annotation wrapper length does not match the length of the wrapped value.");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        InputStream inputStream;
        RefillableState refillableState = this.refillableState;
        if (refillableState != null && (inputStream = refillableState.inputStream) != null) {
            try {
                inputStream.close();
            } catch (IOException e2) {
                IonStreamUtils.throwAsIonException(e2);
            }
        }
        this.buffer = null;
        this.containerStack = null;
        this.byteBuffer = null;
        terminate();
    }

    @Override // com.amazon.ion.IonCursor
    public IonCursor.Event endStream() {
        if (this.isValueIncomplete || isAwaitingMoreData()) {
            throw new IonException("Unexpected EOF.");
        }
        return IonCursor.Event.NEEDS_DATA;
    }

    @Override // com.amazon.ion.IonCursor
    public IonCursor.Event fillValue() {
        this.event = IonCursor.Event.VALUE_READY;
        if (this.isSlowMode && this.refillableState.fillDepth <= this.containerIndex) {
            slowFillValue();
            if (this.refillableState.isSkippingCurrentValue) {
                seekPastOversizedValue();
            }
        }
        return this.event;
    }

    @Override // com.amazon.ion.IonCursor
    public IonCursor.Event getCurrentEvent() {
        return this.event;
    }

    public int getIonMajorVersion() {
        return this.majorVersion;
    }

    public int getIonMinorVersion() {
        return this.minorVersion;
    }

    public long getTotalOffset() {
        long j2 = this.valuePreHeaderIndex;
        RefillableState refillableState = this.refillableState;
        return j2 + (refillableState == null ? -this.startOffset : refillableState.totalDiscardedBytes);
    }

    public Marker getValueMarker() {
        return this.valueMarker;
    }

    public boolean hasAnnotations() {
        return this.hasAnnotations;
    }

    public boolean isByteBacked() {
        return this.refillableState == null;
    }

    @Override // com.amazon.ion.IonCursor
    public IonCursor.Event nextValue() {
        if (this.isSlowMode) {
            return slowNextValue();
        }
        this.event = IonCursor.Event.NEEDS_DATA;
        while (uncheckedNextToken()) {
        }
        return this.event;
    }

    public void registerIvmNotificationConsumer(IvmNotificationConsumer ivmNotificationConsumer) {
        this.ivmConsumer = ivmNotificationConsumer;
    }

    public void registerOversizedValueHandler(BufferConfiguration.OversizedValueHandler oversizedValueHandler) {
        RefillableState refillableState = this.refillableState;
        if (refillableState != null) {
            refillableState.oversizedValueHandler = oversizedValueHandler;
        }
    }

    public boolean skipRemainingDelimitedContainerElements_1_1() {
        throw new UnsupportedOperationException();
    }

    public void slice(long j2, long j3, String str) {
        this.peekIndex = j2;
        this.limit = j3;
        setCheckpointBeforeUnannotatedTypeId();
        this.valueMarker.endIndex = -1L;
        this.event = IonCursor.Event.NEEDS_DATA;
        this.valueTid = null;
        this.parent = null;
        this.containerIndex = -1;
        if (!SystemSymbols.ION_1_0.equals(str)) {
            throw new IonException(GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Attempted to seek using an unsupported Ion version ", str, InstructionFileId.DOT));
        }
        this.typeIds = IonTypeID.TYPE_IDS_1_0;
        this.majorVersion = 1;
        this.minorVersion = 0;
    }

    @Override // com.amazon.ion.IonCursor
    public IonCursor.Event stepIntoContainer() {
        if (this.isSlowMode) {
            int i2 = this.containerIndex;
            RefillableState refillableState = this.refillableState;
            if (i2 != refillableState.fillDepth - 1) {
                long j2 = this.valueMarker.endIndex;
                if (j2 <= -1 || j2 > this.limit) {
                    return slowStepIntoContainer();
                }
                refillableState.fillDepth = i2 + 1;
            }
            this.isSlowMode = false;
        }
        uncheckedStepIntoContainer();
        return this.event;
    }

    @Override // com.amazon.ion.IonCursor
    public IonCursor.Event stepOutOfContainer() {
        if (this.isSlowMode) {
            return slowStepOutOfContainer();
        }
        Marker marker = this.parent;
        if (marker == null) {
            throw new IllegalStateException("Cannot step out at top level.");
        }
        long j2 = marker.endIndex;
        if (j2 != -1) {
            this.peekIndex = j2;
        } else if (skipRemainingDelimitedContainerElements_1_1()) {
            return this.event;
        }
        if (!this.isSlowMode) {
            setCheckpointBeforeUnannotatedTypeId();
        }
        int i2 = this.containerIndex - 1;
        this.containerIndex = i2;
        if (i2 >= 0) {
            this.parent = this.containerStack[i2];
            RefillableState refillableState = this.refillableState;
            if (refillableState != null && i2 < refillableState.fillDepth) {
                resumeSlowMode();
            }
        } else {
            this.parent = null;
            this.containerIndex = -1;
            if (this.refillableState != null) {
                resumeSlowMode();
            }
        }
        this.valueTid = null;
        IonCursor.Event event = IonCursor.Event.NEEDS_INSTRUCTION;
        this.event = event;
        return event;
    }

    public void terminate() {
        this.refillableState = TERMINATED_STATE;
        this.isSlowMode = true;
    }
}
