package com.amazon.rabbit.itinerarycontract;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface;
import com.amazon.rabbit.android.motivation.data.TransporterMotivationStateMachineProvider;
import com.amazon.rabbit.android.react.NativeModuleInitializer$$ExternalSyntheticLambda42;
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
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RefreshItineraryResponseMetadata.kt */
/* JADX INFO: loaded from: classes8.dex */
@JsonAdapter(nullSafe = false, value = AdapterFactory.class)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0004\u0010\u0011\u0012\u0013B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\tH\u0016R\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u0012\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/itinerarycontract/RefreshItineraryResponseMetadata;", "", "builder", "Lcom/amazon/rabbit/itinerarycontract/RefreshItineraryResponseMetadata$Builder;", "(Lcom/amazon/rabbit/itinerarycontract/RefreshItineraryResponseMetadata$Builder;)V", TransporterMotivationStateMachineProvider.ITINERARY_VERSION, "", "Ljava/lang/Long;", "routeId", "", "equals", "", "other", "hashCode", "", "toString", "Adapter", "AdapterFactory", "Builder", "Companion", "RabbitOnRoadCoralClients-Kotlin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class RefreshItineraryResponseMetadata {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public final Long itineraryVersion;
    public final String routeId;

    /* JADX INFO: compiled from: RefreshItineraryResponseMetadata.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u001a\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/itinerarycontract/RefreshItineraryResponseMetadata$Adapter;", "Lcom/google/gson/TypeAdapter;", "Lcom/amazon/rabbit/itinerarycontract/RefreshItineraryResponseMetadata;", "gson", "Lcom/google/gson/Gson;", "(Lcom/google/gson/Gson;)V", "read", "reader", "Lcom/google/gson/stream/JsonReader;", "write", "", "writer", "Lcom/google/gson/stream/JsonWriter;", "value", "RabbitOnRoadCoralClients-Kotlin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Adapter extends TypeAdapter<RefreshItineraryResponseMetadata> {
        public Adapter(Gson gson) {
            Intrinsics.checkNotNullParameter(gson, "gson");
        }

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.gson.TypeAdapter
        public RefreshItineraryResponseMetadata read(JsonReader reader) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            RefreshItineraryResponseMetadata refreshItineraryResponseMetadata = null;
            Object[] objArr = 0;
            if (reader.peek() == JsonToken.NULL) {
                reader.nextNull();
                return null;
            }
            Builder builder = new Builder(refreshItineraryResponseMetadata, 1, objArr == true ? 1 : 0);
            reader.beginObject();
            while (reader.hasNext()) {
                try {
                    String strNextName = reader.nextName();
                    if (reader.peek() == JsonToken.NULL) {
                        reader.nextNull();
                    } else {
                        try {
                            if (Intrinsics.areEqual(strNextName, TransporterMotivationStateMachineProvider.ITINERARY_VERSION)) {
                                builder.itineraryVersion = Long.valueOf(reader.nextLong());
                            } else if (Intrinsics.areEqual(strNextName, "routeId")) {
                                builder.routeId = reader.nextString();
                            } else {
                                reader.skipValue();
                            }
                        } catch (IllegalArgumentException e2) {
                            CoralGsonSupportKt.getLogger().log("failed to parse RefreshItineraryResponseMetadata." + strNextName, e2);
                        }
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
        public void write(JsonWriter writer, RefreshItineraryResponseMetadata value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            if (value == null) {
                writer.nullValue();
                return;
            }
            writer.beginObject();
            writer.name(TransporterMotivationStateMachineProvider.ITINERARY_VERSION);
            writer.value(value.itineraryVersion);
            writer.name("routeId");
            writer.value(value.routeId);
            writer.endObject();
        }
    }

    /* JADX INFO: compiled from: RefreshItineraryResponseMetadata.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J,\u0010\u0003\u001a\n\u0012\u0004\u0012\u0002H\u0005\u0018\u00010\u0004\"\u0004\b\u0000\u0010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00050\tH\u0016¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/itinerarycontract/RefreshItineraryResponseMetadata$AdapterFactory;", "Lcom/google/gson/TypeAdapterFactory;", "()V", "create", "Lcom/google/gson/TypeAdapter;", ExifInterface.GPS_DIRECTION_TRUE, "gson", "Lcom/google/gson/Gson;", "type", "Lcom/google/gson/reflect/TypeToken;", "RabbitOnRoadCoralClients-Kotlin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class AdapterFactory implements TypeAdapterFactory {
        @Override // com.google.gson.TypeAdapterFactory
        public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
            if (Intrinsics.areEqual(type, NativeModuleInitializer$$ExternalSyntheticLambda42.m(gson, "gson", type, "type", RefreshItineraryResponseMetadata.class))) {
                return new Adapter(gson);
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: RefreshItineraryResponseMetadata.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\n\u001a\u00020\u0003J\b\u0010\u000b\u001a\u00020\tH\u0016J\u0015\u0010\f\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\tR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\u0007R\u0014\u0010\b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/itinerarycontract/RefreshItineraryResponseMetadata$Builder;", "", "from", "Lcom/amazon/rabbit/itinerarycontract/RefreshItineraryResponseMetadata;", "(Lcom/amazon/rabbit/itinerarycontract/RefreshItineraryResponseMetadata;)V", TransporterMotivationStateMachineProvider.ITINERARY_VERSION, "", "Ljava/lang/Long;", "routeId", "", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "toString", "withItineraryVersion", "(Ljava/lang/Long;)Lcom/amazon/rabbit/itinerarycontract/RefreshItineraryResponseMetadata$Builder;", "withRouteId", "RabbitOnRoadCoralClients-Kotlin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Builder {
        public Long itineraryVersion;
        public String routeId;

        /* JADX WARN: Multi-variable type inference failed */
        public Builder() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public Builder(RefreshItineraryResponseMetadata refreshItineraryResponseMetadata) {
            this.routeId = refreshItineraryResponseMetadata != null ? refreshItineraryResponseMetadata.routeId : null;
            this.itineraryVersion = refreshItineraryResponseMetadata != null ? refreshItineraryResponseMetadata.itineraryVersion : null;
        }

        public /* synthetic */ Builder(RefreshItineraryResponseMetadata refreshItineraryResponseMetadata, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : refreshItineraryResponseMetadata);
        }

        public final RefreshItineraryResponseMetadata build() {
            return new RefreshItineraryResponseMetadata(this);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("RefreshItineraryResponseMetadata(itineraryVersion=");
            sb.append(this.itineraryVersion);
            sb.append(", routeId=");
            return TwilightCalculator$$ExternalSyntheticOutline0.m(')', this.routeId, sb);
        }

        public final Builder withItineraryVersion(Long itineraryVersion) {
            this.itineraryVersion = itineraryVersion;
            return this;
        }

        public final Builder withRouteId(String routeId) {
            this.routeId = routeId;
            return this;
        }
    }

    /* JADX INFO: compiled from: RefreshItineraryResponseMetadata.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\n\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0086\bø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\n\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\fH\u0007¢\u0006\u0004\b\n\u0010\u000e\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/itinerarycontract/RefreshItineraryResponseMetadata$Companion;", "", "<init>", "()V", "Lcom/amazon/rabbit/itinerarycontract/RefreshItineraryResponseMetadata;", "copy", "Lkotlin/Function1;", "Lcom/amazon/rabbit/itinerarycontract/RefreshItineraryResponseMetadata$Builder;", "", "block", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "(Lcom/amazon/rabbit/itinerarycontract/RefreshItineraryResponseMetadata;Lkotlin/jvm/functions/Function1;)Lcom/amazon/rabbit/itinerarycontract/RefreshItineraryResponseMetadata;", "Lcom/amazon/rabbit/coral/runtime/Consumer;", "consumer", "(Lcom/amazon/rabbit/itinerarycontract/RefreshItineraryResponseMetadata;Lcom/amazon/rabbit/coral/runtime/Consumer;)Lcom/amazon/rabbit/itinerarycontract/RefreshItineraryResponseMetadata;", "RabbitOnRoadCoralClients-Kotlin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ RefreshItineraryResponseMetadata build$default(Companion companion, RefreshItineraryResponseMetadata refreshItineraryResponseMetadata, Consumer consumer, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                refreshItineraryResponseMetadata = null;
            }
            return companion.build(refreshItineraryResponseMetadata, (Consumer<Builder>) consumer);
        }

        public static /* synthetic */ RefreshItineraryResponseMetadata build$default(Companion companion, RefreshItineraryResponseMetadata refreshItineraryResponseMetadata, Function1 block, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                refreshItineraryResponseMetadata = null;
            }
            Intrinsics.checkNotNullParameter(block, "block");
            Builder builder = new Builder(refreshItineraryResponseMetadata);
            block.invoke(builder);
            return builder.build();
        }

        @JvmStatic
        public final RefreshItineraryResponseMetadata build(Consumer<Builder> consumer) {
            Intrinsics.checkNotNullParameter(consumer, "consumer");
            return build$default(this, (RefreshItineraryResponseMetadata) null, consumer, 1, (Object) null);
        }

        @JvmStatic
        public final RefreshItineraryResponseMetadata build(RefreshItineraryResponseMetadata copy, Consumer<Builder> consumer) {
            Intrinsics.checkNotNullParameter(consumer, "consumer");
            Builder builder = new Builder(copy);
            consumer.accept(builder);
            return builder.build();
        }

        public final RefreshItineraryResponseMetadata build(RefreshItineraryResponseMetadata copy, Function1<? super Builder, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            Builder builder = new Builder(copy);
            block.invoke(builder);
            return builder.build();
        }
    }

    public RefreshItineraryResponseMetadata(Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.routeId = builder.routeId;
        this.itineraryVersion = builder.itineraryVersion;
    }

    @JvmStatic
    public static final RefreshItineraryResponseMetadata build(Consumer<Builder> consumer) {
        return INSTANCE.build(consumer);
    }

    @JvmStatic
    public static final RefreshItineraryResponseMetadata build(RefreshItineraryResponseMetadata refreshItineraryResponseMetadata, Consumer<Builder> consumer) {
        return INSTANCE.build(refreshItineraryResponseMetadata, consumer);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!Intrinsics.areEqual(RefreshItineraryResponseMetadata.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.itinerarycontract.RefreshItineraryResponseMetadata");
        RefreshItineraryResponseMetadata refreshItineraryResponseMetadata = (RefreshItineraryResponseMetadata) other;
        return Intrinsics.areEqual(this.itineraryVersion, refreshItineraryResponseMetadata.itineraryVersion) && Intrinsics.areEqual(this.routeId, refreshItineraryResponseMetadata.routeId);
    }

    public int hashCode() {
        Long l2 = this.itineraryVersion;
        int iHashCode = (l2 != null ? l2.hashCode() : 0) * 31;
        String str = this.routeId;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("RefreshItineraryResponseMetadata(itineraryVersion=");
        sb.append(this.itineraryVersion);
        sb.append(", routeId=");
        return TwilightCalculator$$ExternalSyntheticOutline0.m(')', this.routeId, sb);
    }
}
