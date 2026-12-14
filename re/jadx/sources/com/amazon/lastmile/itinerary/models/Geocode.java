package com.amazon.lastmile.itinerary.models;

import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import androidx.fragment.app.BackStackRecord$$ExternalSyntheticOutline0;
import androidx.media3.muxer.ByteBufferAllocator$$ExternalSyntheticLambda0;
import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: Geocode.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 -2\u00020\u0001:\u0002,-B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bBE\b\u0010\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u000fJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\tHÆ\u0003J;\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0014\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010!\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\"\u001a\u00020#HÖ\u0081\u0004J%\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00002\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0001¢\u0006\u0002\b+R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006."}, d2 = {"Lcom/amazon/lastmile/itinerary/models/Geocode;", "", "latitude", "", "longitude", "geocodeConfidence", "Lcom/amazon/lastmile/itinerary/models/GeocodeConfidence;", "tolerance", "scope", "", "<init>", "(DDLcom/amazon/lastmile/itinerary/models/GeocodeConfidence;DI)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IDDLcom/amazon/lastmile/itinerary/models/GeocodeConfidence;DILkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getLatitude", "()D", "getLongitude", "getGeocodeConfidence", "()Lcom/amazon/lastmile/itinerary/models/GeocodeConfidence;", "getTolerance", "getScope", "()I", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$itinerary_models_public_release", "$serializer", "Companion", "itinerary-models-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class Geocode {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final GeocodeConfidence geocodeConfidence;
    private final double latitude;
    private final double longitude;
    private final int scope;
    private final double tolerance;

    /* JADX INFO: compiled from: Geocode.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/amazon/lastmile/itinerary/models/Geocode$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/amazon/lastmile/itinerary/models/Geocode;", "itinerary-models-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<Geocode> serializer() {
            return Geocode$$serializer.INSTANCE;
        }
    }

    public Geocode(double d2, double d3, GeocodeConfidence geocodeConfidence, double d4, int i2) {
        Intrinsics.checkNotNullParameter(geocodeConfidence, "geocodeConfidence");
        this.latitude = d2;
        this.longitude = d3;
        this.geocodeConfidence = geocodeConfidence;
        this.tolerance = d4;
        this.scope = i2;
    }

    public /* synthetic */ Geocode(int i2, double d2, double d3, GeocodeConfidence geocodeConfidence, double d4, int i3, SerializationConstructorMarker serializationConstructorMarker) {
        if (31 != (i2 & 31)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 31, Geocode$$serializer.INSTANCE.getDescriptor());
        }
        this.latitude = d2;
        this.longitude = d3;
        this.geocodeConfidence = geocodeConfidence;
        this.tolerance = d4;
        this.scope = i3;
    }

    public static /* synthetic */ Geocode copy$default(Geocode geocode, double d2, double d3, GeocodeConfidence geocodeConfidence, double d4, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            d2 = geocode.latitude;
        }
        double d5 = d2;
        if ((i3 & 2) != 0) {
            d3 = geocode.longitude;
        }
        double d6 = d3;
        if ((i3 & 4) != 0) {
            geocodeConfidence = geocode.geocodeConfidence;
        }
        return geocode.copy(d5, d6, geocodeConfidence, (i3 & 8) != 0 ? geocode.tolerance : d4, (i3 & 16) != 0 ? geocode.scope : i2);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$itinerary_models_public_release(Geocode self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeDoubleElement(serialDesc, 0, self.latitude);
        output.encodeDoubleElement(serialDesc, 1, self.longitude);
        output.encodeSerializableElement(serialDesc, 2, GeocodeConfidenceSerializer.INSTANCE, self.geocodeConfidence);
        output.encodeDoubleElement(serialDesc, 3, self.tolerance);
        output.encodeIntElement(serialDesc, 4, self.scope);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getLatitude() {
        return this.latitude;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getLongitude() {
        return this.longitude;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final GeocodeConfidence getGeocodeConfidence() {
        return this.geocodeConfidence;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getTolerance() {
        return this.tolerance;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getScope() {
        return this.scope;
    }

    public final Geocode copy(double latitude, double longitude, GeocodeConfidence geocodeConfidence, double tolerance, int scope) {
        Intrinsics.checkNotNullParameter(geocodeConfidence, "geocodeConfidence");
        return new Geocode(latitude, longitude, geocodeConfidence, tolerance, scope);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Geocode)) {
            return false;
        }
        Geocode geocode = (Geocode) other;
        return Double.compare(this.latitude, geocode.latitude) == 0 && Double.compare(this.longitude, geocode.longitude) == 0 && this.geocodeConfidence == geocode.geocodeConfidence && Double.compare(this.tolerance, geocode.tolerance) == 0 && this.scope == geocode.scope;
    }

    public final GeocodeConfidence getGeocodeConfidence() {
        return this.geocodeConfidence;
    }

    public final double getLatitude() {
        return this.latitude;
    }

    public final double getLongitude() {
        return this.longitude;
    }

    public final int getScope() {
        return this.scope;
    }

    public final double getTolerance() {
        return this.tolerance;
    }

    public int hashCode() {
        return Integer.hashCode(this.scope) + ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.tolerance, (this.geocodeConfidence.hashCode() + ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.longitude, Double.hashCode(this.latitude) * 31, 31)) * 31, 31);
    }

    public String toString() {
        double d2 = this.latitude;
        double d3 = this.longitude;
        GeocodeConfidence geocodeConfidence = this.geocodeConfidence;
        double d4 = this.tolerance;
        int i2 = this.scope;
        StringBuilder sbM = BackStackRecord$$ExternalSyntheticOutline0.m(d2, "Geocode(latitude=", ", longitude=");
        sbM.append(d3);
        sbM.append(", geocodeConfidence=");
        sbM.append(geocodeConfidence);
        FtsTableInfo$$ExternalSyntheticOutline0.m(d4, ", tolerance=", ", scope=", sbM);
        return ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, i2, sbM);
    }
}
