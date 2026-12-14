package com.amazon.rabbitkirchhoff.adapters;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import com.amazon.kirchhoff.core.LightData;
import com.amazon.rabbitkirchhoff.inputs.LightDataInput;
import com.amazon.rabbitkirchhoff.utils.DataCollectionUtils;
import kotlin.Metadata;

/* JADX INFO: compiled from: InputAdapters.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u001a\u0010\u000e\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbitkirchhoff/adapters/LightDataInputDelegate;", "Landroid/hardware/SensorEventListener;", "<init>", "()V", "lightInput", "Lcom/amazon/rabbitkirchhoff/inputs/LightDataInput;", "getLightInput", "()Lcom/amazon/rabbitkirchhoff/inputs/LightDataInput;", "setLightInput", "(Lcom/amazon/rabbitkirchhoff/inputs/LightDataInput;)V", "onSensorChanged", "", "event", "Landroid/hardware/SensorEvent;", "onAccuracyChanged", "sensor", "Landroid/hardware/Sensor;", "accuracy", "", "LastMileOnboardSensorML-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LightDataInputDelegate implements SensorEventListener {
    private LightDataInput lightInput;

    public final LightDataInput getLightInput() {
        return this.lightInput;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent event) {
        Sensor sensor;
        LightDataInput lightDataInput;
        if (event == null || (sensor = event.sensor) == null || sensor.getType() != 5) {
            return;
        }
        if ((event != null ? event.values : null) == null || (lightDataInput = this.lightInput) == null) {
            return;
        }
        lightDataInput.ingestData(new LightData(DataCollectionUtils.INSTANCE.convertNanosecondUptimeToEpochTime(event.timestamp), event.timestamp, event.values[0]));
    }

    public final void setLightInput(LightDataInput lightDataInput) {
        this.lightInput = lightDataInput;
    }
}
