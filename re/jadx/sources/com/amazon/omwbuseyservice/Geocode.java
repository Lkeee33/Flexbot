package com.amazon.omwbuseyservice;

import a.a$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface;
import com.amazon.coral.annotation.Sensitive;
import com.amazon.rabbit.coral.JsonReaderException;
import com.amazon.rabbit.coral.runtime.Consumer;
import com.amazon.rabbit.coral.runtime.CoralGsonSupportKt;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Geocode.kt */
/* JADX INFO: loaded from: classes26.dex */
@JsonAdapter(nullSafe = false, value = AdapterFactory.class)
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0004\u000f\u0010\u0011\u0012B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016R\u0010\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/amazon/omwbuseyservice/Geocode;", "", "builder", "Lcom/amazon/omwbuseyservice/Geocode$Builder;", "(Lcom/amazon/omwbuseyservice/Geocode$Builder;)V", "latitude", "", "longitude", "equals", "", "other", "hashCode", "", "toString", "", "Adapter", "AdapterFactory", "Builder", "Companion", "RabbitAndroidCoralClients_release"}, k = 1, mv = {1, 1, 16})
public final class Geocode {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Sensitive
    public final double latitude;

    @Sensitive
    public final double longitude;

    /* JADX INFO: compiled from: Geocode.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u001a\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u000e"}, d2 = {"Lcom/amazon/omwbuseyservice/Geocode$Adapter;", "Lcom/google/gson/TypeAdapter;", "Lcom/amazon/omwbuseyservice/Geocode;", "gson", "Lcom/google/gson/Gson;", "(Lcom/google/gson/Gson;)V", "read", "reader", "Lcom/google/gson/stream/JsonReader;", "write", "", "writer", "Lcom/google/gson/stream/JsonWriter;", "value", "RabbitAndroidCoralClients_release"}, k = 1, mv = {1, 1, 16})
    public static final class Adapter extends TypeAdapter<Geocode> {
        public Adapter(Gson gson) {
            Intrinsics.checkParameterIsNotNull(gson, "gson");
        }

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.gson.TypeAdapter
        public Geocode read(JsonReader reader) throws IOException {
            Intrinsics.checkParameterIsNotNull(reader, "reader");
            Geocode geocode = null;
            Object[] objArr = 0;
            if (reader.peek() == JsonToken.NULL) {
                reader.nextNull();
                return null;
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
                                int iHashCode = strNextName.hashCode();
                                if (iHashCode != -1439978388) {
                                    if (iHashCode == 137365935 && strNextName.equals("longitude")) {
                                        builder.longitude = Double.valueOf(reader.nextDouble());
                                    }
                                } else if (strNextName.equals("latitude")) {
                                    builder.latitude = Double.valueOf(reader.nextDouble());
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
            return builder.build();
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter writer, Geocode value) throws IOException {
            Intrinsics.checkParameterIsNotNull(writer, "writer");
            if (value == null) {
                writer.nullValue();
                return;
            }
            writer.beginObject();
            writer.name("latitude");
            writer.value(value.latitude);
            writer.name("longitude");
            writer.value(value.longitude);
            writer.endObject();
        }
    }

    /* JADX INFO: compiled from: Geocode.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J,\u0010\u0003\u001a\n\u0012\u0004\u0012\u0002H\u0005\u0018\u00010\u0004\"\u0004\b\u0000\u0010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00050\tH\u0016¨\u0006\n"}, d2 = {"Lcom/amazon/omwbuseyservice/Geocode$AdapterFactory;", "Lcom/google/gson/TypeAdapterFactory;", "()V", "create", "Lcom/google/gson/TypeAdapter;", ExifInterface.GPS_DIRECTION_TRUE, "gson", "Lcom/google/gson/Gson;", "type", "Lcom/google/gson/reflect/TypeToken;", "RabbitAndroidCoralClients_release"}, k = 1, mv = {1, 1, 16})
    public static final class AdapterFactory implements TypeAdapterFactory {
        @Override // com.google.gson.TypeAdapterFactory
        public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
            if (Intrinsics.areEqual(type, a$$ExternalSyntheticOutline0.m(gson, "gson", type, "type", Geocode.class))) {
                return new Adapter(gson);
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: Geocode.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\t\u001a\u00020\u0003J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0015\u0010\f\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\rR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\u0007R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/amazon/omwbuseyservice/Geocode$Builder;", "", "from", "Lcom/amazon/omwbuseyservice/Geocode;", "(Lcom/amazon/omwbuseyservice/Geocode;)V", "latitude", "", "Ljava/lang/Double;", "longitude", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "toString", "", "withLatitude", "(Ljava/lang/Double;)Lcom/amazon/omwbuseyservice/Geocode$Builder;", "withLongitude", "RabbitAndroidCoralClients_release"}, k = 1, mv = {1, 1, 16})
    public static final class Builder {
        public Double latitude;
        public Double longitude;

        /* JADX WARN: Multi-variable type inference failed */
        public Builder() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public Builder(Geocode geocode) {
            this.latitude = geocode != null ? Double.valueOf(geocode.latitude) : null;
            this.longitude = geocode != null ? Double.valueOf(geocode.longitude) : null;
        }

        public /* synthetic */ Builder(Geocode geocode, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : geocode);
        }

        public final Geocode build() {
            return new Geocode(this);
        }

        public String toString() {
            return "Geocode(latitude=██, longitude=██)";
        }

        public final Builder withLatitude(Double latitude) {
            this.latitude = latitude;
            return this;
        }

        public final Builder withLongitude(Double longitude) {
            this.longitude = longitude;
            return this;
        }
    }

    /* JADX INFO: compiled from: Geocode.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\n\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0086\b¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\n\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\fH\u0007¢\u0006\u0004\b\n\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/amazon/omwbuseyservice/Geocode$Companion;", "", "<init>", "()V", "Lcom/amazon/omwbuseyservice/Geocode;", "copy", "Lkotlin/Function1;", "Lcom/amazon/omwbuseyservice/Geocode$Builder;", "", "block", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "(Lcom/amazon/omwbuseyservice/Geocode;Lkotlin/jvm/functions/Function1;)Lcom/amazon/omwbuseyservice/Geocode;", "Lcom/amazon/rabbit/coral/runtime/Consumer;", "consumer", "(Lcom/amazon/omwbuseyservice/Geocode;Lcom/amazon/rabbit/coral/runtime/Consumer;)Lcom/amazon/omwbuseyservice/Geocode;", "RabbitAndroidCoralClients_release"}, k = 1, mv = {1, 4, 0})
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
            Intrinsics.checkParameterIsNotNull(block, "block");
            Builder builder = new Builder(geocode);
            block.invoke(builder);
            return builder.build();
        }

        @JvmStatic
        public final Geocode build(Geocode copy, Consumer<Builder> consumer) {
            Intrinsics.checkParameterIsNotNull(consumer, "consumer");
            Builder builder = new Builder(copy);
            consumer.accept(builder);
            return builder.build();
        }

        public final Geocode build(Geocode copy, Function1<? super Builder, Unit> block) {
            Intrinsics.checkParameterIsNotNull(block, "block");
            Builder builder = new Builder(copy);
            block.invoke(builder);
            return builder.build();
        }

        @JvmStatic
        public final Geocode build(Consumer<Builder> consumer) {
            return build$default(this, (Geocode) null, consumer, 1, (Object) null);
        }
    }

    public Geocode(Builder builder) {
        Intrinsics.checkParameterIsNotNull(builder, "builder");
        Double d2 = builder.latitude;
        this.latitude = d2 != null ? d2.doubleValue() : 0.0d;
        Double d3 = builder.longitude;
        this.longitude = d3 != null ? d3.doubleValue() : 0.0d;
    }

    @JvmStatic
    public static final Geocode build(Geocode geocode, Consumer<Builder> consumer) {
        return INSTANCE.build(geocode, consumer);
    }

    @JvmStatic
    public static final Geocode build(Consumer<Builder> consumer) {
        return Companion.build$default(INSTANCE, (Geocode) null, consumer, 1, (Object) null);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!Intrinsics.areEqual(Geocode.class, other != null ? other.getClass() : null)) {
            return false;
        }
        if (other == null) {
            throw new TypeCastException("null cannot be cast to non-null type com.amazon.omwbuseyservice.Geocode");
        }
        Geocode geocode = (Geocode) other;
        return this.latitude == geocode.latitude && this.longitude == geocode.longitude;
    }

    public int hashCode() {
        return Double.valueOf(this.longitude).hashCode() + (Double.valueOf(this.latitude).hashCode() * 31);
    }

    public String toString() {
        return "Geocode(latitude=██, longitude=██)";
    }
}
