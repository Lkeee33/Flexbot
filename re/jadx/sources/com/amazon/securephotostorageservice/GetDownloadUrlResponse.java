package com.amazon.securephotostorageservice;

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
import com.google.gson.annotations.SerializedName;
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

/* JADX INFO: compiled from: GetDownloadUrlResponse.kt */
/* JADX INFO: loaded from: classes18.dex */
@JsonAdapter(nullSafe = false, value = AdapterFactory.class)
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0004\u000e\u000f\u0010\u0011B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u0006H\u0016R\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/amazon/securephotostorageservice/GetDownloadUrlResponse;", "", "builder", "Lcom/amazon/securephotostorageservice/GetDownloadUrlResponse$Builder;", "(Lcom/amazon/securephotostorageservice/GetDownloadUrlResponse$Builder;)V", "documentId", "", "downloadUrl", "equals", "", "other", "hashCode", "", "toString", "Adapter", "AdapterFactory", "Builder", "Companion", "RabbitAndroidCoralClients_release"}, k = 1, mv = {1, 1, 16})
public final class GetDownloadUrlResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("DocumentId")
    @Sensitive
    public final String documentId;

    @SerializedName("DownloadUrl")
    @Sensitive
    public final String downloadUrl;

    /* JADX INFO: compiled from: GetDownloadUrlResponse.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u001a\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u000e"}, d2 = {"Lcom/amazon/securephotostorageservice/GetDownloadUrlResponse$Adapter;", "Lcom/google/gson/TypeAdapter;", "Lcom/amazon/securephotostorageservice/GetDownloadUrlResponse;", "gson", "Lcom/google/gson/Gson;", "(Lcom/google/gson/Gson;)V", "read", "reader", "Lcom/google/gson/stream/JsonReader;", "write", "", "writer", "Lcom/google/gson/stream/JsonWriter;", "value", "RabbitAndroidCoralClients_release"}, k = 1, mv = {1, 1, 16})
    public static final class Adapter extends TypeAdapter<GetDownloadUrlResponse> {
        public Adapter(Gson gson) {
            Intrinsics.checkParameterIsNotNull(gson, "gson");
        }

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.gson.TypeAdapter
        public GetDownloadUrlResponse read(JsonReader reader) throws IOException {
            Intrinsics.checkParameterIsNotNull(reader, "reader");
            GetDownloadUrlResponse getDownloadUrlResponse = null;
            Object[] objArr = 0;
            if (reader.peek() == JsonToken.NULL) {
                reader.nextNull();
                return null;
            }
            Builder builder = new Builder(getDownloadUrlResponse, 1, objArr == true ? 1 : 0);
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
                                if (iHashCode != 456720295) {
                                    if (iHashCode == 1178524598 && strNextName.equals("DocumentId")) {
                                        builder.documentId = reader.nextString();
                                    }
                                } else if (strNextName.equals("DownloadUrl")) {
                                    builder.downloadUrl = reader.nextString();
                                }
                            } catch (IllegalArgumentException e2) {
                                CoralGsonSupportKt.getLogger().log("failed to parse GetDownloadUrlResponse." + strNextName, e2);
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
        public void write(JsonWriter writer, GetDownloadUrlResponse value) throws IOException {
            Intrinsics.checkParameterIsNotNull(writer, "writer");
            if (value == null) {
                writer.nullValue();
                return;
            }
            writer.beginObject();
            writer.name("DocumentId");
            writer.value(value.documentId);
            writer.name("DownloadUrl");
            writer.value(value.downloadUrl);
            writer.endObject();
        }
    }

    /* JADX INFO: compiled from: GetDownloadUrlResponse.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J,\u0010\u0003\u001a\n\u0012\u0004\u0012\u0002H\u0005\u0018\u00010\u0004\"\u0004\b\u0000\u0010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00050\tH\u0016¨\u0006\n"}, d2 = {"Lcom/amazon/securephotostorageservice/GetDownloadUrlResponse$AdapterFactory;", "Lcom/google/gson/TypeAdapterFactory;", "()V", "create", "Lcom/google/gson/TypeAdapter;", ExifInterface.GPS_DIRECTION_TRUE, "gson", "Lcom/google/gson/Gson;", "type", "Lcom/google/gson/reflect/TypeToken;", "RabbitAndroidCoralClients_release"}, k = 1, mv = {1, 1, 16})
    public static final class AdapterFactory implements TypeAdapterFactory {
        @Override // com.google.gson.TypeAdapterFactory
        public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
            if (Intrinsics.areEqual(type, a$$ExternalSyntheticOutline0.m(gson, "gson", type, "type", GetDownloadUrlResponse.class))) {
                return new Adapter(gson);
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: GetDownloadUrlResponse.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\b\u001a\u00020\u0003J\b\u0010\t\u001a\u00020\u0006H\u0016J\u0010\u0010\n\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\u000b\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006R\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/amazon/securephotostorageservice/GetDownloadUrlResponse$Builder;", "", "from", "Lcom/amazon/securephotostorageservice/GetDownloadUrlResponse;", "(Lcom/amazon/securephotostorageservice/GetDownloadUrlResponse;)V", "documentId", "", "downloadUrl", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "toString", "withDocumentId", "withDownloadUrl", "RabbitAndroidCoralClients_release"}, k = 1, mv = {1, 1, 16})
    public static final class Builder {
        public String documentId;
        public String downloadUrl;

        /* JADX WARN: Multi-variable type inference failed */
        public Builder() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public Builder(GetDownloadUrlResponse getDownloadUrlResponse) {
            this.downloadUrl = getDownloadUrlResponse != null ? getDownloadUrlResponse.downloadUrl : null;
            this.documentId = getDownloadUrlResponse != null ? getDownloadUrlResponse.documentId : null;
        }

        public /* synthetic */ Builder(GetDownloadUrlResponse getDownloadUrlResponse, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : getDownloadUrlResponse);
        }

        public final GetDownloadUrlResponse build() {
            return new GetDownloadUrlResponse(this);
        }

        public String toString() {
            return "GetDownloadUrlResponse(documentId=██, downloadUrl=██)";
        }

        public final Builder withDocumentId(String documentId) {
            this.documentId = documentId;
            return this;
        }

        public final Builder withDownloadUrl(String downloadUrl) {
            this.downloadUrl = downloadUrl;
            return this;
        }
    }

    /* JADX INFO: compiled from: GetDownloadUrlResponse.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\n\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0086\b¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\n\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\fH\u0007¢\u0006\u0004\b\n\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/amazon/securephotostorageservice/GetDownloadUrlResponse$Companion;", "", "<init>", "()V", "Lcom/amazon/securephotostorageservice/GetDownloadUrlResponse;", "copy", "Lkotlin/Function1;", "Lcom/amazon/securephotostorageservice/GetDownloadUrlResponse$Builder;", "", "block", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "(Lcom/amazon/securephotostorageservice/GetDownloadUrlResponse;Lkotlin/jvm/functions/Function1;)Lcom/amazon/securephotostorageservice/GetDownloadUrlResponse;", "Lcom/amazon/rabbit/coral/runtime/Consumer;", "consumer", "(Lcom/amazon/securephotostorageservice/GetDownloadUrlResponse;Lcom/amazon/rabbit/coral/runtime/Consumer;)Lcom/amazon/securephotostorageservice/GetDownloadUrlResponse;", "RabbitAndroidCoralClients_release"}, k = 1, mv = {1, 4, 0})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ GetDownloadUrlResponse build$default(Companion companion, GetDownloadUrlResponse getDownloadUrlResponse, Consumer consumer, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                getDownloadUrlResponse = null;
            }
            return companion.build(getDownloadUrlResponse, (Consumer<Builder>) consumer);
        }

        public static /* synthetic */ GetDownloadUrlResponse build$default(Companion companion, GetDownloadUrlResponse getDownloadUrlResponse, Function1 block, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                getDownloadUrlResponse = null;
            }
            Intrinsics.checkParameterIsNotNull(block, "block");
            Builder builder = new Builder(getDownloadUrlResponse);
            block.invoke(builder);
            return builder.build();
        }

        @JvmStatic
        public final GetDownloadUrlResponse build(Consumer<Builder> consumer) {
            return build$default(this, (GetDownloadUrlResponse) null, consumer, 1, (Object) null);
        }

        @JvmStatic
        public final GetDownloadUrlResponse build(GetDownloadUrlResponse copy, Consumer<Builder> consumer) {
            Intrinsics.checkParameterIsNotNull(consumer, "consumer");
            Builder builder = new Builder(copy);
            consumer.accept(builder);
            return builder.build();
        }

        public final GetDownloadUrlResponse build(GetDownloadUrlResponse copy, Function1<? super Builder, Unit> block) {
            Intrinsics.checkParameterIsNotNull(block, "block");
            Builder builder = new Builder(copy);
            block.invoke(builder);
            return builder.build();
        }
    }

    public GetDownloadUrlResponse(Builder builder) {
        Intrinsics.checkParameterIsNotNull(builder, "builder");
        this.downloadUrl = builder.downloadUrl;
        this.documentId = builder.documentId;
    }

    @JvmStatic
    public static final GetDownloadUrlResponse build(Consumer<Builder> consumer) {
        return Companion.build$default(INSTANCE, (GetDownloadUrlResponse) null, consumer, 1, (Object) null);
    }

    @JvmStatic
    public static final GetDownloadUrlResponse build(GetDownloadUrlResponse getDownloadUrlResponse, Consumer<Builder> consumer) {
        return INSTANCE.build(getDownloadUrlResponse, consumer);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!Intrinsics.areEqual(GetDownloadUrlResponse.class, other != null ? other.getClass() : null)) {
            return false;
        }
        if (other == null) {
            throw new TypeCastException("null cannot be cast to non-null type com.amazon.securephotostorageservice.GetDownloadUrlResponse");
        }
        GetDownloadUrlResponse getDownloadUrlResponse = (GetDownloadUrlResponse) other;
        return Intrinsics.areEqual(this.documentId, getDownloadUrlResponse.documentId) && Intrinsics.areEqual(this.downloadUrl, getDownloadUrlResponse.downloadUrl);
    }

    public int hashCode() {
        String str = this.documentId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.downloadUrl;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "GetDownloadUrlResponse(documentId=██, downloadUrl=██)";
    }
}
