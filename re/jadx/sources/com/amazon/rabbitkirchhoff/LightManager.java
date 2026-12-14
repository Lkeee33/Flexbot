package com.amazon.rabbitkirchhoff;

import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.HandlerThread;
import com.amazon.majixplatform.log.MLog;
import com.amazon.rabbitkirchhoff.adapters.LightDataInputDelegate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LightManager.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\b\u0010\u0011\u001a\u00020\rH\u0002J\b\u0010\u0012\u001a\u00020\rH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbitkirchhoff/LightManager;", "", "sensorManager", "Landroid/hardware/SensorManager;", "<init>", "(Landroid/hardware/SensorManager;)V", "lightSensor", "Landroid/hardware/Sensor;", "handlerThread", "Landroid/os/HandlerThread;", "sensorHandler", "Landroid/os/Handler;", "addLightListener", "", "lightDelegate", "Lcom/amazon/rabbitkirchhoff/adapters/LightDataInputDelegate;", "removeLightListener", "startHandlerThread", "stopHandlerThread", "Companion", "LastMileOnboardSensorML-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LightManager {
    private static final String LIGHT_SENSOR_THREAD = "LightSensorThread";
    public static final String LOG_TAG = "LightManager";
    public static final int SENSOR_FREQUENCY_MICROSECONDS = 500000;
    private HandlerThread handlerThread;
    private final Sensor lightSensor;
    private Handler sensorHandler;
    private final SensorManager sensorManager;

    public LightManager(SensorManager sensorManager) {
        Intrinsics.checkNotNullParameter(sensorManager, "sensorManager");
        this.sensorManager = sensorManager;
        this.lightSensor = sensorManager.getDefaultSensor(5);
    }

    private final void startHandlerThread() {
        if (this.handlerThread == null) {
            HandlerThread handlerThread = new HandlerThread(LIGHT_SENSOR_THREAD);
            handlerThread.start();
            this.sensorHandler = new Handler(handlerThread.getLooper());
            this.handlerThread = handlerThread;
            MLog.i$default(MLog.INSTANCE, LOG_TAG, "Started light sensor thread", null, null, 12, null);
        }
    }

    private final void stopHandlerThread() {
        HandlerThread handlerThread = this.handlerThread;
        if (handlerThread != null) {
            handlerThread.quitSafely();
        }
        this.handlerThread = null;
        this.sensorHandler = null;
        MLog.i$default(MLog.INSTANCE, LOG_TAG, "Stopped light sensor thread", null, null, 12, null);
    }

    public final void addLightListener(LightDataInputDelegate lightDelegate) {
        Intrinsics.checkNotNullParameter(lightDelegate, "lightDelegate");
        if (this.lightSensor == null) {
            MLog.i$default(MLog.INSTANCE, LOG_TAG, "Light sensor is not available on this device", null, null, 12, null);
            return;
        }
        MLog.i$default(MLog.INSTANCE, LOG_TAG, "Registering light sensor listener", null, null, 12, null);
        startHandlerThread();
        this.sensorManager.registerListener(lightDelegate, this.lightSensor, SENSOR_FREQUENCY_MICROSECONDS, this.sensorHandler);
    }

    public final void removeLightListener(LightDataInputDelegate lightDelegate) {
        Intrinsics.checkNotNullParameter(lightDelegate, "lightDelegate");
        this.sensorManager.unregisterListener(lightDelegate);
        stopHandlerThread();
    }
}
