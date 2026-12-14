package com.amazon.rabbit.android.data.ptrs.model.trlocation;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.itinerary.util.JsonUtils;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.transportstops.model.GeocodeConfidence;
import com.amazon.transportstops.model.GeocodeType;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.collect.Lists;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.google.gson.internal.bind.TreeTypeAdapter;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class Geocode implements Parcelable {
    private static final String CONFIDENCE = "confidence";
    private static final String LATITUDE = "latitude";
    private static final String LONGITUDE = "longitude";
    private static final String SCOPE = "scope";
    private static final String TOLERANCE = "tolerance";
    private static final String TYPE = "type";
    public final String geocodeConfidence;
    public final String geocodeType;
    public final Double latitude;
    public final Double longitude;
    public final int scope;
    public final double tolerance;
    public static final double UNKNOWN_TOLERANCE = com.amazon.transportstops.model.Geocode.UNKNOWN_TOLERANCE.doubleValue();
    public static final Parcelable.Creator<Geocode> CREATOR = new GeocodeCreator(0);

    public static class CoralJSONDeserializer implements JsonDeserializer<Geocode> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.JsonDeserializer
        public Geocode deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
            JsonObject asJsonObject = jsonElement.getAsJsonObject();
            return new Geocode(JsonUtils.optionalString(asJsonObject, Geocode.CONFIDENCE), JsonUtils.optionalDouble(asJsonObject, "latitude"), JsonUtils.optionalDouble(asJsonObject, "longitude"), JsonUtils.optionalString(asJsonObject, "type"), JsonUtils.optionalDoubleWithDefault(asJsonObject, Geocode.TOLERANCE, Double.valueOf(Geocode.UNKNOWN_TOLERANCE)).doubleValue(), JsonUtils.optionalIntWithDefault(asJsonObject, Geocode.SCOPE, -1));
        }
    }

    public static class CoralJSONSerializer implements JsonSerializer<Geocode> {
        @Override // com.google.gson.JsonSerializer
        public JsonElement serialize(Geocode geocode, Type type, JsonSerializationContext jsonSerializationContext) {
            JsonObject jsonObject = new JsonObject();
            TreeTypeAdapter.GsonContextImpl gsonContextImpl = (TreeTypeAdapter.GsonContextImpl) jsonSerializationContext;
            jsonObject.add(Geocode.CONFIDENCE, gsonContextImpl.serialize(geocode.geocodeConfidence));
            jsonObject.add("type", gsonContextImpl.serialize(geocode.geocodeType));
            jsonObject.add("latitude", gsonContextImpl.serialize(geocode.latitude));
            jsonObject.add("longitude", gsonContextImpl.serialize(geocode.latitude));
            jsonObject.add(Geocode.TOLERANCE, gsonContextImpl.serialize(Double.valueOf(geocode.tolerance)));
            jsonObject.add(Geocode.SCOPE, gsonContextImpl.serialize(Integer.valueOf(geocode.scope)));
            return jsonObject;
        }
    }

    public static class GeocodeCreator implements Parcelable.Creator<Geocode> {
        private GeocodeCreator() {
        }

        public /* synthetic */ GeocodeCreator(int i2) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Geocode createFromParcel(Parcel parcel) {
            return Geocode.fromParcel(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Geocode[] newArray(int i2) {
            return new Geocode[i2];
        }
    }

    public Geocode(String str, Double d2, Double d3, String str2) {
        this(str, d2, d3, str2, UNKNOWN_TOLERANCE, -1);
    }

    public Geocode(String str, Double d2, Double d3, String str2, double d4, int i2) {
        this.geocodeConfidence = (String) Preconditions.checkNotNull(str, "geocodeConfidence");
        this.latitude = (Double) Preconditions.checkNotNull(d2, "latitude");
        this.longitude = (Double) Preconditions.checkNotNull(d3, "longitude");
        this.geocodeType = str2;
        this.tolerance = d4;
        this.scope = i2;
    }

    public static Geocode fromLatitudeLongitude(double d2, double d3) {
        return new Geocode(GeocodeConfidence.HIGH, Double.valueOf(d2), Double.valueOf(d3), GeocodeType.CENTROID);
    }

    public static Geocode fromLatitudeLongitude(double d2, double d3, double d4) {
        return new Geocode(GeocodeConfidence.HIGH, Double.valueOf(d2), Double.valueOf(d3), GeocodeType.CENTROID, d4, -1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Geocode fromParcel(Parcel parcel) {
        return new Geocode(parcel.readString(), Double.valueOf(parcel.readDouble()), Double.valueOf(parcel.readDouble()), parcel.readString(), parcel.readDouble(), parcel.readInt());
    }

    public static Geocode fromServiceModel(com.amazon.rabbit.itinerarycontract.tr.Geocode geocode) {
        com.amazon.rabbit.itinerarycontract.tr.GeocodeConfidence geocodeConfidence = geocode.confidence;
        String value = geocodeConfidence != null ? geocodeConfidence.getValue() : GeocodeConfidence.LOW;
        Double dValueOf = Double.valueOf(geocode.latitude);
        Double dValueOf2 = Double.valueOf(geocode.longitude);
        com.amazon.rabbit.itinerarycontract.tr.GeocodeType geocodeType = geocode.type;
        return new Geocode(value, dValueOf, dValueOf2, geocodeType != null ? geocodeType.getValue() : "unknown", ((Double) MoreObjects.firstNonNull(geocode.tolerance, Double.valueOf(UNKNOWN_TOLERANCE))).doubleValue(), ((Integer) MoreObjects.firstNonNull(geocode.scope, -1)).intValue());
    }

    public static List<Geocode> fromServiceModel(List<com.amazon.rabbit.itinerarycontract.tr.Geocode> list) {
        ArrayList arrayListNewArrayListWithCapacity = Lists.newArrayListWithCapacity(list.size());
        Iterator<com.amazon.rabbit.itinerarycontract.tr.Geocode> it = list.iterator();
        while (it.hasNext()) {
            arrayListNewArrayListWithCapacity.add(fromServiceModel(it.next()));
        }
        return arrayListNewArrayListWithCapacity;
    }

    public static Geocode fromServiceModelWithDefaultType(com.amazon.rabbit.itinerarycontract.tr.Geocode geocode) {
        com.amazon.rabbit.itinerarycontract.tr.GeocodeType geocodeType = geocode.type;
        if (geocodeType == com.amazon.rabbit.itinerarycontract.tr.GeocodeType.UNKNOWN || geocodeType == null) {
            geocodeType = com.amazon.rabbit.itinerarycontract.tr.GeocodeType.CENTROID;
        }
        com.amazon.rabbit.itinerarycontract.tr.GeocodeConfidence geocodeConfidence = geocode.confidence;
        return new Geocode(geocodeConfidence != null ? geocodeConfidence.getValue() : GeocodeConfidence.LOW, Double.valueOf(geocode.latitude), Double.valueOf(geocode.longitude), geocodeType.getValue(), ((Double) MoreObjects.firstNonNull(geocode.tolerance, Double.valueOf(UNKNOWN_TOLERANCE))).doubleValue(), ((Integer) MoreObjects.firstNonNull(geocode.scope, -1)).intValue());
    }

    public static Geocode fromStopsLibraryGeocode(com.amazon.transportstops.model.Geocode geocode) {
        return new Geocode(geocode.getConfidence(), Double.valueOf(geocode.getLatitude()), Double.valueOf(geocode.getLongitude()), geocode.getType(), geocode.getTolerance(), geocode.getScope());
    }

    public static List<Geocode> fromStopsLibraryGeocodes(List<com.amazon.transportstops.model.Geocode> list) {
        ArrayList arrayListNewArrayListWithCapacity = Lists.newArrayListWithCapacity(list.size());
        Iterator<com.amazon.transportstops.model.Geocode> it = list.iterator();
        while (it.hasNext()) {
            arrayListNewArrayListWithCapacity.add(fromStopsLibraryGeocode(it.next()));
        }
        return arrayListNewArrayListWithCapacity;
    }

    public boolean canEqual(Object obj) {
        return obj instanceof Geocode;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Geocode)) {
            return false;
        }
        Geocode geocode = (Geocode) obj;
        if (!geocode.canEqual(this) || Double.compare(this.tolerance, geocode.tolerance) != 0 || this.scope != geocode.scope) {
            return false;
        }
        Double d2 = this.latitude;
        Double d3 = geocode.latitude;
        if (d2 != null ? !d2.equals(d3) : d3 != null) {
            return false;
        }
        Double d4 = this.longitude;
        Double d5 = geocode.longitude;
        if (d4 != null ? !d4.equals(d5) : d5 != null) {
            return false;
        }
        String str = this.geocodeConfidence;
        String str2 = geocode.geocodeConfidence;
        if (str != null ? !str.equals(str2) : str2 != null) {
            return false;
        }
        String str3 = this.geocodeType;
        String str4 = geocode.geocodeType;
        return str3 != null ? str3.equals(str4) : str4 == null;
    }

    public int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.tolerance);
        int i2 = ((((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32))) + 59) * 59) + this.scope;
        Double d2 = this.latitude;
        int iHashCode = (i2 * 59) + (d2 == null ? 43 : d2.hashCode());
        Double d3 = this.longitude;
        int iHashCode2 = (iHashCode * 59) + (d3 == null ? 43 : d3.hashCode());
        String str = this.geocodeConfidence;
        int i3 = iHashCode2 * 59;
        int iHashCode3 = str == null ? 43 : str.hashCode();
        String str2 = this.geocodeType;
        return ((i3 + iHashCode3) * 59) + (str2 != null ? str2.hashCode() : 43);
    }

    public com.amazon.transportstops.model.Geocode toStopsLibraryGeocode() {
        return new com.amazon.transportstops.model.Geocode(this.geocodeConfidence, this.latitude.doubleValue(), this.longitude.doubleValue(), this.geocodeType, this.tolerance, this.scope);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Geocode(geocodeConfidence=");
        sb.append(this.geocodeConfidence);
        sb.append(", latitude=");
        sb.append(this.latitude);
        sb.append(", longitude=");
        sb.append(this.longitude);
        sb.append(", geocodeType=");
        sb.append(this.geocodeType);
        sb.append(", tolerance=");
        sb.append(this.tolerance);
        sb.append(", scope=");
        return ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, this.scope, sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.geocodeConfidence);
        parcel.writeDouble(this.latitude.doubleValue());
        parcel.writeDouble(this.longitude.doubleValue());
        parcel.writeString(this.geocodeType);
        parcel.writeDouble(this.tolerance);
        parcel.writeInt(this.scope);
    }
}
