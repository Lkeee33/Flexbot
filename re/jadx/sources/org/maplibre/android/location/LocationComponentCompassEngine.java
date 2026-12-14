package org.maplibre.android.location;

import a.V$$ExternalSyntheticOutline0;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.SystemClock;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Iterator;
import org.maplibre.android.log.Logger;

/* JADX INFO: loaded from: classes21.dex */
public final class LocationComponentCompassEngine implements CompassEngine, SensorEventListener {
    private static final float ALPHA = 0.45f;
    static final int SENSOR_DELAY_MICROS = 100000;
    private static final String TAG = "Mbgl-LocationComponentCompassEngine";

    @Nullable
    public final Sensor compassSensor;
    public long compassUpdateNextTimestamp;

    @Nullable
    public final Sensor gravitySensor;
    public int lastAccuracySensorStatus;
    public float lastHeading;

    @Nullable
    public final Sensor magneticFieldSensor;
    public float[] rotationVectorValue;

    @NonNull
    public final SensorManager sensorManager;

    @NonNull
    public final WindowManager windowManager;
    public final ArrayList compassListeners = new ArrayList();

    @NonNull
    public final float[] truncatedRotationVectorValue = new float[4];

    @NonNull
    public final float[] rotationMatrix = new float[9];

    @Nullable
    public float[] gravityValues = new float[3];

    @Nullable
    public float[] magneticValues = new float[3];

    public LocationComponentCompassEngine(@NonNull WindowManager windowManager, @NonNull SensorManager sensorManager) {
        this.windowManager = windowManager;
        this.sensorManager = sensorManager;
        Sensor defaultSensor = sensorManager.getDefaultSensor(11);
        this.compassSensor = defaultSensor;
        if (defaultSensor == null) {
            Logger.d(TAG, "Rotation vector sensor not supported on device, falling back to accelerometer and magnetic field.");
            this.gravitySensor = sensorManager.getDefaultSensor(1);
            this.magneticFieldSensor = sensorManager.getDefaultSensor(2);
        }
    }

    @Override // org.maplibre.android.location.CompassEngine
    public final void addCompassListener(@NonNull CompassListener compassListener) {
        ArrayList arrayList = this.compassListeners;
        if (arrayList.isEmpty()) {
            SensorManager sensorManager = this.sensorManager;
            Sensor sensor = this.compassSensor;
            if (sensor != null) {
                sensorManager.registerListener(this, sensor, 100000);
            } else {
                sensorManager.registerListener(this, this.gravitySensor, 100000);
                sensorManager.registerListener(this, this.magneticFieldSensor, 100000);
            }
        }
        arrayList.add(compassListener);
    }

    @Override // org.maplibre.android.location.CompassEngine
    public final float getLastHeading() {
        return this.lastHeading;
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i2) {
        if (this.lastAccuracySensorStatus != i2) {
            Iterator it = this.compassListeners.iterator();
            while (it.hasNext()) {
                ((CompassListener) it.next()).getClass();
            }
            this.lastAccuracySensorStatus = i2;
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(@NonNull SensorEvent sensorEvent) {
        if (this.lastAccuracySensorStatus == 0) {
            Logger.d(TAG, "Compass sensor is unreliable, device calibration is needed.");
        }
        int type = sensorEvent.sensor.getType();
        float[] fArr = this.truncatedRotationVectorValue;
        int i2 = 0;
        if (type == 11) {
            float[] fArr2 = sensorEvent.values;
            if (fArr2.length > 4) {
                System.arraycopy(fArr2, 0, fArr, 0, 4);
            } else {
                fArr = fArr2;
            }
            this.rotationVectorValue = fArr;
            updateOrientation();
            return;
        }
        if (sensorEvent.sensor.getType() == 1) {
            float[] fArr3 = sensorEvent.values;
            if (fArr3.length > 4) {
                System.arraycopy(fArr3, 0, fArr, 0, 4);
            } else {
                fArr = fArr3;
            }
            float[] fArr4 = this.gravityValues;
            if (fArr4 != null) {
                while (i2 < fArr.length) {
                    float f2 = fArr4[i2];
                    fArr4[i2] = V$$ExternalSyntheticOutline0.m(fArr[i2], f2, 0.45f, f2);
                    i2++;
                }
                fArr = fArr4;
            }
            this.gravityValues = fArr;
            updateOrientation();
            return;
        }
        if (sensorEvent.sensor.getType() == 2) {
            float[] fArr5 = sensorEvent.values;
            if (fArr5.length > 4) {
                System.arraycopy(fArr5, 0, fArr, 0, 4);
            } else {
                fArr = fArr5;
            }
            float[] fArr6 = this.magneticValues;
            if (fArr6 != null) {
                while (i2 < fArr.length) {
                    float f3 = fArr6[i2];
                    fArr6[i2] = V$$ExternalSyntheticOutline0.m(fArr[i2], f3, 0.45f, f3);
                    i2++;
                }
                fArr = fArr6;
            }
            this.magneticValues = fArr;
            updateOrientation();
        }
    }

    @Override // org.maplibre.android.location.CompassEngine
    public final void removeCompassListener(@NonNull CompassListener compassListener) {
        ArrayList arrayList = this.compassListeners;
        arrayList.remove(compassListener);
        if (arrayList.isEmpty()) {
            SensorManager sensorManager = this.sensorManager;
            Sensor sensor = this.compassSensor;
            if (sensor != null) {
                sensorManager.unregisterListener(this, sensor);
            } else {
                sensorManager.unregisterListener(this, this.gravitySensor);
                sensorManager.unregisterListener(this, this.magneticFieldSensor);
            }
        }
    }

    public final void updateOrientation() {
        int i2;
        int i3;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime < this.compassUpdateNextTimestamp) {
            return;
        }
        float[] fArr = this.rotationVectorValue;
        float[] fArr2 = this.rotationMatrix;
        if (fArr != null) {
            SensorManager.getRotationMatrixFromVector(fArr2, fArr);
        } else {
            SensorManager.getRotationMatrix(fArr2, null, this.gravityValues, this.magneticValues);
        }
        WindowManager windowManager = this.windowManager;
        int rotation = windowManager.getDefaultDisplay().getRotation();
        int i4 = 130;
        int i5 = 129;
        if (rotation == 1) {
            i2 = 129;
            i3 = 2;
        } else if (rotation == 2) {
            i2 = 130;
            i3 = 129;
        } else if (rotation != 3) {
            i2 = 2;
            i3 = 1;
        } else {
            i3 = 130;
            i2 = 1;
        }
        float[] fArr3 = new float[9];
        SensorManager.remapCoordinateSystem(fArr2, i3, i2, fArr3);
        float[] fArr4 = new float[3];
        SensorManager.getOrientation(fArr3, fArr4);
        double d2 = fArr4[1];
        if (d2 < -0.7853981633974483d) {
            int rotation2 = windowManager.getDefaultDisplay().getRotation();
            if (rotation2 == 1) {
                i4 = 3;
            } else if (rotation2 == 2) {
                i4 = 129;
                i5 = 131;
            } else if (rotation2 != 3) {
                i5 = 3;
                i4 = 1;
            } else {
                i5 = 1;
                i4 = 131;
            }
        } else if (d2 > 0.7853981633974483d) {
            int rotation3 = windowManager.getDefaultDisplay().getRotation();
            if (rotation3 == 1) {
                i4 = 131;
            } else if (rotation3 == 2) {
                i4 = 129;
                i5 = 3;
            } else if (rotation3 != 3) {
                i4 = 1;
                i5 = 131;
            } else {
                i4 = 3;
                i5 = 1;
            }
        } else if (Math.abs(fArr4[2]) > 1.5707963267948966d) {
            int rotation4 = windowManager.getDefaultDisplay().getRotation();
            if (rotation4 != 1) {
                if (rotation4 == 2) {
                    i4 = 129;
                    i5 = 2;
                } else if (rotation4 != 3) {
                    i5 = 130;
                    i4 = 1;
                } else {
                    i4 = 2;
                    i5 = 1;
                }
            }
        } else {
            i4 = i3;
            i5 = i2;
        }
        SensorManager.remapCoordinateSystem(fArr2, i4, i5, fArr3);
        SensorManager.getOrientation(fArr3, fArr4);
        float degrees = (float) Math.toDegrees(fArr4[0]);
        Iterator it = this.compassListeners.iterator();
        while (it.hasNext()) {
            ((CompassListener) it.next()).onCompassChanged(degrees);
        }
        this.lastHeading = degrees;
        this.compassUpdateNextTimestamp = jElapsedRealtime + 500;
    }
}
