package com.amazon.safeguard.speedingprovider.api;

import com.amazon.safeguard.speeding.Speed;
import kotlin.Metadata;

/* JADX INFO: compiled from: SpeedAccuracyMetricEmitter.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/safeguard/speedingprovider/api/SpeedAccuracyMetricEmitter;", "", "reportGPSSpeedAndAccuracy", "", "speed", "Lcom/amazon/safeguard/speeding/Speed;", "speeding-provider-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SpeedAccuracyMetricEmitter {
    void reportGPSSpeedAndAccuracy(Speed speed);
}
