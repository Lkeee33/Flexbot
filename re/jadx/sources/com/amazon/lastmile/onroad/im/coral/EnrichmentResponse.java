package com.amazon.lastmile.onroad.im.coral;

import a.c$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface;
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
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.joda.time.DateTime;

/* JADX INFO: compiled from: EnrichmentResponse.kt */
/* JADX INFO: loaded from: classes25.dex */
@JsonAdapter(nullSafe = false, value = AdapterFactory.class)
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0004\u0014\u0015\u0016\u0017B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0006H\u0016R\u0010\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/amazon/lastmile/onroad/im/coral/EnrichmentResponse;", "", "builder", "Lcom/amazon/lastmile/onroad/im/coral/EnrichmentResponse$Builder;", "(Lcom/amazon/lastmile/onroad/im/coral/EnrichmentResponse$Builder;)V", "enrichmentDataBlob", "", "enrichmentId", "enrichmentLastUpdatedTime", "Lorg/joda/time/DateTime;", "enrichmentType", "Lcom/amazon/lastmile/onroad/im/coral/EnrichmentType;", "targetReference", "Lcom/amazon/lastmile/onroad/im/coral/TargetReference;", "equals", "", "other", "hashCode", "", "toString", "Adapter", "AdapterFactory", "Builder", "Companion", "RabbitOnRoadCoralClients-Kotlin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class EnrichmentResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public final String enrichmentDataBlob;
    public final String enrichmentId;
    public final DateTime enrichmentLastUpdatedTime;
    public final EnrichmentType enrichmentType;
    public final TargetReference targetReference;

    /* JADX INFO: compiled from: EnrichmentResponse.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0012\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u001a\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002H\u0016R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/amazon/lastmile/onroad/im/coral/EnrichmentResponse$Adapter;", "Lcom/google/gson/TypeAdapter;", "Lcom/amazon/lastmile/onroad/im/coral/EnrichmentResponse;", "gson", "Lcom/google/gson/Gson;", "(Lcom/google/gson/Gson;)V", "dateTimeTypeAdapter", "Lorg/joda/time/DateTime;", "enrichmentTypeTypeAdapter", "Lcom/amazon/lastmile/onroad/im/coral/EnrichmentType;", "targetReferenceTypeAdapter", "Lcom/amazon/lastmile/onroad/im/coral/TargetReference;", "read", "reader", "Lcom/google/gson/stream/JsonReader;", "write", "", "writer", "Lcom/google/gson/stream/JsonWriter;", "value", "RabbitOnRoadCoralClients-Kotlin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Adapter extends TypeAdapter<EnrichmentResponse> {
        private final TypeAdapter<DateTime> dateTimeTypeAdapter;
        private final TypeAdapter<EnrichmentType> enrichmentTypeTypeAdapter;
        private final TypeAdapter<TargetReference> targetReferenceTypeAdapter;

        public Adapter(Gson gson) {
            Intrinsics.checkNotNullParameter(gson, "gson");
            Type type = new TypeToken<DateTime>() { // from class: com.amazon.lastmile.onroad.im.coral.EnrichmentResponse$Adapter$special$$inlined$adapter$1
            }.getType();
            Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
            TypeAdapter<DateTime> adapter = gson.getAdapter(TypeToken.get(CoralGsonSupportKt.removeTypeBounds(type)));
            Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.google.gson.TypeAdapter<T of com.amazon.rabbit.coral.runtime.CoralGsonSupportKt.adapter>");
            this.dateTimeTypeAdapter = adapter;
            Type type2 = new TypeToken<EnrichmentType>() { // from class: com.amazon.lastmile.onroad.im.coral.EnrichmentResponse$Adapter$special$$inlined$adapter$2
            }.getType();
            Intrinsics.checkNotNullExpressionValue(type2, "object : TypeToken<T>() {}.type");
            TypeAdapter<EnrichmentType> adapter2 = gson.getAdapter(TypeToken.get(CoralGsonSupportKt.removeTypeBounds(type2)));
            Intrinsics.checkNotNull(adapter2, "null cannot be cast to non-null type com.google.gson.TypeAdapter<T of com.amazon.rabbit.coral.runtime.CoralGsonSupportKt.adapter>");
            this.enrichmentTypeTypeAdapter = adapter2;
            Type type3 = new TypeToken<TargetReference>() { // from class: com.amazon.lastmile.onroad.im.coral.EnrichmentResponse$Adapter$special$$inlined$adapter$3
            }.getType();
            Intrinsics.checkNotNullExpressionValue(type3, "object : TypeToken<T>() {}.type");
            TypeAdapter<TargetReference> adapter3 = gson.getAdapter(TypeToken.get(CoralGsonSupportKt.removeTypeBounds(type3)));
            Intrinsics.checkNotNull(adapter3, "null cannot be cast to non-null type com.google.gson.TypeAdapter<T of com.amazon.rabbit.coral.runtime.CoralGsonSupportKt.adapter>");
            this.targetReferenceTypeAdapter = adapter3;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.gson.TypeAdapter
        public EnrichmentResponse read(JsonReader reader) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            EnrichmentResponse enrichmentResponse = null;
            Object[] objArr = 0;
            if (reader.peek() == JsonToken.NULL) {
                reader.nextNull();
                return null;
            }
            Builder builder = new Builder(enrichmentResponse, 1, objArr == true ? 1 : 0);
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
                                    case -1478533699:
                                        if (strNextName.equals("enrichmentType")) {
                                            builder.enrichmentType = this.enrichmentTypeTypeAdapter.read(reader);
                                        }
                                        break;
                                    case -1027956913:
                                        if (strNextName.equals("enrichmentLastUpdatedTime")) {
                                            builder.enrichmentLastUpdatedTime = this.dateTimeTypeAdapter.read(reader);
                                        }
                                        break;
                                    case 92315742:
                                        if (strNextName.equals("enrichmentId")) {
                                            builder.enrichmentId = reader.nextString();
                                        }
                                        break;
                                    case 1259806906:
                                        if (strNextName.equals("targetReference")) {
                                            builder.targetReference = this.targetReferenceTypeAdapter.read(reader);
                                        }
                                        break;
                                    case 1549960042:
                                        if (strNextName.equals("enrichmentDataBlob")) {
                                            builder.enrichmentDataBlob = reader.nextString();
                                        }
                                        break;
                                    default:
                                        break;
                                }
                            } catch (IllegalArgumentException e2) {
                                CoralGsonSupportKt.getLogger().log("failed to parse EnrichmentResponse." + strNextName, e2);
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
        public void write(JsonWriter writer, EnrichmentResponse value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            if (value == null) {
                writer.nullValue();
                return;
            }
            writer.beginObject();
            writer.name("enrichmentDataBlob");
            writer.value(value.enrichmentDataBlob);
            writer.name("enrichmentId");
            writer.value(value.enrichmentId);
            writer.name("enrichmentLastUpdatedTime");
            this.dateTimeTypeAdapter.write(writer, value.enrichmentLastUpdatedTime);
            writer.name("enrichmentType");
            this.enrichmentTypeTypeAdapter.write(writer, value.enrichmentType);
            writer.name("targetReference");
            this.targetReferenceTypeAdapter.write(writer, value.targetReference);
            writer.endObject();
        }
    }

    /* JADX INFO: compiled from: EnrichmentResponse.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J,\u0010\u0003\u001a\n\u0012\u0004\u0012\u0002H\u0005\u0018\u00010\u0004\"\u0004\b\u0000\u0010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00050\tH\u0016¨\u0006\n"}, d2 = {"Lcom/amazon/lastmile/onroad/im/coral/EnrichmentResponse$AdapterFactory;", "Lcom/google/gson/TypeAdapterFactory;", "()V", "create", "Lcom/google/gson/TypeAdapter;", ExifInterface.GPS_DIRECTION_TRUE, "gson", "Lcom/google/gson/Gson;", "type", "Lcom/google/gson/reflect/TypeToken;", "RabbitOnRoadCoralClients-Kotlin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class AdapterFactory implements TypeAdapterFactory {
        @Override // com.google.gson.TypeAdapterFactory
        public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
            if (Intrinsics.areEqual(type, NativeModuleInitializer$$ExternalSyntheticLambda42.m(gson, "gson", type, "type", EnrichmentResponse.class))) {
                return new Adapter(gson);
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: EnrichmentResponse.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u000e\u001a\u00020\u0003J\b\u0010\u000f\u001a\u00020\u0006H\u0016J\u0010\u0010\u0010\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\u0011\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\u0012\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0010\u0010\u0013\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u0010\u0010\u0014\u001a\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\rR\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/amazon/lastmile/onroad/im/coral/EnrichmentResponse$Builder;", "", "from", "Lcom/amazon/lastmile/onroad/im/coral/EnrichmentResponse;", "(Lcom/amazon/lastmile/onroad/im/coral/EnrichmentResponse;)V", "enrichmentDataBlob", "", "enrichmentId", "enrichmentLastUpdatedTime", "Lorg/joda/time/DateTime;", "enrichmentType", "Lcom/amazon/lastmile/onroad/im/coral/EnrichmentType;", "targetReference", "Lcom/amazon/lastmile/onroad/im/coral/TargetReference;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "toString", "withEnrichmentDataBlob", "withEnrichmentId", "withEnrichmentLastUpdatedTime", "withEnrichmentType", "withTargetReference", "RabbitOnRoadCoralClients-Kotlin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Builder {
        public String enrichmentDataBlob;
        public String enrichmentId;
        public DateTime enrichmentLastUpdatedTime;
        public EnrichmentType enrichmentType;
        public TargetReference targetReference;

        /* JADX WARN: Multi-variable type inference failed */
        public Builder() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public Builder(EnrichmentResponse enrichmentResponse) {
            this.enrichmentLastUpdatedTime = enrichmentResponse != null ? enrichmentResponse.enrichmentLastUpdatedTime : null;
            this.enrichmentType = enrichmentResponse != null ? enrichmentResponse.enrichmentType : null;
            this.targetReference = enrichmentResponse != null ? enrichmentResponse.targetReference : null;
            this.enrichmentDataBlob = enrichmentResponse != null ? enrichmentResponse.enrichmentDataBlob : null;
            this.enrichmentId = enrichmentResponse != null ? enrichmentResponse.enrichmentId : null;
        }

        public /* synthetic */ Builder(EnrichmentResponse enrichmentResponse, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : enrichmentResponse);
        }

        public final EnrichmentResponse build() {
            return new EnrichmentResponse(this);
        }

        public String toString() {
            return "EnrichmentResponse(enrichmentDataBlob=" + this.enrichmentDataBlob + ", enrichmentId=" + this.enrichmentId + ", enrichmentLastUpdatedTime=" + this.enrichmentLastUpdatedTime + ", enrichmentType=" + this.enrichmentType + ", targetReference=" + this.targetReference + ')';
        }

        public final Builder withEnrichmentDataBlob(String enrichmentDataBlob) {
            this.enrichmentDataBlob = enrichmentDataBlob;
            return this;
        }

        public final Builder withEnrichmentId(String enrichmentId) {
            this.enrichmentId = enrichmentId;
            return this;
        }

        public final Builder withEnrichmentLastUpdatedTime(DateTime enrichmentLastUpdatedTime) {
            this.enrichmentLastUpdatedTime = enrichmentLastUpdatedTime;
            return this;
        }

        public final Builder withEnrichmentType(EnrichmentType enrichmentType) {
            this.enrichmentType = enrichmentType;
            return this;
        }

        public final Builder withTargetReference(TargetReference targetReference) {
            this.targetReference = targetReference;
            return this;
        }
    }

    /* JADX INFO: compiled from: EnrichmentResponse.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\n\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0086\bø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\n\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\fH\u0007¢\u0006\u0004\b\n\u0010\u000e\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000f"}, d2 = {"Lcom/amazon/lastmile/onroad/im/coral/EnrichmentResponse$Companion;", "", "<init>", "()V", "Lcom/amazon/lastmile/onroad/im/coral/EnrichmentResponse;", "copy", "Lkotlin/Function1;", "Lcom/amazon/lastmile/onroad/im/coral/EnrichmentResponse$Builder;", "", "block", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "(Lcom/amazon/lastmile/onroad/im/coral/EnrichmentResponse;Lkotlin/jvm/functions/Function1;)Lcom/amazon/lastmile/onroad/im/coral/EnrichmentResponse;", "Lcom/amazon/rabbit/coral/runtime/Consumer;", "consumer", "(Lcom/amazon/lastmile/onroad/im/coral/EnrichmentResponse;Lcom/amazon/rabbit/coral/runtime/Consumer;)Lcom/amazon/lastmile/onroad/im/coral/EnrichmentResponse;", "RabbitOnRoadCoralClients-Kotlin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ EnrichmentResponse build$default(Companion companion, EnrichmentResponse enrichmentResponse, Consumer consumer, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                enrichmentResponse = null;
            }
            return companion.build(enrichmentResponse, (Consumer<Builder>) consumer);
        }

        public static /* synthetic */ EnrichmentResponse build$default(Companion companion, EnrichmentResponse enrichmentResponse, Function1 block, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                enrichmentResponse = null;
            }
            Intrinsics.checkNotNullParameter(block, "block");
            Builder builder = new Builder(enrichmentResponse);
            block.invoke(builder);
            return builder.build();
        }

        @JvmStatic
        public final EnrichmentResponse build(EnrichmentResponse copy, Consumer<Builder> consumer) {
            Intrinsics.checkNotNullParameter(consumer, "consumer");
            Builder builder = new Builder(copy);
            consumer.accept(builder);
            return builder.build();
        }

        public final EnrichmentResponse build(EnrichmentResponse copy, Function1<? super Builder, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            Builder builder = new Builder(copy);
            block.invoke(builder);
            return builder.build();
        }

        @JvmStatic
        public final EnrichmentResponse build(Consumer<Builder> consumer) {
            Intrinsics.checkNotNullParameter(consumer, "consumer");
            return build$default(this, (EnrichmentResponse) null, consumer, 1, (Object) null);
        }
    }

    public EnrichmentResponse(Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.enrichmentLastUpdatedTime = builder.enrichmentLastUpdatedTime;
        EnrichmentType enrichmentType = builder.enrichmentType;
        if (enrichmentType == null) {
            throw new IllegalArgumentException("Missing required field enrichmentType");
        }
        this.enrichmentType = enrichmentType;
        TargetReference targetReference = builder.targetReference;
        if (targetReference == null) {
            throw new IllegalArgumentException("Missing required field targetReference");
        }
        this.targetReference = targetReference;
        String str = builder.enrichmentDataBlob;
        if (str == null) {
            throw new IllegalArgumentException("Missing required field enrichmentDataBlob");
        }
        this.enrichmentDataBlob = str;
        String str2 = builder.enrichmentId;
        if (str2 == null) {
            throw new IllegalArgumentException("Missing required field enrichmentId");
        }
        this.enrichmentId = str2;
    }

    @JvmStatic
    public static final EnrichmentResponse build(EnrichmentResponse enrichmentResponse, Consumer<Builder> consumer) {
        return INSTANCE.build(enrichmentResponse, consumer);
    }

    @JvmStatic
    public static final EnrichmentResponse build(Consumer<Builder> consumer) {
        return INSTANCE.build(consumer);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!Intrinsics.areEqual(EnrichmentResponse.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.lastmile.onroad.im.coral.EnrichmentResponse");
        EnrichmentResponse enrichmentResponse = (EnrichmentResponse) other;
        return Intrinsics.areEqual(this.enrichmentDataBlob, enrichmentResponse.enrichmentDataBlob) && Intrinsics.areEqual(this.enrichmentId, enrichmentResponse.enrichmentId) && Intrinsics.areEqual(this.enrichmentLastUpdatedTime, enrichmentResponse.enrichmentLastUpdatedTime) && this.enrichmentType == enrichmentResponse.enrichmentType && Intrinsics.areEqual(this.targetReference, enrichmentResponse.targetReference);
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(this.enrichmentDataBlob.hashCode() * 31, 31, this.enrichmentId);
        DateTime dateTime = this.enrichmentLastUpdatedTime;
        return this.targetReference.hashCode() + ((this.enrichmentType.hashCode() + ((iM + (dateTime != null ? dateTime.hashCode() : 0)) * 31)) * 31);
    }

    public String toString() {
        return "EnrichmentResponse(enrichmentDataBlob=" + this.enrichmentDataBlob + ", enrichmentId=" + this.enrichmentId + ", enrichmentLastUpdatedTime=" + this.enrichmentLastUpdatedTime + ", enrichmentType=" + this.enrichmentType + ", targetReference=" + this.targetReference + ')';
    }
}
