package com.amazon.safeguard.speeding;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: Speed.kt */
/* JADX INFO: loaded from: classes18.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0002'(B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bB9\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003J2\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0018J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\nHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004J%\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0001¢\u0006\u0002\b&R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006)"}, d2 = {"Lcom/amazon/safeguard/speeding/Speed;", "", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "", "value", "source", "Lcom/amazon/safeguard/speeding/SpeedingSource;", "<init>", "(Ljava/lang/Double;Ljava/lang/Double;Lcom/amazon/safeguard/speeding/SpeedingSource;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/Double;Ljava/lang/Double;Lcom/amazon/safeguard/speeding/SpeedingSource;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTimestamp", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getValue", "getSource", "()Lcom/amazon/safeguard/speeding/SpeedingSource;", "component1", "component2", "component3", "copy", "(Ljava/lang/Double;Ljava/lang/Double;Lcom/amazon/safeguard/speeding/SpeedingSource;)Lcom/amazon/safeguard/speeding/Speed;", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$speeding_public_release", "$serializer", "Companion", "speeding-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class Speed {
    public static final int $stable = 0;
    private final SpeedingSource source;
    private final Double timestamp;
    private final Double value;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new Speed$$ExternalSyntheticLambda0(0))};

    /* JADX INFO: compiled from: Speed.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/amazon/safeguard/speeding/Speed$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/amazon/safeguard/speeding/Speed;", "speeding-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<Speed> serializer() {
            return Speed$$serializer.INSTANCE;
        }
    }

    public Speed() {
        this((Double) null, (Double) null, (SpeedingSource) null, 7, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ Speed(int i2, Double d2, Double d3, SpeedingSource speedingSource, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i2 & 1) == 0) {
            this.timestamp = null;
        } else {
            this.timestamp = d2;
        }
        if ((i2 & 2) == 0) {
            this.value = null;
        } else {
            this.value = d3;
        }
        if ((i2 & 4) == 0) {
            this.source = null;
        } else {
            this.source = speedingSource;
        }
    }

    public Speed(Double d2, Double d3, SpeedingSource speedingSource) {
        this.timestamp = d2;
        this.value = d3;
        this.source = speedingSource;
    }

    public /* synthetic */ Speed(Double d2, Double d3, SpeedingSource speedingSource, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : d2, (i2 & 2) != 0 ? null : d3, (i2 & 4) != 0 ? null : speedingSource);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return EnumsKt.createSimpleEnumSerializer("com.amazon.safeguard.speeding.SpeedingSource", SpeedingSource.values());
    }

    public static /* synthetic */ Speed copy$default(Speed speed, Double d2, Double d3, SpeedingSource speedingSource, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            d2 = speed.timestamp;
        }
        if ((i2 & 2) != 0) {
            d3 = speed.value;
        }
        if ((i2 & 4) != 0) {
            speedingSource = speed.source;
        }
        return speed.copy(d2, d3, speedingSource);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$speeding_public_release(Speed self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.timestamp != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, DoubleSerializer.INSTANCE, self.timestamp);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.value != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, DoubleSerializer.INSTANCE, self.value);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 2) && self.source == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.source);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Double getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Double getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final SpeedingSource getSource() {
        return this.source;
    }

    public final Speed copy(Double timestamp, Double value, SpeedingSource source) {
        return new Speed(timestamp, value, source);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Speed)) {
            return false;
        }
        Speed speed = (Speed) other;
        return Intrinsics.areEqual((Object) this.timestamp, (Object) speed.timestamp) && Intrinsics.areEqual((Object) this.value, (Object) speed.value) && this.source == speed.source;
    }

    public final SpeedingSource getSource() {
        return this.source;
    }

    public final Double getTimestamp() {
        return this.timestamp;
    }

    public final Double getValue() {
        return this.value;
    }

    public int hashCode() {
        Double d2 = this.timestamp;
        int iHashCode = (d2 == null ? 0 : d2.hashCode()) * 31;
        Double d3 = this.value;
        int iHashCode2 = (iHashCode + (d3 == null ? 0 : d3.hashCode())) * 31;
        SpeedingSource speedingSource = this.source;
        return iHashCode2 + (speedingSource != null ? speedingSource.hashCode() : 0);
    }

    public String toString() {
        return "Speed(timestamp=" + this.timestamp + ", value=" + this.value + ", source=" + this.source + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
