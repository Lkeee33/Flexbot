package com.amazon.safeguard.speeding;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: SpeedLimit.kt */
/* JADX INFO: loaded from: classes18.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 *2\u00020\u0001:\u0002)*B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tB9\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000eJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0015J2\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0014\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020\u000bHÖ\u0081\u0004J\n\u0010 \u001a\u00020\u0003HÖ\u0081\u0004J%\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00002\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0001¢\u0006\u0002\b(R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015¨\u0006+"}, d2 = {"Lcom/amazon/safeguard/speeding/SpeedLimit;", "", "roadClass", "", "maxSpeed", "", "rsmId", "", "<init>", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Long;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/Double;Ljava/lang/Long;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getRoadClass", "()Ljava/lang/String;", "getMaxSpeed", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getRsmId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Long;)Lcom/amazon/safeguard/speeding/SpeedLimit;", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$speeding_public_release", "$serializer", "Companion", "speeding-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class SpeedLimit {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Double maxSpeed;
    private final String roadClass;
    private final Long rsmId;

    /* JADX INFO: compiled from: SpeedLimit.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/amazon/safeguard/speeding/SpeedLimit$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/amazon/safeguard/speeding/SpeedLimit;", "speeding-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<SpeedLimit> serializer() {
            return SpeedLimit$$serializer.INSTANCE;
        }
    }

    public SpeedLimit() {
        this((String) null, (Double) null, (Long) null, 7, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ SpeedLimit(int i2, String str, Double d2, Long l2, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i2 & 1) == 0) {
            this.roadClass = null;
        } else {
            this.roadClass = str;
        }
        if ((i2 & 2) == 0) {
            this.maxSpeed = null;
        } else {
            this.maxSpeed = d2;
        }
        if ((i2 & 4) == 0) {
            this.rsmId = null;
        } else {
            this.rsmId = l2;
        }
    }

    public SpeedLimit(String str, Double d2, Long l2) {
        this.roadClass = str;
        this.maxSpeed = d2;
        this.rsmId = l2;
    }

    public /* synthetic */ SpeedLimit(String str, Double d2, Long l2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : d2, (i2 & 4) != 0 ? null : l2);
    }

    public static /* synthetic */ SpeedLimit copy$default(SpeedLimit speedLimit, String str, Double d2, Long l2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = speedLimit.roadClass;
        }
        if ((i2 & 2) != 0) {
            d2 = speedLimit.maxSpeed;
        }
        if ((i2 & 4) != 0) {
            l2 = speedLimit.rsmId;
        }
        return speedLimit.copy(str, d2, l2);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$speeding_public_release(SpeedLimit self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.roadClass != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.roadClass);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.maxSpeed != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, DoubleSerializer.INSTANCE, self.maxSpeed);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 2) && self.rsmId == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 2, LongSerializer.INSTANCE, self.rsmId);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRoadClass() {
        return this.roadClass;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Double getMaxSpeed() {
        return this.maxSpeed;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getRsmId() {
        return this.rsmId;
    }

    public final SpeedLimit copy(String roadClass, Double maxSpeed, Long rsmId) {
        return new SpeedLimit(roadClass, maxSpeed, rsmId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpeedLimit)) {
            return false;
        }
        SpeedLimit speedLimit = (SpeedLimit) other;
        return Intrinsics.areEqual(this.roadClass, speedLimit.roadClass) && Intrinsics.areEqual((Object) this.maxSpeed, (Object) speedLimit.maxSpeed) && Intrinsics.areEqual(this.rsmId, speedLimit.rsmId);
    }

    public final Double getMaxSpeed() {
        return this.maxSpeed;
    }

    public final String getRoadClass() {
        return this.roadClass;
    }

    public final Long getRsmId() {
        return this.rsmId;
    }

    public int hashCode() {
        String str = this.roadClass;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Double d2 = this.maxSpeed;
        int iHashCode2 = (iHashCode + (d2 == null ? 0 : d2.hashCode())) * 31;
        Long l2 = this.rsmId;
        return iHashCode2 + (l2 != null ? l2.hashCode() : 0);
    }

    public String toString() {
        String str = this.roadClass;
        Double d2 = this.maxSpeed;
        Long l2 = this.rsmId;
        StringBuilder sb = new StringBuilder("SpeedLimit(roadClass=");
        sb.append(str);
        sb.append(", maxSpeed=");
        sb.append(d2);
        sb.append(", rsmId=");
        return j$a$$ExternalSyntheticOutline0.m(sb, l2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
