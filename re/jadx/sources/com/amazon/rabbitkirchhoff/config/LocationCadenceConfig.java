package com.amazon.rabbitkirchhoff.config;

import a.F$$ExternalSyntheticOutline0;
import androidx.activity.SystemBarStyle$Companion$$ExternalSyntheticLambda2;
import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import androidx.camera.camera2.internal.Camera2CapturePipeline$$ExternalSyntheticOutline0;
import com.amazon.majixplatform.log.MLog;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbitkirchhoff.locationcadence.LocationCadenceConstants;
import com.amazon.rabbitkirchhoff.utils.ValidationUtilsKt;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;

/* JADX INFO: compiled from: LocationCadenceConfig.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0081\b\u0018\u0000 42\u00020\u0001:\u000245BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bBK\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u000fJ\b\u0010\u001f\u001a\u00020\u0000H\u0002J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\tHÆ\u0003JE\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0014\u0010'\u001a\u00020\t2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010)\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010*\u001a\u00020+HÖ\u0081\u0004J%\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u00002\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u000202H\u0001¢\u0006\u0002\b3R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u001c\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0017\u0010\u0013R\u001c\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0018\u0010\u0011\u001a\u0004\b\u0019\u0010\u0013R\u001c\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001a\u0010\u0011\u001a\u0004\b\u001b\u0010\u0013R\u001c\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001c\u0010\u0011\u001a\u0004\b\u001d\u0010\u001e¨\u00066"}, d2 = {"Lcom/amazon/rabbitkirchhoff/config/LocationCadenceConfig;", "", "boostedIntervalSeconds", "", "minIntervalSeconds", "maxIntervalSeconds", "maxBoostDurationSeconds", "minBatteryPercentToBoost", "boostWhileChargingIgnoresBattery", "", "<init>", "(IIIIIZ)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IIIIIIZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getBoostedIntervalSeconds$annotations", "()V", "getBoostedIntervalSeconds", "()I", "getMinIntervalSeconds$annotations", "getMinIntervalSeconds", "getMaxIntervalSeconds$annotations", "getMaxIntervalSeconds", "getMaxBoostDurationSeconds$annotations", "getMaxBoostDurationSeconds", "getMinBatteryPercentToBoost$annotations", "getMinBatteryPercentToBoost", "getBoostWhileChargingIgnoresBattery$annotations", "getBoostWhileChargingIgnoresBattery", "()Z", "validated", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$LastMileOnboardSensorML_Kotlin_release", "Companion", "$serializer", "LastMileOnboardSensorML-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class LocationCadenceConfig {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Json JSON = JsonKt.Json$default(null, new SystemBarStyle$Companion$$ExternalSyntheticLambda2(7), 1, null);
    private static final String LOG_TAG = "LocationCadenceConfig";
    private final boolean boostWhileChargingIgnoresBattery;
    private final int boostedIntervalSeconds;
    private final int maxBoostDurationSeconds;
    private final int maxIntervalSeconds;
    private final int minBatteryPercentToBoost;
    private final int minIntervalSeconds;

    /* JADX INFO: compiled from: LocationCadenceConfig.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0005J\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/amazon/rabbitkirchhoff/config/LocationCadenceConfig$Companion;", "", "<init>", "()V", "LOG_TAG", "", "JSON", "Lkotlinx/serialization/json/Json;", "parse", "Lcom/amazon/rabbitkirchhoff/config/LocationCadenceConfig;", "jsonString", "serializer", "Lkotlinx/serialization/KSerializer;", "LastMileOnboardSensorML-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final LocationCadenceConfig parse(String jsonString) {
            if (jsonString == null || StringsKt__StringsKt.isBlank(jsonString)) {
                return new LocationCadenceConfig(0, 0, 0, 0, 0, false, 63, (DefaultConstructorMarker) null);
            }
            try {
                Json json = LocationCadenceConfig.JSON;
                json.getClass();
                LocationCadenceConfig locationCadenceConfigValidated = ((LocationCadenceConfig) json.decodeFromString(LocationCadenceConfig.INSTANCE.serializer(), jsonString)).validated();
                MLog.i$default(MLog.INSTANCE, LocationCadenceConfig.LOG_TAG, "Parsed location cadence remote config: " + locationCadenceConfigValidated, null, null, 12, null);
                return locationCadenceConfigValidated;
            } catch (IllegalArgumentException e2) {
                MLog.e$default(MLog.INSTANCE, LocationCadenceConfig.LOG_TAG, TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Ignoring malformed location cadence remote config: ", e2.getMessage()), null, null, 12, null);
                return new LocationCadenceConfig(0, 0, 0, 0, 0, false, 63, (DefaultConstructorMarker) null);
            }
        }

        public final KSerializer<LocationCadenceConfig> serializer() {
            return LocationCadenceConfig$$serializer.INSTANCE;
        }
    }

    public LocationCadenceConfig() {
        this(0, 0, 0, 0, 0, false, 63, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ LocationCadenceConfig(int i2, int i3, int i4, int i5, int i6, int i7, boolean z2, SerializationConstructorMarker serializationConstructorMarker) {
        this.boostedIntervalSeconds = (i2 & 1) == 0 ? 5 : i3;
        if ((i2 & 2) == 0) {
            this.minIntervalSeconds = 3;
        } else {
            this.minIntervalSeconds = i4;
        }
        if ((i2 & 4) == 0) {
            this.maxIntervalSeconds = 30;
        } else {
            this.maxIntervalSeconds = i5;
        }
        if ((i2 & 8) == 0) {
            this.maxBoostDurationSeconds = LocationCadenceConstants.DEFAULT_MAX_BOOST_DURATION_SECONDS;
        } else {
            this.maxBoostDurationSeconds = i6;
        }
        if ((i2 & 16) == 0) {
            this.minBatteryPercentToBoost = 10;
        } else {
            this.minBatteryPercentToBoost = i7;
        }
        if ((i2 & 32) == 0) {
            this.boostWhileChargingIgnoresBattery = true;
        } else {
            this.boostWhileChargingIgnoresBattery = z2;
        }
    }

    public LocationCadenceConfig(int i2, int i3, int i4, int i5, int i6, boolean z2) {
        this.boostedIntervalSeconds = i2;
        this.minIntervalSeconds = i3;
        this.maxIntervalSeconds = i4;
        this.maxBoostDurationSeconds = i5;
        this.minBatteryPercentToBoost = i6;
        this.boostWhileChargingIgnoresBattery = z2;
    }

    public /* synthetic */ LocationCadenceConfig(int i2, int i3, int i4, int i5, int i6, boolean z2, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? 5 : i2, (i7 & 2) != 0 ? 3 : i3, (i7 & 4) != 0 ? 30 : i4, (i7 & 8) != 0 ? LocationCadenceConstants.DEFAULT_MAX_BOOST_DURATION_SECONDS : i5, (i7 & 16) != 0 ? 10 : i6, (i7 & 32) != 0 ? true : z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit JSON$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.ignoreUnknownKeys = true;
        Json.coerceInputValues = true;
        return Unit.INSTANCE;
    }

    public static /* synthetic */ LocationCadenceConfig copy$default(LocationCadenceConfig locationCadenceConfig, int i2, int i3, int i4, int i5, int i6, boolean z2, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            i2 = locationCadenceConfig.boostedIntervalSeconds;
        }
        if ((i7 & 2) != 0) {
            i3 = locationCadenceConfig.minIntervalSeconds;
        }
        if ((i7 & 4) != 0) {
            i4 = locationCadenceConfig.maxIntervalSeconds;
        }
        if ((i7 & 8) != 0) {
            i5 = locationCadenceConfig.maxBoostDurationSeconds;
        }
        if ((i7 & 16) != 0) {
            i6 = locationCadenceConfig.minBatteryPercentToBoost;
        }
        if ((i7 & 32) != 0) {
            z2 = locationCadenceConfig.boostWhileChargingIgnoresBattery;
        }
        int i8 = i6;
        boolean z3 = z2;
        return locationCadenceConfig.copy(i2, i3, i4, i5, i8, z3);
    }

    public static /* synthetic */ void getBoostWhileChargingIgnoresBattery$annotations() {
    }

    public static /* synthetic */ void getBoostedIntervalSeconds$annotations() {
    }

    public static /* synthetic */ void getMaxBoostDurationSeconds$annotations() {
    }

    public static /* synthetic */ void getMaxIntervalSeconds$annotations() {
    }

    public static /* synthetic */ void getMinBatteryPercentToBoost$annotations() {
    }

    public static /* synthetic */ void getMinIntervalSeconds$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LocationCadenceConfig validated() {
        Integer numTakeIfPositiveInt = ValidationUtilsKt.takeIfPositiveInt(this.boostedIntervalSeconds);
        int iIntValue = numTakeIfPositiveInt != null ? numTakeIfPositiveInt.intValue() : 5;
        Integer numTakeIfPositiveInt2 = ValidationUtilsKt.takeIfPositiveInt(this.minIntervalSeconds);
        int iIntValue2 = numTakeIfPositiveInt2 != null ? numTakeIfPositiveInt2.intValue() : 3;
        Integer numTakeIfPositiveInt3 = ValidationUtilsKt.takeIfPositiveInt(this.maxIntervalSeconds);
        int iIntValue3 = numTakeIfPositiveInt3 != null ? numTakeIfPositiveInt3.intValue() : 30;
        Integer numTakeIfPositiveInt4 = ValidationUtilsKt.takeIfPositiveInt(this.maxBoostDurationSeconds);
        int iIntValue4 = numTakeIfPositiveInt4 != null ? numTakeIfPositiveInt4.intValue() : LocationCadenceConstants.DEFAULT_MAX_BOOST_DURATION_SECONDS;
        Integer num = (Integer) ValidationUtilsKt.takeIfInRange(Integer.valueOf(this.minBatteryPercentToBoost), new IntRange(0, 100, 1));
        return copy$default(this, iIntValue, iIntValue2, iIntValue3, iIntValue4, num != null ? num.intValue() : 10, false, 32, null);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$LastMileOnboardSensorML_Kotlin_release(LocationCadenceConfig self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.boostedIntervalSeconds != 5) {
            output.encodeIntElement(serialDesc, 0, self.boostedIntervalSeconds);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.minIntervalSeconds != 3) {
            output.encodeIntElement(serialDesc, 1, self.minIntervalSeconds);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.maxIntervalSeconds != 30) {
            output.encodeIntElement(serialDesc, 2, self.maxIntervalSeconds);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.maxBoostDurationSeconds != 7200) {
            output.encodeIntElement(serialDesc, 3, self.maxBoostDurationSeconds);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.minBatteryPercentToBoost != 10) {
            output.encodeIntElement(serialDesc, 4, self.minBatteryPercentToBoost);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 5) && self.boostWhileChargingIgnoresBattery) {
            return;
        }
        output.encodeBooleanElement(serialDesc, 5, self.boostWhileChargingIgnoresBattery);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getBoostedIntervalSeconds() {
        return this.boostedIntervalSeconds;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getMinIntervalSeconds() {
        return this.minIntervalSeconds;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getMaxIntervalSeconds() {
        return this.maxIntervalSeconds;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getMaxBoostDurationSeconds() {
        return this.maxBoostDurationSeconds;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getMinBatteryPercentToBoost() {
        return this.minBatteryPercentToBoost;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getBoostWhileChargingIgnoresBattery() {
        return this.boostWhileChargingIgnoresBattery;
    }

    public final LocationCadenceConfig copy(int boostedIntervalSeconds, int minIntervalSeconds, int maxIntervalSeconds, int maxBoostDurationSeconds, int minBatteryPercentToBoost, boolean boostWhileChargingIgnoresBattery) {
        return new LocationCadenceConfig(boostedIntervalSeconds, minIntervalSeconds, maxIntervalSeconds, maxBoostDurationSeconds, minBatteryPercentToBoost, boostWhileChargingIgnoresBattery);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocationCadenceConfig)) {
            return false;
        }
        LocationCadenceConfig locationCadenceConfig = (LocationCadenceConfig) other;
        return this.boostedIntervalSeconds == locationCadenceConfig.boostedIntervalSeconds && this.minIntervalSeconds == locationCadenceConfig.minIntervalSeconds && this.maxIntervalSeconds == locationCadenceConfig.maxIntervalSeconds && this.maxBoostDurationSeconds == locationCadenceConfig.maxBoostDurationSeconds && this.minBatteryPercentToBoost == locationCadenceConfig.minBatteryPercentToBoost && this.boostWhileChargingIgnoresBattery == locationCadenceConfig.boostWhileChargingIgnoresBattery;
    }

    public final boolean getBoostWhileChargingIgnoresBattery() {
        return this.boostWhileChargingIgnoresBattery;
    }

    public final int getBoostedIntervalSeconds() {
        return this.boostedIntervalSeconds;
    }

    public final int getMaxBoostDurationSeconds() {
        return this.maxBoostDurationSeconds;
    }

    public final int getMaxIntervalSeconds() {
        return this.maxIntervalSeconds;
    }

    public final int getMinBatteryPercentToBoost() {
        return this.minBatteryPercentToBoost;
    }

    public final int getMinIntervalSeconds() {
        return this.minIntervalSeconds;
    }

    public int hashCode() {
        return Boolean.hashCode(this.boostWhileChargingIgnoresBattery) + F$$ExternalSyntheticOutline0.m(this.minBatteryPercentToBoost, F$$ExternalSyntheticOutline0.m(this.maxBoostDurationSeconds, F$$ExternalSyntheticOutline0.m(this.maxIntervalSeconds, F$$ExternalSyntheticOutline0.m(this.minIntervalSeconds, Integer.hashCode(this.boostedIntervalSeconds) * 31, 31), 31), 31), 31);
    }

    public String toString() {
        int i2 = this.boostedIntervalSeconds;
        int i3 = this.minIntervalSeconds;
        int i4 = this.maxIntervalSeconds;
        int i5 = this.maxBoostDurationSeconds;
        int i6 = this.minBatteryPercentToBoost;
        boolean z2 = this.boostWhileChargingIgnoresBattery;
        StringBuilder sbM = Camera2CapturePipeline$$ExternalSyntheticOutline0.m("LocationCadenceConfig(boostedIntervalSeconds=", i2, ", minIntervalSeconds=", i3, ", maxIntervalSeconds=");
        MetricSchema$$ExternalSyntheticOutline1.m(i4, i5, ", maxBoostDurationSeconds=", ", minBatteryPercentToBoost=", sbM);
        sbM.append(i6);
        sbM.append(", boostWhileChargingIgnoresBattery=");
        sbM.append(z2);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
