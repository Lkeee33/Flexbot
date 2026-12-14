package com.amazon.rabbit.android.data.behaviors.model;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.behaviors.BehaviorNotFoundException;
import com.amazon.rabbit.android.data.behaviors.RabbitBehavior;
import kotlin.Metadata;

/* JADX INFO: compiled from: DailyVehicleInspectionCheckBehavior.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\t\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u0006H\u0016R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/android/data/behaviors/model/DailyVehicleInspectionCheckBehavior;", "Lcom/amazon/rabbit/android/data/behaviors/RabbitBehavior;", "Lcom/amazon/rabbit/android/data/behaviors/model/RabbitDailyVehicleInspectionCheckBehavior;", "<init>", "()V", "key", "", "getKey", "()Ljava/lang/String;", "getValue", "value", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DailyVehicleInspectionCheckBehavior implements RabbitBehavior<RabbitDailyVehicleInspectionCheckBehavior> {
    public static final int $stable = 0;
    private final String key = "Rabbit.DailyVehicleInspectionCheckRequired";

    @Override // com.amazon.rabbit.android.data.behaviors.RabbitBehavior
    public String getKey() {
        return this.key;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.amazon.rabbit.android.data.behaviors.RabbitBehavior
    public RabbitDailyVehicleInspectionCheckBehavior getValue(String value) throws BehaviorNotFoundException {
        if (value != null) {
            try {
                RabbitDailyVehicleInspectionCheckBehavior rabbitDailyVehicleInspectionCheckBehaviorValueOf = RabbitDailyVehicleInspectionCheckBehavior.valueOf(value);
                if (rabbitDailyVehicleInspectionCheckBehaviorValueOf != null) {
                    return rabbitDailyVehicleInspectionCheckBehaviorValueOf;
                }
            } catch (Exception unused) {
                throw new BehaviorNotFoundException("unknown value:" + value + " for " + this + ".key");
            }
        }
        throw new BehaviorNotFoundException("behavior " + this + ".key not found");
    }
}
