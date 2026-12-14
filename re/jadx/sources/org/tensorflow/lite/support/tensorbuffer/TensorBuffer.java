package org.tensorflow.lite.support.tensorbuffer;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import org.tensorflow.lite.DataType;
import org.tensorflow.lite.support.common.internal.SupportPreconditions;

/* JADX INFO: loaded from: classes21.dex */
public abstract class TensorBuffer {
    public ByteBuffer buffer;
    public int flatSize = -1;
    public final boolean isDynamic = true;
    public int[] shape;

    /* JADX INFO: renamed from: org.tensorflow.lite.support.tensorbuffer.TensorBuffer$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$tensorflow$lite$DataType;

        static {
            int[] iArr = new int[DataType.values().length];
            $SwitchMap$org$tensorflow$lite$DataType = iArr;
            try {
                iArr[DataType.FLOAT32.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$tensorflow$lite$DataType[DataType.UINT8.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public TensorBuffer() {
        allocateMemory(new int[]{0});
    }

    public TensorBuffer(int[] iArr) {
        allocateMemory(iArr);
    }

    public static int computeFlatSize(int[] iArr) {
        SupportPreconditions.checkNotNull(iArr, "Shape cannot be null.");
        int i2 = 1;
        for (int i3 : iArr) {
            i2 *= i3;
        }
        return i2;
    }

    public static TensorBuffer createDynamic(DataType dataType) {
        int i2 = AnonymousClass1.$SwitchMap$org$tensorflow$lite$DataType[dataType.ordinal()];
        if (i2 == 1) {
            return new TensorBufferFloat();
        }
        if (i2 == 2) {
            return new TensorBufferUint8();
        }
        throw new AssertionError("TensorBuffer does not support data type: " + dataType);
    }

    public static TensorBuffer createFixedSize(int[] iArr, DataType dataType) {
        int i2 = AnonymousClass1.$SwitchMap$org$tensorflow$lite$DataType[dataType.ordinal()];
        if (i2 == 1) {
            return new TensorBufferFloat(iArr);
        }
        if (i2 == 2) {
            return new TensorBufferUint8(iArr);
        }
        throw new AssertionError("TensorBuffer does not support data type: " + dataType);
    }

    public static TensorBuffer createFrom(TensorBuffer tensorBuffer, DataType dataType) {
        SupportPreconditions.checkNotNull(tensorBuffer, "Cannot create a buffer from null");
        TensorBuffer tensorBufferCreateDynamic = tensorBuffer.isDynamic ? createDynamic(dataType) : createFixedSize(tensorBuffer.shape, dataType);
        DataType dataType2 = tensorBuffer.getDataType();
        DataType dataType3 = DataType.FLOAT32;
        if (dataType2 == dataType3 && dataType == dataType3) {
            tensorBufferCreateDynamic.loadArray(tensorBuffer.getFloatArray(), tensorBuffer.shape);
            return tensorBufferCreateDynamic;
        }
        tensorBufferCreateDynamic.loadArray(tensorBuffer.getIntArray(), tensorBuffer.shape);
        return tensorBufferCreateDynamic;
    }

    private static boolean isShapeValid(int[] iArr) {
        if (iArr.length == 0) {
            return true;
        }
        for (int i2 : iArr) {
            if (i2 < 0) {
                return false;
            }
        }
        return true;
    }

    public final void allocateMemory(int[] iArr) {
        SupportPreconditions.checkNotNull(iArr, "TensorBuffer shape cannot be null.");
        SupportPreconditions.checkArgument(isShapeValid(iArr), "Values in TensorBuffer shape should be non-negative.");
        int iComputeFlatSize = computeFlatSize(iArr);
        this.shape = (int[]) iArr.clone();
        if (this.flatSize == iComputeFlatSize) {
            return;
        }
        this.flatSize = iComputeFlatSize;
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(getTypeSize() * iComputeFlatSize);
        this.buffer = byteBufferAllocateDirect;
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
    }

    public final void assertShapeIsCorrect() {
        SupportPreconditions.checkState(this.buffer.limit() == getTypeSize() * computeFlatSize(this.shape), String.format("The size of underlying ByteBuffer (%d) and the shape (%s) do not match. The ByteBuffer may have been changed.", Integer.valueOf(this.buffer.limit()), Arrays.toString(this.shape)));
    }

    public final synchronized void copyByteBufferIfReadOnly() {
        if (this.buffer.isReadOnly()) {
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(this.buffer.capacity());
            byteBufferAllocateDirect.order(this.buffer.order());
            byteBufferAllocateDirect.put(this.buffer);
            byteBufferAllocateDirect.rewind();
            this.buffer = byteBufferAllocateDirect;
        }
    }

    public abstract DataType getDataType();

    public abstract float[] getFloatArray();

    public abstract float getFloatValue(int i2);

    public abstract int[] getIntArray();

    public final int[] getShape() {
        assertShapeIsCorrect();
        int[] iArr = this.shape;
        return Arrays.copyOf(iArr, iArr.length);
    }

    public abstract int getTypeSize();

    public abstract void loadArray(float[] fArr, int[] iArr);

    public abstract void loadArray(int[] iArr, int[] iArr2);

    public final void loadBuffer(int[] iArr, ByteBuffer byteBuffer) {
        SupportPreconditions.checkNotNull(byteBuffer, "Byte buffer cannot be null.");
        SupportPreconditions.checkArgument(isShapeValid(iArr), "Values in TensorBuffer shape should be non-negative.");
        int iComputeFlatSize = computeFlatSize(iArr);
        SupportPreconditions.checkArgument(byteBuffer.limit() == getTypeSize() * iComputeFlatSize, "The size of byte buffer and the shape do not match. Expected: " + (getTypeSize() * iComputeFlatSize) + " Actual: " + byteBuffer.limit());
        if (!this.isDynamic) {
            SupportPreconditions.checkArgument(Arrays.equals(iArr, this.shape));
        }
        this.shape = (int[]) iArr.clone();
        this.flatSize = iComputeFlatSize;
        byteBuffer.rewind();
        this.buffer = byteBuffer;
    }

    public final void resize(int[] iArr) {
        if (this.isDynamic) {
            allocateMemory(iArr);
        } else {
            SupportPreconditions.checkArgument(Arrays.equals(iArr, this.shape));
            this.shape = (int[]) iArr.clone();
        }
    }
}
