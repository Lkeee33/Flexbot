package com.amazon.rabbitkirchhoff.consumers.rapidclassification.preprocessor;

import com.amazon.kirchhoff.core.LightData;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RAPIDLightPreprocessor.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbitkirchhoff/consumers/rapidclassification/preprocessor/RAPIDLightPreprocessor;", "", "<init>", "()V", "internalState", "Lcom/amazon/rabbitkirchhoff/consumers/rapidclassification/preprocessor/RAPIDLightPreprocessorState;", "lock", "Ljava/util/concurrent/locks/ReentrantLock;", "mlInferenceState", "mlInferenceBuffer", "Ljava/nio/ByteBuffer;", "addReading", "", "data", "Lcom/amazon/kirchhoff/core/LightData;", "getModelInput", "epochSecond", "", "Companion", "LastMileOnboardSensorML-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RAPIDLightPreprocessor {
    public static final int LIGHT_CHANGE_10S = 3;
    public static final int LIGHT_CHANGE_3S = 2;
    public static final int LIGHT_DERIVATIVE = 1;
    public static final int LIGHT_LOG = 0;
    public static final int LIGHT_STD_5S = 4;
    public static final int LIGHT_TREND_5S = 5;
    public static final int LIGHT_TREND_STRENGTH = 6;
    public static final int LUX_RAW = 7;
    private static final int NUM_FEATURES = 8;
    private static final long US_PER_SECOND = 1000000;
    private static final int WINDOW = 270;
    private final ByteBuffer mlInferenceBuffer;
    private final RAPIDLightPreprocessorState internalState = new RAPIDLightPreprocessorState();
    private final ReentrantLock lock = new ReentrantLock();
    private final RAPIDLightPreprocessorState mlInferenceState = new RAPIDLightPreprocessorState();

    public RAPIDLightPreprocessor() {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(8640);
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        Intrinsics.checkNotNullExpressionValue(byteBufferAllocateDirect, "apply(...)");
        this.mlInferenceBuffer = byteBufferAllocateDirect;
    }

    public final void addReading(LightData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            long timestamp = data.getTimestamp() / 1000000;
            if (timestamp > this.internalState.getCurrentSecond()) {
                this.internalState.advanceToTimestamp(timestamp);
            }
            this.internalState.addReading(data);
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final ByteBuffer getModelInput(long epochSecond) {
        this.mlInferenceBuffer.clear();
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            this.mlInferenceState.copyFrom(this.internalState);
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
            if (this.mlInferenceState.isEmpty()) {
                for (int i2 = 0; i2 < 2160; i2++) {
                    this.mlInferenceBuffer.putFloat(0.0f);
                }
                this.mlInferenceBuffer.rewind();
                return this.mlInferenceBuffer;
            }
            this.mlInferenceState.advanceToTimestamp(epochSecond);
            for (int i3 = 0; i3 < 270; i3++) {
                float[] featuresAtTimestamp = this.mlInferenceState.getFeaturesAtTimestamp((epochSecond - ((long) 270)) + ((long) i3));
                if (featuresAtTimestamp != null) {
                    for (int i4 = 0; i4 < 8; i4++) {
                        this.mlInferenceBuffer.putFloat(featuresAtTimestamp[i4]);
                    }
                } else {
                    for (int i5 = 0; i5 < 8; i5++) {
                        this.mlInferenceBuffer.putFloat(0.0f);
                    }
                }
            }
            this.mlInferenceBuffer.rewind();
            return this.mlInferenceBuffer;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
