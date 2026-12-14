package com.amazon.rabbit.itinerarycontract.tr;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.muxer.ByteBufferAllocator$$ExternalSyntheticLambda0;
import com.amazon.coral.annotation.Sensitive;
import com.amazon.rabbit.android.react.NativeModuleInitializer$$ExternalSyntheticLambda42;
import com.amazon.rabbit.coral.CoralJsonReader;
import com.amazon.rabbit.coral.JsonReaderException;
import com.amazon.rabbit.coral.runtime.Consumer;
import com.amazon.rabbit.coral.runtime.CoralGsonSupportKt;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.google.common.collect.Interner;
import com.google.common.collect.Interners;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Geocode.kt */
/* JADX INFO: loaded from: classes8.dex */
@JsonAdapter(nullSafe = false, value = AdapterFactory.class)
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0004\u0018\u0019\u001a\u001bB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0014\u001a\u00020\u000bH\u0016J\u0006\u0010\u0015\u001a\u00020\u0000J\b\u0010\u0016\u001a\u00020\u0017H\u0016R\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u0004\n\u0002\u0010\fR\u0014\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0004\n\u0002\u0010\u000eR\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/itinerarycontract/tr/Geocode;", "", "builder", "Lcom/amazon/rabbit/itinerarycontract/tr/Geocode$Builder;", "(Lcom/amazon/rabbit/itinerarycontract/tr/Geocode$Builder;)V", "confidence", "Lcom/amazon/rabbit/itinerarycontract/tr/GeocodeConfidence;", "latitude", "", "longitude", "scope", "", "Ljava/lang/Integer;", "tolerance", "Ljava/lang/Double;", "type", "Lcom/amazon/rabbit/itinerarycontract/tr/GeocodeType;", "equals", "", "other", "hashCode", "intern", "toString", "", "Adapter", "AdapterFactory", "Builder", "Companion", "RabbitOnRoadCoralClients-Kotlin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class Geocode {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Interner<Geocode> cache;
    public final GeocodeConfidence confidence;

    @Sensitive
    public final double latitude;

    @Sensitive
    public final double longitude;
    public final Integer scope;
    public final Double tolerance;
    public final GeocodeType type;

    /* JADX INFO: compiled from: Geocode.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u001a\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002H\u0016R \u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/itinerarycontract/tr/Geocode$Adapter;", "Lcom/google/gson/TypeAdapter;", "Lcom/amazon/rabbit/itinerarycontract/tr/Geocode;", "gson", "Lcom/google/gson/Gson;", "(Lcom/google/gson/Gson;)V", "dedupeContexts", "", "", "", "geocodeConfidenceTypeAdapter", "Lcom/amazon/rabbit/itinerarycontract/tr/GeocodeConfidence;", "geocodeTypeTypeAdapter", "Lcom/amazon/rabbit/itinerarycontract/tr/GeocodeType;", "read", "reader", "Lcom/google/gson/stream/JsonReader;", "write", "", "writer", "Lcom/google/gson/stream/JsonWriter;", "value", "RabbitOnRoadCoralClients-Kotlin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Adapter extends TypeAdapter<Geocode> {
        private final Map<Object, List<Geocode>> dedupeContexts;
        private final TypeAdapter<GeocodeConfidence> geocodeConfidenceTypeAdapter;
        private final TypeAdapter<GeocodeType> geocodeTypeTypeAdapter;

        public Adapter(Gson gson) {
            Intrinsics.checkNotNullParameter(gson, "gson");
            Map<Object, List<Geocode>> mapSynchronizedMap = Collections.synchronizedMap(new WeakHashMap());
            Intrinsics.checkNotNullExpressionValue(mapSynchronizedMap, "synchronizedMap(WeakHashMap<Any, T>())");
            this.dedupeContexts = mapSynchronizedMap;
            Type type = new TypeToken<GeocodeConfidence>() { // from class: com.amazon.rabbit.itinerarycontract.tr.Geocode$Adapter$special$$inlined$adapter$1
            }.getType();
            Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
            TypeAdapter<GeocodeConfidence> adapter = gson.getAdapter(TypeToken.get(CoralGsonSupportKt.removeTypeBounds(type)));
            Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.google.gson.TypeAdapter<T of com.amazon.rabbit.coral.runtime.CoralGsonSupportKt.adapter>");
            this.geocodeConfidenceTypeAdapter = adapter;
            Type type2 = new TypeToken<GeocodeType>() { // from class: com.amazon.rabbit.itinerarycontract.tr.Geocode$Adapter$special$$inlined$adapter$2
            }.getType();
            Intrinsics.checkNotNullExpressionValue(type2, "object : TypeToken<T>() {}.type");
            TypeAdapter<GeocodeType> adapter2 = gson.getAdapter(TypeToken.get(CoralGsonSupportKt.removeTypeBounds(type2)));
            Intrinsics.checkNotNull(adapter2, "null cannot be cast to non-null type com.google.gson.TypeAdapter<T of com.amazon.rabbit.coral.runtime.CoralGsonSupportKt.adapter>");
            this.geocodeTypeTypeAdapter = adapter2;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.gson.TypeAdapter
        public Geocode read(JsonReader reader) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Geocode geocode = null;
            Object[] objArr = 0;
            if (reader.peek() == JsonToken.NULL) {
                reader.nextNull();
                return null;
            }
            CoralJsonReader coralJsonReader = reader instanceof CoralJsonReader ? (CoralJsonReader) reader : null;
            JsonReader baseReader = coralJsonReader != null ? coralJsonReader.getBaseReader() : null;
            if (baseReader == null) {
                baseReader = reader;
            }
            Map<Object, List<Geocode>> map = this.dedupeContexts;
            List<Geocode> arrayList = map.get(baseReader);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                map.put(baseReader, arrayList);
            }
            List<Geocode> list = arrayList;
            if (reader.peek() == JsonToken.NUMBER) {
                return list.get(reader.nextInt());
            }
            Builder builder = new Builder(geocode, 1, objArr == true ? 1 : 0);
            reader.beginObject();
            while (reader.hasNext()) {
                try {
                    String strNextName = reader.nextName();
                    if (reader.peek() == JsonToken.NULL) {
                        reader.nextNull();
                    } else {
                        if (strNextName != null) {
                            try {
                                switch (strNextName.hashCode()) {
                                    case -1439978388:
                                        if (strNextName.equals("latitude")) {
                                            builder.latitude = Double.valueOf(reader.nextDouble());
                                        }
                                        break;
                                    case 3575610:
                                        if (strNextName.equals("type")) {
                                            builder.type = this.geocodeTypeTypeAdapter.read(reader);
                                        }
                                        break;
                                    case 109264468:
                                        if (strNextName.equals("scope")) {
                                            builder.scope = Integer.valueOf(reader.nextInt());
                                        }
                                        break;
                                    case 137365935:
                                        if (strNextName.equals("longitude")) {
                                            builder.longitude = Double.valueOf(reader.nextDouble());
                                        }
                                        break;
                                    case 829251210:
                                        if (strNextName.equals("confidence")) {
                                            builder.confidence = this.geocodeConfidenceTypeAdapter.read(reader);
                                        }
                                        break;
                                    case 1033072653:
                                        if (strNextName.equals("tolerance")) {
                                            builder.tolerance = Double.valueOf(reader.nextDouble());
                                        }
                                        break;
                                    default:
                                        break;
                                }
                            } catch (IllegalArgumentException e2) {
                                CoralGsonSupportKt.getLogger().log("failed to parse Geocode." + strNextName, e2);
                            }
                        }
                        reader.skipValue();
                    }
                } catch (JsonReaderException e3) {
                    e3.addObjectDesc(builder.toString());
                    throw e3;
                } catch (IllegalStateException e4) {
                    throw new JsonReaderException(e4, builder.toString());
                }
            }
            reader.endObject();
            Geocode geocodeBuild = builder.build();
            list.add(geocodeBuild);
            return geocodeBuild;
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter writer, Geocode value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            if (value == null) {
                writer.nullValue();
                return;
            }
            Map<Object, List<Geocode>> map = this.dedupeContexts;
            List<Geocode> arrayList = map.get(writer);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                map.put(writer, arrayList);
            }
            List<Geocode> list = arrayList;
            int iLastIndexOf = list.lastIndexOf(value);
            if (iLastIndexOf != -1) {
                writer.value(Integer.valueOf(iLastIndexOf));
                return;
            }
            list.add(value);
            writer.beginObject();
            writer.name("confidence");
            this.geocodeConfidenceTypeAdapter.write(writer, value.confidence);
            writer.name("latitude");
            writer.value(value.latitude);
            writer.name("longitude");
            writer.value(value.longitude);
            writer.name("scope");
            writer.value(value.scope);
            writer.name("tolerance");
            writer.value(value.tolerance);
            writer.name("type");
            this.geocodeTypeTypeAdapter.write(writer, value.type);
            writer.endObject();
        }
    }

    /* JADX INFO: compiled from: Geocode.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J,\u0010\u0003\u001a\n\u0012\u0004\u0012\u0002H\u0005\u0018\u00010\u0004\"\u0004\b\u0000\u0010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00050\tH\u0016¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/itinerarycontract/tr/Geocode$AdapterFactory;", "Lcom/google/gson/TypeAdapterFactory;", "()V", "create", "Lcom/google/gson/TypeAdapter;", ExifInterface.GPS_DIRECTION_TRUE, "gson", "Lcom/google/gson/Gson;", "type", "Lcom/google/gson/reflect/TypeToken;", "RabbitOnRoadCoralClients-Kotlin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class AdapterFactory implements TypeAdapterFactory {
        @Override // com.google.gson.TypeAdapterFactory
        public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
            if (Intrinsics.areEqual(type, NativeModuleInitializer$$ExternalSyntheticLambda42.m(gson, "gson", type, "type", Geocode.class))) {
                return new Adapter(gson);
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: Geocode.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0011\u001a\u00020\u0003J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006J\u0015\u0010\u0015\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\u0016J\u0010\u0010\u001b\u001a\u00020\u00002\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010R\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\tR\u0016\u0010\n\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\tR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\rR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\tR\u0014\u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/itinerarycontract/tr/Geocode$Builder;", "", "from", "Lcom/amazon/rabbit/itinerarycontract/tr/Geocode;", "(Lcom/amazon/rabbit/itinerarycontract/tr/Geocode;)V", "confidence", "Lcom/amazon/rabbit/itinerarycontract/tr/GeocodeConfidence;", "latitude", "", "Ljava/lang/Double;", "longitude", "scope", "", "Ljava/lang/Integer;", "tolerance", "type", "Lcom/amazon/rabbit/itinerarycontract/tr/GeocodeType;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "toString", "", "withConfidence", "withLatitude", "(Ljava/lang/Double;)Lcom/amazon/rabbit/itinerarycontract/tr/Geocode$Builder;", "withLongitude", "withScope", "(Ljava/lang/Integer;)Lcom/amazon/rabbit/itinerarycontract/tr/Geocode$Builder;", "withTolerance", "withType", "RabbitOnRoadCoralClients-Kotlin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Builder {
        public GeocodeConfidence confidence;
        public Double latitude;
        public Double longitude;
        public Integer scope;
        public Double tolerance;
        public GeocodeType type;

        /* JADX WARN: Multi-variable type inference failed */
        public Builder() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public Builder(Geocode geocode) {
            this.confidence = geocode != null ? geocode.confidence : null;
            this.latitude = geocode != null ? Double.valueOf(geocode.latitude) : null;
            this.longitude = geocode != null ? Double.valueOf(geocode.longitude) : null;
            this.tolerance = geocode != null ? geocode.tolerance : null;
            this.scope = geocode != null ? geocode.scope : null;
            this.type = geocode != null ? geocode.type : null;
        }

        public /* synthetic */ Builder(Geocode geocode, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : geocode);
        }

        public final Geocode build() {
            return new Geocode(this).intern();
        }

        public String toString() {
            return "Geocode(confidence=" + this.confidence + ", latitude=██, longitude=██, scope=" + this.scope + ", tolerance=" + this.tolerance + ", type=" + this.type + ')';
        }

        public final Builder withConfidence(GeocodeConfidence confidence) {
            this.confidence = confidence;
            return this;
        }

        public final Builder withLatitude(Double latitude) {
            this.latitude = latitude;
            return this;
        }

        public final Builder withLongitude(Double longitude) {
            this.longitude = longitude;
            return this;
        }

        public final Builder withScope(Integer scope) {
            this.scope = scope;
            return this;
        }

        public final Builder withTolerance(Double tolerance) {
            this.tolerance = tolerance;
            return this;
        }

        public final Builder withType(GeocodeType type) {
            this.type = type;
            return this;
        }
    }

    /* JADX INFO: compiled from: Geocode.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\n\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0086\bø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\n\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\fH\u0007¢\u0006\u0004\b\n\u0010\u000eR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/itinerarycontract/tr/Geocode$Companion;", "", "<init>", "()V", "Lcom/amazon/rabbit/itinerarycontract/tr/Geocode;", "copy", "Lkotlin/Function1;", "Lcom/amazon/rabbit/itinerarycontract/tr/Geocode$Builder;", "", "block", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "(Lcom/amazon/rabbit/itinerarycontract/tr/Geocode;Lkotlin/jvm/functions/Function1;)Lcom/amazon/rabbit/itinerarycontract/tr/Geocode;", "Lcom/amazon/rabbit/coral/runtime/Consumer;", "consumer", "(Lcom/amazon/rabbit/itinerarycontract/tr/Geocode;Lcom/amazon/rabbit/coral/runtime/Consumer;)Lcom/amazon/rabbit/itinerarycontract/tr/Geocode;", "Lcom/google/common/collect/Interner;", "cache", "Lcom/google/common/collect/Interner;", "RabbitOnRoadCoralClients-Kotlin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Geocode build$default(Companion companion, Geocode geocode, Consumer consumer, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                geocode = null;
            }
            return companion.build(geocode, (Consumer<Builder>) consumer);
        }

        public static /* synthetic */ Geocode build$default(Companion companion, Geocode geocode, Function1 block, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                geocode = null;
            }
            Intrinsics.checkNotNullParameter(block, "block");
            Builder builder = new Builder(geocode);
            block.invoke(builder);
            return builder.build();
        }

        @JvmStatic
        public final Geocode build(Consumer<Builder> consumer) {
            Intrinsics.checkNotNullParameter(consumer, "consumer");
            return build$default(this, (Geocode) null, consumer, 1, (Object) null);
        }

        @JvmStatic
        public final Geocode build(Geocode copy, Consumer<Builder> consumer) {
            Intrinsics.checkNotNullParameter(consumer, "consumer");
            Builder builder = new Builder(copy);
            consumer.accept(builder);
            return builder.build();
        }

        public final Geocode build(Geocode copy, Function1<? super Builder, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            Builder builder = new Builder(copy);
            block.invoke(builder);
            return builder.build();
        }
    }

    static {
        Interner<Geocode> internerNewWeakInterner = Interners.newWeakInterner();
        Intrinsics.checkNotNullExpressionValue(internerNewWeakInterner, "newWeakInterner()");
        cache = internerNewWeakInterner;
    }

    public Geocode(Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.confidence = builder.confidence;
        Double d2 = builder.latitude;
        this.latitude = d2 != null ? d2.doubleValue() : 0.0d;
        Double d3 = builder.longitude;
        this.longitude = d3 != null ? d3.doubleValue() : 0.0d;
        this.tolerance = builder.tolerance;
        this.scope = builder.scope;
        this.type = builder.type;
    }

    @JvmStatic
    public static final Geocode build(Consumer<Builder> consumer) {
        return INSTANCE.build(consumer);
    }

    @JvmStatic
    public static final Geocode build(Geocode geocode, Consumer<Builder> consumer) {
        return INSTANCE.build(geocode, consumer);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!Intrinsics.areEqual(Geocode.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.itinerarycontract.tr.Geocode");
        Geocode geocode = (Geocode) other;
        return this.confidence == geocode.confidence && this.latitude == geocode.latitude && this.longitude == geocode.longitude && Intrinsics.areEqual(this.scope, geocode.scope) && Intrinsics.areEqual(this.tolerance, geocode.tolerance) && this.type == geocode.type;
    }

    public int hashCode() {
        GeocodeConfidence geocodeConfidence = this.confidence;
        int iM = ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.longitude, ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.latitude, (geocodeConfidence != null ? geocodeConfidence.hashCode() : 0) * 31, 31), 31);
        Integer num = this.scope;
        int iHashCode = (iM + (num != null ? num.hashCode() : 0)) * 31;
        Double d2 = this.tolerance;
        int iHashCode2 = (iHashCode + (d2 != null ? d2.hashCode() : 0)) * 31;
        GeocodeType geocodeType = this.type;
        return iHashCode2 + (geocodeType != null ? geocodeType.hashCode() : 0);
    }

    public final Geocode intern() {
        Geocode geocodeIntern = cache.intern(this);
        Intrinsics.checkNotNullExpressionValue(geocodeIntern, "cache.intern(this)");
        return geocodeIntern;
    }

    public String toString() {
        return "Geocode(confidence=" + this.confidence + ", latitude=██, longitude=██, scope=" + this.scope + ", tolerance=" + this.tolerance + ", type=" + this.type + ')';
    }
}
