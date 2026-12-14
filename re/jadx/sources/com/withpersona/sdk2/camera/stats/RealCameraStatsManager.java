package com.withpersona.sdk2.camera.stats;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RealCameraStatsManager.kt */
/* JADX INFO: loaded from: classes19.dex */
@Singleton
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/withpersona/sdk2/camera/stats/RealCameraStatsManager;", "Lcom/withpersona/sdk2/camera/stats/CameraStatsManager;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "camera_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RealCameraStatsManager implements CameraStatsManager {
    public double averageRotationPerMeasurement;
    public boolean isEventListenerRegistered;
    public long measurementsTaken;
    public final Sensor sensor;
    public final RealCameraStatsManager$sensorEventListener$1 sensorEventListener;
    public final SensorManager sensorManager;

    /* JADX WARN: Type inference failed for: r2v4, types: [com.withpersona.sdk2.camera.stats.RealCameraStatsManager$sensorEventListener$1] */
    @Inject
    public RealCameraStatsManager(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("sensor");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.SensorManager");
        SensorManager sensorManager = (SensorManager) systemService;
        this.sensorManager = sensorManager;
        this.sensor = sensorManager.getDefaultSensor(4);
        this.sensorEventListener = new SensorEventListener() { // from class: com.withpersona.sdk2.camera.stats.RealCameraStatsManager$sensorEventListener$1
            @Override // android.hardware.SensorEventListener
            public final void onAccuracyChanged(Sensor sensor, int i2) {
            }

            @Override // android.hardware.SensorEventListener
            public final void onSensorChanged(SensorEvent sensorEvent) {
                float[] fArr;
                if (sensorEvent == null || (fArr = sensorEvent.values) == null || fArr.length < 3) {
                    return;
                }
                float f2 = fArr[0];
                double dAbs = ((double) (Math.abs(fArr[2]) + (Math.abs(fArr[1]) + Math.abs(f2)))) / 3.0d;
                RealCameraStatsManager realCameraStatsManager = this.this$0;
                realCameraStatsManager.averageRotationPerMeasurement = ((realCameraStatsManager.averageRotationPerMeasurement * realCameraStatsManager.measurementsTaken) + dAbs) / (realCameraStatsManager.measurementsTaken + 1);
                realCameraStatsManager.measurementsTaken++;
            }
        };
    }

    @Override // com.withpersona.sdk2.camera.stats.CameraStatsManager
    public final CameraStatsManager.CameraStats getCameraStats() {
        long j2 = this.measurementsTaken;
        return new CameraStatsManager.CameraStats(j2 == 0 ? 0.0d : this.averageRotationPerMeasurement / j2);
    }

    @Override // com.withpersona.sdk2.camera.stats.CameraStatsManager
    public final void resetStats() {
        this.measurementsTaken = 0L;
        this.averageRotationPerMeasurement = 0.0d;
    }

    @Override // com.withpersona.sdk2.camera.stats.CameraStatsManager
    public final void startRecordingState() {
        if (this.isEventListenerRegistered) {
            return;
        }
        this.isEventListenerRegistered = true;
        this.measurementsTaken = 0L;
        this.averageRotationPerMeasurement = 0.0d;
        Sensor sensor = this.sensor;
        if (sensor != null) {
            this.sensorManager.registerListener(this.sensorEventListener, sensor, 100000);
        }
    }

    @Override // com.withpersona.sdk2.camera.stats.CameraStatsManager
    public final void stopRecordingState() {
        this.isEventListenerRegistered = false;
        this.sensorManager.unregisterListener(this.sensorEventListener);
    }
}
