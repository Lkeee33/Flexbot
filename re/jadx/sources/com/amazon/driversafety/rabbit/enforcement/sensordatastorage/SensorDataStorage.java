package com.amazon.driversafety.rabbit.enforcement.sensordatastorage;

import com.amazon.driversafety.telematics.AccelerationWatcher;
import com.amazon.driversafety.telematics.PositionWatcher;
import kotlin.Metadata;

/* JADX INFO: compiled from: SensorDataStorage.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\bf\u0018\u00002\u00020\u00012\u00020\u0002J\b\u0010\u0003\u001a\u00020\u0004H&J\b\u0010\u0005\u001a\u00020\u0004H&J\b\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0007H&J\b\u0010\n\u001a\u00020\u0004H&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/driversafety/rabbit/enforcement/sensordatastorage/SensorDataStorage;", "Lcom/amazon/driversafety/telematics/AccelerationWatcher;", "Lcom/amazon/driversafety/telematics/PositionWatcher;", "startRecording", "", "stopRecording", "checkSensorDataUsage", "", "trackSensorDataUsage", "dataSize", "cleanupStorage", "RabbitSafetyEnforcementIntegration-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SensorDataStorage extends AccelerationWatcher, PositionWatcher {
    long checkSensorDataUsage();

    void cleanupStorage();

    void startRecording();

    void stopRecording();

    void trackSensorDataUsage(long dataSize);
}
