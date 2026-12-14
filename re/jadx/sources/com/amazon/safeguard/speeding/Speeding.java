package com.amazon.safeguard.speeding;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.safety.telematics.alert.telemetryalertpayload.TelemetryAlertPayloadKey;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import q.s$$ExternalSyntheticLambda0;
import q.y$$ExternalSyntheticLambda0;

/* JADX INFO: compiled from: Speeding.kt */
/* JADX INFO: loaded from: classes18.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 =2\u00020\u0001:\u0002<=B£\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0017\u0010\u0018B\u009d\u0001\b\u0010\u0012\u0006\u0010\u0019\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u0017\u0010\u001cJ%\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u00002\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:H\u0001¢\u0006\u0002\b;R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010%\u001a\u0004\b#\u0010$R\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010(\u001a\u0004\b&\u0010'R\u0015\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010(\u001a\u0004\b)\u0010'R\u0015\u0010\r\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010(\u001a\u0004\b*\u0010'R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b-\u0010,R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b0\u0010/R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b1\u0010/R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\b2\u00103¨\u0006>"}, d2 = {"Lcom/amazon/safeguard/speeding/Speeding;", "", "type", "Lcom/amazon/safeguard/speeding/SpeedingType;", "source", "Lcom/amazon/safeguard/speeding/SpeedingSource;", "severity", "Lcom/amazon/safeguard/speeding/SpeedingSeverityLevel;", "confidence", "", TelemetryAlertPayloadKey.START_TIMESTAMP, "", "endTimestamp", "duration", "startGPSPosition", "Lcom/amazon/safeguard/speeding/GPSPosition;", "endGPSPosition", "startSpeed", "Lcom/amazon/safeguard/speeding/Speed;", "meanSpeed", "maxSpeed", "speedLimit", "Lcom/amazon/safeguard/speeding/SpeedLimit;", "<init>", "(Lcom/amazon/safeguard/speeding/SpeedingType;Lcom/amazon/safeguard/speeding/SpeedingSource;Lcom/amazon/safeguard/speeding/SpeedingSeverityLevel;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Lcom/amazon/safeguard/speeding/GPSPosition;Lcom/amazon/safeguard/speeding/GPSPosition;Lcom/amazon/safeguard/speeding/Speed;Lcom/amazon/safeguard/speeding/Speed;Lcom/amazon/safeguard/speeding/Speed;Lcom/amazon/safeguard/speeding/SpeedLimit;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/amazon/safeguard/speeding/SpeedingType;Lcom/amazon/safeguard/speeding/SpeedingSource;Lcom/amazon/safeguard/speeding/SpeedingSeverityLevel;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Lcom/amazon/safeguard/speeding/GPSPosition;Lcom/amazon/safeguard/speeding/GPSPosition;Lcom/amazon/safeguard/speeding/Speed;Lcom/amazon/safeguard/speeding/Speed;Lcom/amazon/safeguard/speeding/Speed;Lcom/amazon/safeguard/speeding/SpeedLimit;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getType", "()Lcom/amazon/safeguard/speeding/SpeedingType;", "getSource", "()Lcom/amazon/safeguard/speeding/SpeedingSource;", "getSeverity", "()Lcom/amazon/safeguard/speeding/SpeedingSeverityLevel;", "getConfidence", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getStartTimestamp", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getEndTimestamp", "getDuration", "getStartGPSPosition", "()Lcom/amazon/safeguard/speeding/GPSPosition;", "getEndGPSPosition", "getStartSpeed", "()Lcom/amazon/safeguard/speeding/Speed;", "getMeanSpeed", "getMaxSpeed", "getSpeedLimit", "()Lcom/amazon/safeguard/speeding/SpeedLimit;", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$speeding_public_release", "$serializer", "Companion", "speeding-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final class Speeding {
    private static final Lazy<KSerializer<Object>>[] $childSerializers;
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Integer confidence;
    private final Double duration;
    private final GPSPosition endGPSPosition;
    private final Double endTimestamp;
    private final Speed maxSpeed;
    private final Speed meanSpeed;
    private final SpeedingSeverityLevel severity;
    private final SpeedingSource source;
    private final SpeedLimit speedLimit;
    private final GPSPosition startGPSPosition;
    private final Speed startSpeed;
    private final Double startTimestamp;
    private final SpeedingType type;

    /* JADX INFO: compiled from: Speeding.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/amazon/safeguard/speeding/Speeding$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/amazon/safeguard/speeding/Speeding;", "speeding-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<Speeding> serializer() {
            return Speeding$$serializer.INSTANCE;
        }
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        $childSerializers = new Lazy[]{LazyKt.lazy(lazyThreadSafetyMode, (Function0) new s$$ExternalSyntheticLambda0(11)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new y$$ExternalSyntheticLambda0(10)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Speeding$$ExternalSyntheticLambda2(0)), null, null, null, null, null, null, null, null, null, null};
    }

    public Speeding() {
        this((SpeedingType) null, (SpeedingSource) null, (SpeedingSeverityLevel) null, (Integer) null, (Double) null, (Double) null, (Double) null, (GPSPosition) null, (GPSPosition) null, (Speed) null, (Speed) null, (Speed) null, (SpeedLimit) null, 8191, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ Speeding(int i2, SpeedingType speedingType, SpeedingSource speedingSource, SpeedingSeverityLevel speedingSeverityLevel, Integer num, Double d2, Double d3, Double d4, GPSPosition gPSPosition, GPSPosition gPSPosition2, Speed speed, Speed speed2, Speed speed3, SpeedLimit speedLimit, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i2 & 1) == 0) {
            this.type = null;
        } else {
            this.type = speedingType;
        }
        if ((i2 & 2) == 0) {
            this.source = null;
        } else {
            this.source = speedingSource;
        }
        if ((i2 & 4) == 0) {
            this.severity = null;
        } else {
            this.severity = speedingSeverityLevel;
        }
        if ((i2 & 8) == 0) {
            this.confidence = null;
        } else {
            this.confidence = num;
        }
        if ((i2 & 16) == 0) {
            this.startTimestamp = null;
        } else {
            this.startTimestamp = d2;
        }
        if ((i2 & 32) == 0) {
            this.endTimestamp = null;
        } else {
            this.endTimestamp = d3;
        }
        if ((i2 & 64) == 0) {
            this.duration = null;
        } else {
            this.duration = d4;
        }
        if ((i2 & 128) == 0) {
            this.startGPSPosition = null;
        } else {
            this.startGPSPosition = gPSPosition;
        }
        if ((i2 & 256) == 0) {
            this.endGPSPosition = null;
        } else {
            this.endGPSPosition = gPSPosition2;
        }
        if ((i2 & 512) == 0) {
            this.startSpeed = null;
        } else {
            this.startSpeed = speed;
        }
        if ((i2 & 1024) == 0) {
            this.meanSpeed = null;
        } else {
            this.meanSpeed = speed2;
        }
        if ((i2 & 2048) == 0) {
            this.maxSpeed = null;
        } else {
            this.maxSpeed = speed3;
        }
        if ((i2 & 4096) == 0) {
            this.speedLimit = null;
        } else {
            this.speedLimit = speedLimit;
        }
    }

    public Speeding(SpeedingType speedingType, SpeedingSource speedingSource, SpeedingSeverityLevel speedingSeverityLevel, Integer num, Double d2, Double d3, Double d4, GPSPosition gPSPosition, GPSPosition gPSPosition2, Speed speed, Speed speed2, Speed speed3, SpeedLimit speedLimit) {
        this.type = speedingType;
        this.source = speedingSource;
        this.severity = speedingSeverityLevel;
        this.confidence = num;
        this.startTimestamp = d2;
        this.endTimestamp = d3;
        this.duration = d4;
        this.startGPSPosition = gPSPosition;
        this.endGPSPosition = gPSPosition2;
        this.startSpeed = speed;
        this.meanSpeed = speed2;
        this.maxSpeed = speed3;
        this.speedLimit = speedLimit;
    }

    public /* synthetic */ Speeding(SpeedingType speedingType, SpeedingSource speedingSource, SpeedingSeverityLevel speedingSeverityLevel, Integer num, Double d2, Double d3, Double d4, GPSPosition gPSPosition, GPSPosition gPSPosition2, Speed speed, Speed speed2, Speed speed3, SpeedLimit speedLimit, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : speedingType, (i2 & 2) != 0 ? null : speedingSource, (i2 & 4) != 0 ? null : speedingSeverityLevel, (i2 & 8) != 0 ? null : num, (i2 & 16) != 0 ? null : d2, (i2 & 32) != 0 ? null : d3, (i2 & 64) != 0 ? null : d4, (i2 & 128) != 0 ? null : gPSPosition, (i2 & 256) != 0 ? null : gPSPosition2, (i2 & 512) != 0 ? null : speed, (i2 & 1024) != 0 ? null : speed2, (i2 & 2048) != 0 ? null : speed3, (i2 & 4096) != 0 ? null : speedLimit);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return EnumsKt.createSimpleEnumSerializer("com.amazon.safeguard.speeding.SpeedingType", SpeedingType.values());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return EnumsKt.createSimpleEnumSerializer("com.amazon.safeguard.speeding.SpeedingSource", SpeedingSource.values());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return EnumsKt.createSimpleEnumSerializer("com.amazon.safeguard.speeding.SpeedingSeverityLevel", SpeedingSeverityLevel.values());
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$speeding_public_release(Speeding self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.type != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.type);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.source != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.source);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.severity != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.severity);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.confidence != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, IntSerializer.INSTANCE, self.confidence);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.startTimestamp != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, DoubleSerializer.INSTANCE, self.startTimestamp);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.endTimestamp != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, DoubleSerializer.INSTANCE, self.endTimestamp);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.duration != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, DoubleSerializer.INSTANCE, self.duration);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.startGPSPosition != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, GPSPosition$$serializer.INSTANCE, self.startGPSPosition);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.endGPSPosition != null) {
            output.encodeNullableSerializableElement(serialDesc, 8, GPSPosition$$serializer.INSTANCE, self.endGPSPosition);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || self.startSpeed != null) {
            output.encodeNullableSerializableElement(serialDesc, 9, Speed$$serializer.INSTANCE, self.startSpeed);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || self.meanSpeed != null) {
            output.encodeNullableSerializableElement(serialDesc, 10, Speed$$serializer.INSTANCE, self.meanSpeed);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) || self.maxSpeed != null) {
            output.encodeNullableSerializableElement(serialDesc, 11, Speed$$serializer.INSTANCE, self.maxSpeed);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 12) && self.speedLimit == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 12, SpeedLimit$$serializer.INSTANCE, self.speedLimit);
    }

    public final Integer getConfidence() {
        return this.confidence;
    }

    public final Double getDuration() {
        return this.duration;
    }

    public final GPSPosition getEndGPSPosition() {
        return this.endGPSPosition;
    }

    public final Double getEndTimestamp() {
        return this.endTimestamp;
    }

    public final Speed getMaxSpeed() {
        return this.maxSpeed;
    }

    public final Speed getMeanSpeed() {
        return this.meanSpeed;
    }

    public final SpeedingSeverityLevel getSeverity() {
        return this.severity;
    }

    public final SpeedingSource getSource() {
        return this.source;
    }

    public final SpeedLimit getSpeedLimit() {
        return this.speedLimit;
    }

    public final GPSPosition getStartGPSPosition() {
        return this.startGPSPosition;
    }

    public final Speed getStartSpeed() {
        return this.startSpeed;
    }

    public final Double getStartTimestamp() {
        return this.startTimestamp;
    }

    public final SpeedingType getType() {
        return this.type;
    }
}
