package com.scandit.datacapture.core.imu;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorManager;
import com.scandit.datacapture.core.capture.DataCaptureContext;
import com.scandit.datacapture.core.capture.c;
import com.scandit.datacapture.core.internal.sdk.AppAndroidEnvironment;
import com.scandit.datacapture.core.internal.sdk.capture.NativeDataCaptureContext;
import com.scandit.datacapture.core.internal.sdk.capture.NativeImuDataRotationVectorAndroid;
import com.scandit.datacapture.core.internal.sdk.capture.NativeInertialMeasurementType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class ImuDataCollector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f5882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SensorManager f5883b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f5884c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f5885d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.ArrayList] */
    public ImuDataCollector(c listener) {
        ?? EmptyList;
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f5882a = listener;
        AppAndroidEnvironment.INSTANCE.getClass();
        SensorManager sensorManager = (SensorManager) AppAndroidEnvironment.getApplicationContext().getSystemService(SensorManager.class);
        this.f5883b = sensorManager;
        if (sensorManager != null) {
            List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(1, 4, 9, 15);
            EmptyList = new ArrayList();
            Iterator it = listMutableListOf.iterator();
            while (it.hasNext()) {
                Sensor defaultSensor = sensorManager.getDefaultSensor(((Number) it.next()).intValue());
                if (defaultSensor != null) {
                    EmptyList.add(defaultSensor);
                }
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        this.f5884c = EmptyList;
        this.f5885d = new a(this);
    }

    public static final void access$onSensorEvent(ImuDataCollector imuDataCollector, SensorEvent sensorEvent) {
        NativeDataCaptureContext nativeDataCaptureContext;
        imuDataCollector.getClass();
        c cVar = imuDataCollector.f5882a;
        long j2 = sensorEvent.timestamp;
        int type = sensorEvent.sensor.getType();
        int i2 = 0;
        if (type == 1) {
            NativeInertialMeasurementType nativeInertialMeasurementType = NativeInertialMeasurementType.ACCELEROMETER;
            float[] fArr = new float[3];
            for (int i3 = 0; i3 < 3; i3++) {
                fArr[i3] = sensorEvent.values[i3];
            }
            Intrinsics.checkNotNullParameter(fArr, "<this>");
            float[] fArr2 = new float[3];
            while (i2 < 3) {
                fArr2[i2] = fArr[i2] / (-9.81f);
                i2++;
            }
            cVar.onMeasurement(new ImuMeasurement(nativeInertialMeasurementType, fArr2, j2));
            return;
        }
        if (type == 4) {
            NativeInertialMeasurementType nativeInertialMeasurementType2 = NativeInertialMeasurementType.GYROSCOPE;
            float[] fArr3 = new float[3];
            while (i2 < 3) {
                fArr3[i2] = sensorEvent.values[i2];
                i2++;
            }
            cVar.onMeasurement(new ImuMeasurement(nativeInertialMeasurementType2, fArr3, j2));
            return;
        }
        if (type != 9) {
            if (type != 15) {
                return;
            }
            float[] fArr4 = sensorEvent.values;
            float[] value = {fArr4[3], fArr4[0], fArr4[1], fArr4[2]};
            Intrinsics.checkNotNullParameter(value, "value");
            ImuRotationMeasurement measurement = new ImuRotationMeasurement();
            Intrinsics.checkNotNullParameter(measurement, "measurement");
            DataCaptureContext dataCaptureContext = (DataCaptureContext) cVar.f5842a.get();
            if (dataCaptureContext == null || (nativeDataCaptureContext = dataCaptureContext.f5820a.f5836a) == null) {
                return;
            }
            nativeDataCaptureContext.addRotationVectorAsyncAndroid(new NativeImuDataRotationVectorAndroid(value[0], value[1], value[2], value[3], j2));
            return;
        }
        NativeInertialMeasurementType nativeInertialMeasurementType3 = NativeInertialMeasurementType.GRAVITY;
        float[] fArr5 = new float[3];
        for (int i4 = 0; i4 < 3; i4++) {
            fArr5[i4] = sensorEvent.values[i4];
        }
        Intrinsics.checkNotNullParameter(fArr5, "<this>");
        float[] fArr6 = new float[3];
        while (i2 < 3) {
            fArr6[i2] = fArr5[i2] / (-9.81f);
            i2++;
        }
        cVar.onMeasurement(new ImuMeasurement(nativeInertialMeasurementType3, fArr6, j2));
    }
}
