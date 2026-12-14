package com.amazon.rabbitkirchhoff.consumers.rapidclassification.preprocessor;

import com.amazon.kirchhoff.core.CartesianVector3;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RAPIDImuPreprocessor.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\b\u0000\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u0019R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbitkirchhoff/consumers/rapidclassification/preprocessor/RAPIDImuPreprocessor;", "", "<init>", "()V", "accelerometer", "Lcom/amazon/rabbitkirchhoff/consumers/rapidclassification/preprocessor/RAPIDImuChannelPreprocessor;", "linearAccel", "gyroscope", "magnetometer", "channels", "", "[Lcom/amazon/rabbitkirchhoff/consumers/rapidclassification/preprocessor/RAPIDImuChannelPreprocessor;", "lock", "Ljava/util/concurrent/locks/ReentrantLock;", "mlInferenceBuffer", "Ljava/nio/ByteBuffer;", "addAccelerometer", "", "data", "Lcom/amazon/kirchhoff/core/CartesianVector3;", "addLinearAcceleration", "addGyroscope", "addMagnetometer", "getModelInput", "epochSec", "", "Companion", "LastMileOnboardSensorML-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RAPIDImuPreprocessor {
    public static final float EARTH_GRAVITY = 9.80665f;
    public static final int IMU_SAMPLING_RATE_HZ = 20;
    private static final float MAGNETOMETER_CLIP_VALUE = 500.0f;
    private static final int NUM_FEATURES = 12;
    private static final long SLOT_DURATION_US = 50000;
    private static final int TOTAL_SLOTS = 5400;
    private static final int WINDOW = 270;
    private final RAPIDImuChannelPreprocessor accelerometer;
    private final RAPIDImuChannelPreprocessor[] channels;
    private final RAPIDImuChannelPreprocessor gyroscope;
    private final RAPIDImuChannelPreprocessor linearAccel;
    private final ReentrantLock lock;
    private final RAPIDImuChannelPreprocessor magnetometer;
    private final ByteBuffer mlInferenceBuffer;

    public RAPIDImuPreprocessor() {
        RAPIDImuChannelPreprocessor rAPIDImuChannelPreprocessor = new RAPIDImuChannelPreprocessor(20, 9.80665f, null, 4, null);
        this.accelerometer = rAPIDImuChannelPreprocessor;
        RAPIDImuChannelPreprocessor rAPIDImuChannelPreprocessor2 = new RAPIDImuChannelPreprocessor(20, 9.80665f, null, 4, null);
        this.linearAccel = rAPIDImuChannelPreprocessor2;
        RAPIDImuChannelPreprocessor rAPIDImuChannelPreprocessor3 = new RAPIDImuChannelPreprocessor(20, 0.0f, null, 6, null);
        this.gyroscope = rAPIDImuChannelPreprocessor3;
        RAPIDImuChannelPreprocessor rAPIDImuChannelPreprocessor4 = new RAPIDImuChannelPreprocessor(20, 0.0f, Float.valueOf(MAGNETOMETER_CLIP_VALUE), 2, null);
        this.magnetometer = rAPIDImuChannelPreprocessor4;
        this.channels = new RAPIDImuChannelPreprocessor[]{rAPIDImuChannelPreprocessor, rAPIDImuChannelPreprocessor2, rAPIDImuChannelPreprocessor3, rAPIDImuChannelPreprocessor4};
        this.lock = new ReentrantLock();
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(259200);
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        Intrinsics.checkNotNullExpressionValue(byteBufferAllocateDirect, "apply(...)");
        this.mlInferenceBuffer = byteBufferAllocateDirect;
    }

    public final void addAccelerometer(CartesianVector3 data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            this.accelerometer.addSample(data);
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void addGyroscope(CartesianVector3 data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            this.gyroscope.addSample(data);
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void addLinearAcceleration(CartesianVector3 data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            this.linearAccel.addSample(data);
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void addMagnetometer(CartesianVector3 data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            this.magnetometer.addSample(data);
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final ByteBuffer getModelInput(long epochSec) {
        FloatBuffer floatBufferAsFloatBuffer = this.mlInferenceBuffer.asFloatBuffer();
        floatBufferAsFloatBuffer.clear();
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        long j2 = (epochSec - ((long) 270)) * 1000000;
        for (int i2 = 0; i2 < TOTAL_SLOTS; i2++) {
            long j3 = (((long) i2) * 50000) + j2;
            try {
                for (RAPIDImuChannelPreprocessor rAPIDImuChannelPreprocessor : this.channels) {
                    floatBufferAsFloatBuffer.put(rAPIDImuChannelPreprocessor.getSlot(j3));
                }
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
        Unit unit = Unit.INSTANCE;
        reentrantLock.unlock();
        this.mlInferenceBuffer.rewind();
        return this.mlInferenceBuffer;
    }
}
