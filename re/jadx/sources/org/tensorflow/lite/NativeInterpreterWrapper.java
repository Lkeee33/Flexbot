package org.tensorflow.lite;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.tensorflow.lite.annotations.UsedByReflection;
import org.tensorflow.lite.nnapi.NnApiDelegate;
import org.tensorflow.lite.nnapi.NnApiDelegateImpl;

/* JADX INFO: loaded from: classes21.dex */
class NativeInterpreterWrapper implements AutoCloseable {
    private static final int ERROR_BUFFER_SIZE = 512;
    private static final RuntimeFlavor RUNTIME_FLAVOR = RuntimeFlavor.APPLICATION;
    public final ArrayList delegates;
    public long errorHandle;

    @UsedByReflection
    private long inferenceDurationNanoseconds = -1;
    public final TensorImpl[] inputTensors;
    public long interpreterHandle;
    public boolean isMemoryAllocated;
    public ByteBuffer modelByteBuffer;
    public long modelHandle;
    public final TensorImpl[] outputTensors;
    public final ArrayList ownedDelegates;

    public NativeInterpreterWrapper(ByteBuffer byteBuffer, Interpreter.Options options) {
        Delegate delegateMaybeCreateFlexDelegate;
        this.isMemoryAllocated = false;
        ArrayList<Delegate> arrayList = new ArrayList();
        this.delegates = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.ownedDelegates = arrayList2;
        TensorFlowLite.init();
        if (byteBuffer == null || !((byteBuffer instanceof MappedByteBuffer) || (byteBuffer.isDirect() && byteBuffer.order() == ByteOrder.nativeOrder()))) {
            throw new IllegalArgumentException("Model ByteBuffer should be either a MappedByteBuffer of the model file, or a direct ByteBuffer using ByteOrder.nativeOrder() which contains bytes of model content.");
        }
        this.modelByteBuffer = byteBuffer;
        long jCreateErrorReporter = createErrorReporter(512);
        long jCreateModelWithBuffer = createModelWithBuffer(this.modelByteBuffer, jCreateErrorReporter);
        InterpreterImpl.Options options2 = options == null ? new InterpreterImpl.Options() : options;
        ArrayList arrayList3 = options2.delegates;
        this.errorHandle = jCreateErrorReporter;
        this.modelHandle = jCreateModelWithBuffer;
        ArrayList arrayList4 = new ArrayList();
        int i2 = options2.numThreads;
        Boolean bool = options2.useXNNPACK;
        long jCreateInterpreter = createInterpreter(jCreateModelWithBuffer, jCreateErrorReporter, i2, bool == null || bool.booleanValue(), arrayList4);
        this.interpreterHandle = jCreateInterpreter;
        if (hasUnresolvedFlexOp(jCreateInterpreter) && (delegateMaybeCreateFlexDelegate = maybeCreateFlexDelegate(Collections.unmodifiableList(arrayList3))) != null) {
            arrayList2.add(delegateMaybeCreateFlexDelegate);
            arrayList.add(delegateMaybeCreateFlexDelegate);
        }
        for (Delegate delegate : Collections.unmodifiableList(arrayList3)) {
            if (options2.runtime != InterpreterApi$Options.TfLiteRuntime.FROM_APPLICATION_ONLY && !(delegate instanceof NnApiDelegate)) {
                throw new IllegalArgumentException("Instantiated delegates (other than NnApiDelegate) are not allowed when using TF Lite from Google Play Services. Please use InterpreterApi.Options.addDelegateFactory() with an appropriate DelegateFactory instead.");
            }
            arrayList.add(delegate);
        }
        Iterator it = Collections.unmodifiableList(options2.delegateFactories).iterator();
        while (it.hasNext()) {
            Delegate delegateCreate = ((DelegateFactory) it.next()).create();
            arrayList2.add(delegateCreate);
            arrayList.add(delegateCreate);
        }
        new InterpreterFactoryImpl();
        for (Delegate delegate2 : arrayList) {
            if (delegate2 instanceof NnApiDelegate) {
                NnApiDelegate nnApiDelegate = (NnApiDelegate) delegate2;
                nnApiDelegate.impl = new NnApiDelegateImpl(nnApiDelegate.options);
                nnApiDelegate.initialized = true;
            }
        }
        arrayList4.ensureCapacity(arrayList.size());
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList4.add(Long.valueOf(((Delegate) it2.next()).getNativeHandle()));
        }
        if (!arrayList4.isEmpty()) {
            delete(0L, 0L, this.interpreterHandle);
            int i3 = options2.numThreads;
            Boolean bool2 = options2.useXNNPACK;
            this.interpreterHandle = createInterpreter(jCreateModelWithBuffer, jCreateErrorReporter, i3, bool2 == null || bool2.booleanValue(), arrayList4);
        }
        this.inputTensors = new TensorImpl[getInputCount(this.interpreterHandle)];
        this.outputTensors = new TensorImpl[getOutputCount(this.interpreterHandle)];
        allocateTensors(this.interpreterHandle, jCreateErrorReporter);
        this.isMemoryAllocated = true;
    }

    private static native long allocateTensors(long j2, long j3);

    private static native void allowBufferHandleOutput(long j2, boolean z2);

    private static native void allowFp16PrecisionForFp32(long j2, boolean z2);

    private static native long createCancellationFlag(long j2);

    private static native long createErrorReporter(int i2);

    private static native long createInterpreter(long j2, long j3, int i2, boolean z2, List<Long> list);

    private static native long createModel(String str, long j2);

    private static native long createModelWithBuffer(ByteBuffer byteBuffer, long j2);

    private static native void delete(long j2, long j3, long j4);

    private static native long deleteCancellationFlag(long j2);

    private static native int getExecutionPlanLength(long j2);

    private static native int getInputCount(long j2);

    private static native String[] getInputNames(long j2);

    private static native int getInputTensorIndex(long j2, int i2);

    private static native int getOutputCount(long j2);

    private static native String[] getOutputNames(long j2);

    private static native int getOutputTensorIndex(long j2, int i2);

    private static native String[] getSignatureKeys(long j2);

    private static native boolean hasUnresolvedFlexOp(long j2);

    private static Delegate maybeCreateFlexDelegate(List<Delegate> list) {
        try {
            Class<?> cls = Class.forName("org.tensorflow.lite.flex.FlexDelegate");
            Iterator<Delegate> it = list.iterator();
            while (it.hasNext()) {
                if (cls.isInstance(it.next())) {
                    return null;
                }
            }
            return (Delegate) cls.getConstructor(null).newInstance(null);
        } catch (ClassNotFoundException | IllegalAccessException | IllegalArgumentException | InstantiationException | NoSuchMethodException | SecurityException | InvocationTargetException unused) {
            return null;
        }
    }

    private static native boolean resizeInput(long j2, long j3, int i2, int[] iArr, boolean z2);

    private static native void run(long j2, long j3);

    private static native void setCancelled(long j2, long j3, boolean z2);

    @Override // java.lang.AutoCloseable
    public final void close() {
        int i2 = 0;
        while (true) {
            TensorImpl[] tensorImplArr = this.inputTensors;
            if (i2 >= tensorImplArr.length) {
                break;
            }
            TensorImpl tensorImpl = tensorImplArr[i2];
            if (tensorImpl != null) {
                tensorImpl.close();
                this.inputTensors[i2] = null;
            }
            i2++;
        }
        int i3 = 0;
        while (true) {
            TensorImpl[] tensorImplArr2 = this.outputTensors;
            if (i3 >= tensorImplArr2.length) {
                break;
            }
            TensorImpl tensorImpl2 = tensorImplArr2[i3];
            if (tensorImpl2 != null) {
                tensorImpl2.close();
                this.outputTensors[i3] = null;
            }
            i3++;
        }
        this.delegates.clear();
        ArrayList arrayList = this.ownedDelegates;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((Delegate) it.next()).close();
        }
        arrayList.clear();
        delete(this.errorHandle, this.modelHandle, this.interpreterHandle);
        deleteCancellationFlag(0L);
        this.errorHandle = 0L;
        this.modelHandle = 0L;
        this.interpreterHandle = 0L;
        this.modelByteBuffer = null;
        this.isMemoryAllocated = false;
    }

    public final TensorImpl getInputTensor(int i2) {
        if (i2 >= 0) {
            TensorImpl[] tensorImplArr = this.inputTensors;
            if (i2 < tensorImplArr.length) {
                TensorImpl tensorImpl = tensorImplArr[i2];
                if (tensorImpl != null) {
                    return tensorImpl;
                }
                long j2 = this.interpreterHandle;
                TensorImpl tensorImplFromIndex = TensorImpl.fromIndex(j2, getInputTensorIndex(j2, i2));
                tensorImplArr[i2] = tensorImplFromIndex;
                return tensorImplFromIndex;
            }
        }
        throw new IllegalArgumentException(j$a$$ExternalSyntheticOutline1.m(i2, "Invalid input Tensor index: "));
    }

    public final TensorImpl getOutputTensor(int i2) {
        if (i2 >= 0) {
            TensorImpl[] tensorImplArr = this.outputTensors;
            if (i2 < tensorImplArr.length) {
                TensorImpl tensorImpl = tensorImplArr[i2];
                if (tensorImpl != null) {
                    return tensorImpl;
                }
                long j2 = this.interpreterHandle;
                TensorImpl tensorImplFromIndex = TensorImpl.fromIndex(j2, getOutputTensorIndex(j2, i2));
                tensorImplArr[i2] = tensorImplFromIndex;
                return tensorImplFromIndex;
            }
        }
        throw new IllegalArgumentException(j$a$$ExternalSyntheticOutline1.m(i2, "Invalid output Tensor index: "));
    }

    public final String[] getSignatureKeys() {
        return getSignatureKeys(this.interpreterHandle);
    }

    public final void run(Map map, Object[] objArr) {
        boolean z2;
        this.inferenceDurationNanoseconds = -1L;
        if (objArr == null || objArr.length == 0) {
            throw new IllegalArgumentException("Input error: Inputs should not be null or empty.");
        }
        if (map == null) {
            throw new IllegalArgumentException("Input error: Outputs should not be null.");
        }
        for (int i2 = 0; i2 < objArr.length; i2++) {
            int[] inputShapeIfDifferent = getInputTensor(i2).getInputShapeIfDifferent(objArr[i2]);
            if (inputShapeIfDifferent != null && resizeInput(this.interpreterHandle, this.errorHandle, i2, inputShapeIfDifferent, false)) {
                this.isMemoryAllocated = false;
                TensorImpl tensorImpl = this.inputTensors[i2];
                if (tensorImpl != null) {
                    tensorImpl.refreshShape();
                }
            }
        }
        if (this.isMemoryAllocated) {
            z2 = false;
        } else {
            z2 = true;
            this.isMemoryAllocated = true;
            allocateTensors(this.interpreterHandle, this.errorHandle);
            for (TensorImpl tensorImpl2 : this.outputTensors) {
                if (tensorImpl2 != null) {
                    tensorImpl2.refreshShape();
                }
            }
        }
        for (int i3 = 0; i3 < objArr.length; i3++) {
            getInputTensor(i3).setTo(objArr[i3]);
        }
        long jNanoTime = System.nanoTime();
        run(this.interpreterHandle, this.errorHandle);
        long jNanoTime2 = System.nanoTime() - jNanoTime;
        if (z2) {
            for (TensorImpl tensorImpl3 : this.outputTensors) {
                if (tensorImpl3 != null) {
                    tensorImpl3.refreshShape();
                }
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            if (entry.getValue() != null) {
                getOutputTensor(((Integer) entry.getKey()).intValue()).copyTo(entry.getValue());
            }
        }
        this.inferenceDurationNanoseconds = jNanoTime2;
    }
}
