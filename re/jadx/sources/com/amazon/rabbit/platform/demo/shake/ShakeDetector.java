package com.amazon.rabbit.platform.demo.shake;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import androidx.appcompat.widget.SuggestionsAdapter$$ExternalSyntheticOutline0;
import com.facebook.common.callercontext.ContextChain;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShakeDetector.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0013\n\u0000\n\u0002\u0010\u0016\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001+B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cJ\u000e\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cJ\u000e\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u0006J\u000e\u0010 \u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u0006J\b\u0010!\u001a\u00020\u001aH\u0002J\u0010\u0010\"\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020$H\u0016J\u001a\u0010%\u001a\u00020\u001a2\b\u0010&\u001a\u0004\u0018\u00010'2\u0006\u0010(\u001a\u00020\bH\u0016J\u0010\u0010)\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020\u0012H\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/amazon/rabbit/platform/demo/shake/ShakeDetector;", "Landroid/hardware/SensorEventListener;", "<init>", "()V", "listeners", "", "Lcom/amazon/rabbit/platform/demo/shake/ShakeDetector$ShakeListener;", "MAX_SAMPLES", "", "MIN_TIME_BETWEEN_SAMPLES_MS", "VISIBLE_TIME_RANGE_MS", "MAGNITUDE_THRESHOLD", "PERCENT_OVER_THRESHOLD_FOR_SHAKE", "INTERVAL_BETWEEN_NOTIFICATIONS_MS", "mCurrentIndex", "isRunning", "", "mLastTimestamp", "", "mLastNotificationTimeStamp", "mMagnitudes", "", "mTimestamps", "", "localShakeListener", "start", "", "context", "Landroid/content/Context;", "stop", "registerListener", "listener", "unregisterListener", "notifyListeners", "onSensorChanged", "sensorEvent", "Landroid/hardware/SensorEvent;", "onAccuracyChanged", "sensor", "Landroid/hardware/Sensor;", ContextChain.TAG_INFRA, "maybeDispatchShake", "currentTimestamp", "ShakeListener", "RabbitPlatformDemoLib-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ShakeDetector implements SensorEventListener {
    private static final int INTERVAL_BETWEEN_NOTIFICATIONS_MS = 1000;
    private static final int MAGNITUDE_THRESHOLD = 25;
    private static final int MAX_SAMPLES = 25;
    private static final int MIN_TIME_BETWEEN_SAMPLES_MS = 20;
    private static final int PERCENT_OVER_THRESHOLD_FOR_SHAKE = 66;
    private static final int VISIBLE_TIME_RANGE_MS = 500;
    private static boolean isRunning;
    private static ShakeListener localShakeListener;
    private static int mCurrentIndex;
    private static long mLastTimestamp;
    public static final ShakeDetector INSTANCE = new ShakeDetector();
    private static final List<ShakeListener> listeners = new ArrayList();
    private static long mLastNotificationTimeStamp = System.currentTimeMillis();
    private static final double[] mMagnitudes = new double[25];
    private static final long[] mTimestamps = new long[25];

    /* JADX INFO: compiled from: ShakeDetector.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/platform/demo/shake/ShakeDetector$ShakeListener;", "", "onShake", "", "RabbitPlatformDemoLib-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface ShakeListener {
        void onShake();
    }

    private ShakeDetector() {
    }

    private final void maybeDispatchShake(long currentTimestamp) {
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < 25; i4++) {
            int i5 = ((mCurrentIndex - i4) + 25) % 25;
            if (currentTimestamp - mTimestamps[i5] < 500) {
                i3++;
                if (mMagnitudes[i5] >= 25.0d) {
                    i2++;
                }
            }
        }
        if (((double) i2) / ((double) i3) > 0.66d) {
            notifyListeners();
        }
    }

    private final void notifyListeners() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - mLastNotificationTimeStamp < 1000) {
            return;
        }
        mLastNotificationTimeStamp = jCurrentTimeMillis;
        Iterator<T> it = listeners.iterator();
        while (it.hasNext()) {
            ((ShakeListener) it.next()).onShake();
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i2) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        Intrinsics.checkNotNullParameter(sensorEvent, "sensorEvent");
        long j2 = sensorEvent.timestamp;
        if (j2 - mLastTimestamp < 20) {
            return;
        }
        float[] fArr = sensorEvent.values;
        float f2 = fArr[0];
        float f3 = fArr[1];
        float f4 = fArr[2];
        mLastTimestamp = j2;
        long[] jArr = mTimestamps;
        int i2 = mCurrentIndex;
        jArr[i2] = j2;
        mMagnitudes[i2] = Math.sqrt((f4 * f4) + (f3 * f3) + (f2 * f2));
        maybeDispatchShake(sensorEvent.timestamp);
        mCurrentIndex = (mCurrentIndex + 1) % 25;
    }

    public final void registerListener(ShakeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        listeners.add(listener);
    }

    public final void start(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (isRunning) {
            return;
        }
        Object systemService = context.getSystemService("sensor");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.SensorManager");
        SensorManager sensorManager = (SensorManager) systemService;
        Sensor defaultSensor = sensorManager.getDefaultSensor(1);
        if (defaultSensor == null) {
            return;
        }
        sensorManager.registerListener(this, defaultSensor, 2);
        isRunning = true;
        mCurrentIndex = 0;
        mLastTimestamp = -1L;
        ShakeListenerImpl shakeListenerImpl = new ShakeListenerImpl(context);
        localShakeListener = shakeListenerImpl;
        registerListener(shakeListenerImpl);
    }

    public final void stop(Context context) {
        ((SensorManager) SuggestionsAdapter$$ExternalSyntheticOutline0.m(context, "context", "sensor", "null cannot be cast to non-null type android.hardware.SensorManager")).unregisterListener(this);
        ShakeListener shakeListener = localShakeListener;
        if (shakeListener != null) {
            unregisterListener(shakeListener);
        }
        localShakeListener = null;
        isRunning = false;
    }

    public final void unregisterListener(ShakeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        List<ShakeListener> list = listeners;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (Intrinsics.areEqual((ShakeListener) obj, listener)) {
                arrayList.add(obj);
            }
        }
        list.removeAll(arrayList);
    }
}
