package com.amazon.lastmile.speedlimit;

import androidx.media3.muxer.ByteBufferAllocator$$ExternalSyntheticLambda0;
import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline0;
import com.amazon.lastmile.location.Location;
import com.amazon.lastmile.location.Location$$serializer;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import java.util.List;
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
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import org.bouncycastle.asn1.cms.CCMParameters$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: SpeedLimitData.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 C2\u00020\u0001:\u0002BCBk\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0011\u0010\u0012Bu\b\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0011\u0010\u0017J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\u0010\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u000b\u0010/\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0011\u00100\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u0010\u00102\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010(Jz\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u00104J\u0014\u00105\u001a\u0002062\b\u00107\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00108\u001a\u00020\u0014HÖ\u0081\u0004J\n\u00109\u001a\u00020\u000fHÖ\u0081\u0004J%\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020\u00002\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020@H\u0001¢\u0006\u0002\bAR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b \u0010\u001eR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010)\u001a\u0004\b'\u0010(¨\u0006D"}, d2 = {"Lcom/amazon/lastmile/speedlimit/SpeedLimit;", "", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "", "confidence", "", "metersPerSecond", "segmentTransitClass", "segmentId", "location", "Lcom/amazon/lastmile/location/Location;", "segmentShape", "", "Lcom/amazon/lastmile/speedlimit/GPSCoordinates;", "datasetId", "", "postedMaxSpeedMetersPerSecond", "<init>", "(JDDLjava/lang/Long;Ljava/lang/Long;Lcom/amazon/lastmile/location/Location;Ljava/util/List;Ljava/lang/String;Ljava/lang/Double;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJDDLjava/lang/Long;Ljava/lang/Long;Lcom/amazon/lastmile/location/Location;Ljava/util/List;Ljava/lang/String;Ljava/lang/Double;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTimestamp", "()J", "getConfidence", "()D", "getMetersPerSecond", "getSegmentTransitClass", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getSegmentId", "getLocation", "()Lcom/amazon/lastmile/location/Location;", "getSegmentShape", "()Ljava/util/List;", "getDatasetId", "()Ljava/lang/String;", "getPostedMaxSpeedMetersPerSecond", "()Ljava/lang/Double;", "Ljava/lang/Double;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(JDDLjava/lang/Long;Ljava/lang/Long;Lcom/amazon/lastmile/location/Location;Ljava/util/List;Ljava/lang/String;Ljava/lang/Double;)Lcom/amazon/lastmile/speedlimit/SpeedLimit;", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$speed_limit_service_public_release", "$serializer", "Companion", "speed-limit-service-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class SpeedLimit {
    private final double confidence;
    private final String datasetId;
    private final Location location;
    private final double metersPerSecond;
    private final Double postedMaxSpeedMetersPerSecond;
    private final Long segmentId;
    private final List<GPSCoordinates> segmentShape;
    private final Long segmentTransitClass;
    private final long timestamp;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new SpeedLimit$$ExternalSyntheticLambda0(0)), null, null};

    /* JADX INFO: compiled from: SpeedLimitData.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/amazon/lastmile/speedlimit/SpeedLimit$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/amazon/lastmile/speedlimit/SpeedLimit;", "speed-limit-service-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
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

    public /* synthetic */ SpeedLimit(int i2, long j2, double d2, double d3, Long l2, Long l3, Location location, List list, String str, Double d4, SerializationConstructorMarker serializationConstructorMarker) {
        if (15 != (i2 & 15)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 15, SpeedLimit$$serializer.INSTANCE.getDescriptor());
        }
        this.timestamp = j2;
        this.confidence = d2;
        this.metersPerSecond = d3;
        this.segmentTransitClass = l2;
        if ((i2 & 16) == 0) {
            this.segmentId = null;
        } else {
            this.segmentId = l3;
        }
        if ((i2 & 32) == 0) {
            this.location = null;
        } else {
            this.location = location;
        }
        if ((i2 & 64) == 0) {
            this.segmentShape = null;
        } else {
            this.segmentShape = list;
        }
        if ((i2 & 128) == 0) {
            this.datasetId = null;
        } else {
            this.datasetId = str;
        }
        if ((i2 & 256) == 0) {
            this.postedMaxSpeedMetersPerSecond = null;
        } else {
            this.postedMaxSpeedMetersPerSecond = d4;
        }
        if (0.0d > d2 || d2 > 1.0d) {
            throw new IllegalArgumentException("Confidence must be between 0.0 and 1.0");
        }
        if (d3 <= 0.0d) {
            throw new IllegalArgumentException("Speed limit must be positive");
        }
        Double d5 = this.postedMaxSpeedMetersPerSecond;
        if (d5 != null && d5.doubleValue() <= 0.0d) {
            throw new IllegalArgumentException("Posted Max Speed limit must be positive");
        }
    }

    public SpeedLimit(long j2, double d2, double d3, Long l2, Long l3, Location location, List<GPSCoordinates> list, String str, Double d4) {
        this.timestamp = j2;
        this.confidence = d2;
        this.metersPerSecond = d3;
        this.segmentTransitClass = l2;
        this.segmentId = l3;
        this.location = location;
        this.segmentShape = list;
        this.datasetId = str;
        this.postedMaxSpeedMetersPerSecond = d4;
        if (0.0d > d2 || d2 > 1.0d) {
            throw new IllegalArgumentException("Confidence must be between 0.0 and 1.0");
        }
        if (d3 <= 0.0d) {
            throw new IllegalArgumentException("Speed limit must be positive");
        }
        if (d4 != null && d4.doubleValue() <= 0.0d) {
            throw new IllegalArgumentException("Posted Max Speed limit must be positive");
        }
    }

    public /* synthetic */ SpeedLimit(long j2, double d2, double d3, Long l2, Long l3, Location location, List list, String str, Double d4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j2, d2, d3, l2, (i2 & 16) != 0 ? null : l3, (i2 & 32) != 0 ? null : location, (i2 & 64) != 0 ? null : list, (i2 & 128) != 0 ? null : str, (i2 & 256) != 0 ? null : d4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(GPSCoordinates$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SpeedLimit copy$default(SpeedLimit speedLimit, long j2, double d2, double d3, Long l2, Long l3, Location location, List list, String str, Double d4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = speedLimit.timestamp;
        }
        return speedLimit.copy(j2, (i2 & 2) != 0 ? speedLimit.confidence : d2, (i2 & 4) != 0 ? speedLimit.metersPerSecond : d3, (i2 & 8) != 0 ? speedLimit.segmentTransitClass : l2, (i2 & 16) != 0 ? speedLimit.segmentId : l3, (i2 & 32) != 0 ? speedLimit.location : location, (i2 & 64) != 0 ? speedLimit.segmentShape : list, (i2 & 128) != 0 ? speedLimit.datasetId : str, (i2 & 256) != 0 ? speedLimit.postedMaxSpeedMetersPerSecond : d4);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$speed_limit_service_public_release(SpeedLimit self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeLongElement(serialDesc, 0, self.timestamp);
        output.encodeDoubleElement(serialDesc, 1, self.confidence);
        output.encodeDoubleElement(serialDesc, 2, self.metersPerSecond);
        LongSerializer longSerializer = LongSerializer.INSTANCE;
        output.encodeNullableSerializableElement(serialDesc, 3, longSerializer, self.segmentTransitClass);
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.segmentId != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, longSerializer, self.segmentId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.location != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, Location$$serializer.INSTANCE, self.location);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.segmentShape != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, lazyArr[6].getValue(), self.segmentShape);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.datasetId != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, StringSerializer.INSTANCE, self.datasetId);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 8) && self.postedMaxSpeedMetersPerSecond == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 8, DoubleSerializer.INSTANCE, self.postedMaxSpeedMetersPerSecond);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getConfidence() {
        return this.confidence;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getMetersPerSecond() {
        return this.metersPerSecond;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getSegmentTransitClass() {
        return this.segmentTransitClass;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getSegmentId() {
        return this.segmentId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Location getLocation() {
        return this.location;
    }

    public final List<GPSCoordinates> component7() {
        return this.segmentShape;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getDatasetId() {
        return this.datasetId;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Double getPostedMaxSpeedMetersPerSecond() {
        return this.postedMaxSpeedMetersPerSecond;
    }

    public final SpeedLimit copy(long timestamp, double confidence, double metersPerSecond, Long segmentTransitClass, Long segmentId, Location location, List<GPSCoordinates> segmentShape, String datasetId, Double postedMaxSpeedMetersPerSecond) {
        return new SpeedLimit(timestamp, confidence, metersPerSecond, segmentTransitClass, segmentId, location, segmentShape, datasetId, postedMaxSpeedMetersPerSecond);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpeedLimit)) {
            return false;
        }
        SpeedLimit speedLimit = (SpeedLimit) other;
        return this.timestamp == speedLimit.timestamp && Double.compare(this.confidence, speedLimit.confidence) == 0 && Double.compare(this.metersPerSecond, speedLimit.metersPerSecond) == 0 && Intrinsics.areEqual(this.segmentTransitClass, speedLimit.segmentTransitClass) && Intrinsics.areEqual(this.segmentId, speedLimit.segmentId) && Intrinsics.areEqual(this.location, speedLimit.location) && Intrinsics.areEqual(this.segmentShape, speedLimit.segmentShape) && Intrinsics.areEqual(this.datasetId, speedLimit.datasetId) && Intrinsics.areEqual((Object) this.postedMaxSpeedMetersPerSecond, (Object) speedLimit.postedMaxSpeedMetersPerSecond);
    }

    public final double getConfidence() {
        return this.confidence;
    }

    public final String getDatasetId() {
        return this.datasetId;
    }

    public final Location getLocation() {
        return this.location;
    }

    public final double getMetersPerSecond() {
        return this.metersPerSecond;
    }

    public final Double getPostedMaxSpeedMetersPerSecond() {
        return this.postedMaxSpeedMetersPerSecond;
    }

    public final Long getSegmentId() {
        return this.segmentId;
    }

    public final List<GPSCoordinates> getSegmentShape() {
        return this.segmentShape;
    }

    public final Long getSegmentTransitClass() {
        return this.segmentTransitClass;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        int iM = ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.metersPerSecond, ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.confidence, Long.hashCode(this.timestamp) * 31, 31), 31);
        Long l2 = this.segmentTransitClass;
        int iHashCode = (iM + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.segmentId;
        int iHashCode2 = (iHashCode + (l3 == null ? 0 : l3.hashCode())) * 31;
        Location location = this.location;
        int iHashCode3 = (iHashCode2 + (location == null ? 0 : location.hashCode())) * 31;
        List<GPSCoordinates> list = this.segmentShape;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.datasetId;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        Double d2 = this.postedMaxSpeedMetersPerSecond;
        return iHashCode5 + (d2 != null ? d2.hashCode() : 0);
    }

    public String toString() {
        long j2 = this.timestamp;
        double d2 = this.confidence;
        double d3 = this.metersPerSecond;
        Long l2 = this.segmentTransitClass;
        Long l3 = this.segmentId;
        Location location = this.location;
        List<GPSCoordinates> list = this.segmentShape;
        String str = this.datasetId;
        Double d4 = this.postedMaxSpeedMetersPerSecond;
        StringBuilder sbM = CCMParameters$$ExternalSyntheticOutline0.m(j2, "SpeedLimit(timestamp=", ", confidence=");
        sbM.append(d2);
        FtsTableInfo$$ExternalSyntheticOutline0.m(d3, ", metersPerSecond=", ", segmentTransitClass=", sbM);
        sbM.append(l2);
        sbM.append(", segmentId=");
        sbM.append(l3);
        sbM.append(", location=");
        sbM.append(location);
        sbM.append(", segmentShape=");
        sbM.append(list);
        sbM.append(", datasetId=");
        sbM.append(str);
        sbM.append(", postedMaxSpeedMetersPerSecond=");
        sbM.append(d4);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
