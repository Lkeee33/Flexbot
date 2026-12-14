package com.amazon.collectandtransferservice;

import a.a$$ExternalSyntheticOutline0;
import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface;
import com.amazon.rabbit.coral.CoralJsonReader;
import com.amazon.rabbit.coral.JsonReaderException;
import com.amazon.rabbit.coral.runtime.Consumer;
import com.amazon.rabbit.coral.runtime.CoralGsonSupportKt;
import com.amazon.rabbit.coral.runtime.Logger;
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
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: EnableCashloadResponse.kt */
/* JADX INFO: loaded from: classes23.dex */
@JsonAdapter(nullSafe = false, value = AdapterFactory.class)
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0017\u0018\u0000 \u00112\u00020\u0001:\u0005\u000e\u000f\u0010\u0011\u0012B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\rH\u0016R\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/amazon/collectandtransferservice/EnableCashloadResponse;", "", "builder", "Lcom/amazon/collectandtransferservice/EnableCashloadResponse$Builder;", "(Lcom/amazon/collectandtransferservice/EnableCashloadResponse$Builder;)V", "allowableCashloadLimit", "Lcom/amazon/collectandtransferservice/Currency;", "equals", "", "other", "hashCode", "", "toString", "", "Adapter", "AdapterFactory", "Builder", "Companion", "PolymorphicAdapter", "RabbitAndroidCoralClients_release"}, k = 1, mv = {1, 1, 16})
public class EnableCashloadResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public final Currency allowableCashloadLimit;

    /* JADX INFO: compiled from: EnableCashloadResponse.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\nH\u0016J\u001a\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002H\u0016R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/amazon/collectandtransferservice/EnableCashloadResponse$Adapter;", "Lcom/google/gson/TypeAdapter;", "Lcom/amazon/collectandtransferservice/EnableCashloadResponse;", "gson", "Lcom/google/gson/Gson;", "(Lcom/google/gson/Gson;)V", "currencyTypeAdapter", "Lcom/amazon/collectandtransferservice/Currency;", "read", "reader", "Lcom/google/gson/stream/JsonReader;", "write", "", "writer", "Lcom/google/gson/stream/JsonWriter;", "value", "RabbitAndroidCoralClients_release"}, k = 1, mv = {1, 1, 16})
    public static class Adapter extends TypeAdapter<EnableCashloadResponse> {
        private final TypeAdapter<Currency> currencyTypeAdapter;

        public Adapter(Gson gson) {
            Intrinsics.checkParameterIsNotNull(gson, "gson");
            Type type = new TypeToken<Currency>() { // from class: com.amazon.collectandtransferservice.EnableCashloadResponse$Adapter$$special$$inlined$adapter$1
            }.getType();
            Intrinsics.checkExpressionValueIsNotNull(type, "object : TypeToken<T>() {}.type");
            this.currencyTypeAdapter = gson.getAdapter(TypeToken.get(CoralGsonSupportKt.removeTypeBounds(type)));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.gson.TypeAdapter
        public EnableCashloadResponse read(JsonReader reader) throws IOException {
            Intrinsics.checkParameterIsNotNull(reader, "reader");
            EnableCashloadResponse enableCashloadResponse = null;
            Object[] objArr = 0;
            if (reader.peek() == JsonToken.NULL) {
                reader.nextNull();
                return null;
            }
            Builder builder = new Builder(enableCashloadResponse, 1, objArr == true ? 1 : 0);
            reader.beginObject();
            while (reader.hasNext()) {
                try {
                    String strNextName = reader.nextName();
                    if (reader.peek() == JsonToken.NULL) {
                        reader.nextNull();
                    } else {
                        if (strNextName != null) {
                            try {
                                if (strNextName.hashCode() == 1180629311 && strNextName.equals("allowableCashloadLimit")) {
                                    builder.allowableCashloadLimit = this.currencyTypeAdapter.read(reader);
                                }
                            } catch (IllegalArgumentException e2) {
                                CoralGsonSupportKt.getLogger().log("failed to parse EnableCashloadResponse." + strNextName, e2);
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
        public void write(JsonWriter writer, EnableCashloadResponse value) throws IOException {
            Intrinsics.checkParameterIsNotNull(writer, "writer");
            if (value == null) {
                writer.nullValue();
                return;
            }
            writer.beginObject();
            writer.name("allowableCashloadLimit");
            this.currencyTypeAdapter.write(writer, value.allowableCashloadLimit);
            writer.endObject();
        }
    }

    /* JADX INFO: compiled from: EnableCashloadResponse.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J,\u0010\u0003\u001a\n\u0012\u0004\u0012\u0002H\u0005\u0018\u00010\u0004\"\u0004\b\u0000\u0010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00050\tH\u0016¨\u0006\n"}, d2 = {"Lcom/amazon/collectandtransferservice/EnableCashloadResponse$AdapterFactory;", "Lcom/google/gson/TypeAdapterFactory;", "()V", "create", "Lcom/google/gson/TypeAdapter;", ExifInterface.GPS_DIRECTION_TRUE, "gson", "Lcom/google/gson/Gson;", "type", "Lcom/google/gson/reflect/TypeToken;", "RabbitAndroidCoralClients_release"}, k = 1, mv = {1, 1, 16})
    public static final class AdapterFactory implements TypeAdapterFactory {
        @Override // com.google.gson.TypeAdapterFactory
        public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
            if (Intrinsics.areEqual(type, a$$ExternalSyntheticOutline0.m(gson, "gson", type, "type", EnableCashloadResponse.class))) {
                return new PolymorphicAdapter(gson);
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: EnableCashloadResponse.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\u0003H\u0016J\b\u0010\b\u001a\u00020\tH\u0016J\u0012\u0010\n\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016R\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/amazon/collectandtransferservice/EnableCashloadResponse$Builder;", "", "from", "Lcom/amazon/collectandtransferservice/EnableCashloadResponse;", "(Lcom/amazon/collectandtransferservice/EnableCashloadResponse;)V", "allowableCashloadLimit", "Lcom/amazon/collectandtransferservice/Currency;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "toString", "", "withAllowableCashloadLimit", "RabbitAndroidCoralClients_release"}, k = 1, mv = {1, 1, 16})
    public static class Builder {
        public Currency allowableCashloadLimit;

        /* JADX WARN: Multi-variable type inference failed */
        public Builder() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public Builder(EnableCashloadResponse enableCashloadResponse) {
            this.allowableCashloadLimit = enableCashloadResponse != null ? enableCashloadResponse.allowableCashloadLimit : null;
        }

        public /* synthetic */ Builder(EnableCashloadResponse enableCashloadResponse, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : enableCashloadResponse);
        }

        public EnableCashloadResponse build() {
            return new EnableCashloadResponse(this);
        }

        public String toString() {
            return "EnableCashloadResponse(allowableCashloadLimit=" + this.allowableCashloadLimit + ')';
        }

        public Builder withAllowableCashloadLimit(Currency allowableCashloadLimit) {
            this.allowableCashloadLimit = allowableCashloadLimit;
            return this;
        }
    }

    /* JADX INFO: compiled from: EnableCashloadResponse.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\n\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0086\b¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\n\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\fH\u0007¢\u0006\u0004\b\n\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/amazon/collectandtransferservice/EnableCashloadResponse$Companion;", "", "<init>", "()V", "Lcom/amazon/collectandtransferservice/EnableCashloadResponse;", "copy", "Lkotlin/Function1;", "Lcom/amazon/collectandtransferservice/EnableCashloadResponse$Builder;", "", "block", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "(Lcom/amazon/collectandtransferservice/EnableCashloadResponse;Lkotlin/jvm/functions/Function1;)Lcom/amazon/collectandtransferservice/EnableCashloadResponse;", "Lcom/amazon/rabbit/coral/runtime/Consumer;", "consumer", "(Lcom/amazon/collectandtransferservice/EnableCashloadResponse;Lcom/amazon/rabbit/coral/runtime/Consumer;)Lcom/amazon/collectandtransferservice/EnableCashloadResponse;", "RabbitAndroidCoralClients_release"}, k = 1, mv = {1, 4, 0})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ EnableCashloadResponse build$default(Companion companion, EnableCashloadResponse enableCashloadResponse, Consumer consumer, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                enableCashloadResponse = null;
            }
            return companion.build(enableCashloadResponse, (Consumer<Builder>) consumer);
        }

        public static /* synthetic */ EnableCashloadResponse build$default(Companion companion, EnableCashloadResponse enableCashloadResponse, Function1 block, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                enableCashloadResponse = null;
            }
            Intrinsics.checkParameterIsNotNull(block, "block");
            Builder builder = new Builder(enableCashloadResponse);
            block.invoke(builder);
            return builder.build();
        }

        @JvmStatic
        public final EnableCashloadResponse build(EnableCashloadResponse copy, Consumer<Builder> consumer) {
            Intrinsics.checkParameterIsNotNull(consumer, "consumer");
            Builder builder = new Builder(copy);
            consumer.accept(builder);
            return builder.build();
        }

        public final EnableCashloadResponse build(EnableCashloadResponse copy, Function1<? super Builder, Unit> block) {
            Intrinsics.checkParameterIsNotNull(block, "block");
            Builder builder = new Builder(copy);
            block.invoke(builder);
            return builder.build();
        }

        @JvmStatic
        public final EnableCashloadResponse build(Consumer<Builder> consumer) {
            return build$default(this, (EnableCashloadResponse) null, consumer, 1, (Object) null);
        }
    }

    /* JADX INFO: compiled from: EnableCashloadResponse.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0002J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0018\u0010\u000f\u001a\u0004\u0018\u00010\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eJ\u001a\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\fH\u0016R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/amazon/collectandtransferservice/EnableCashloadResponse$PolymorphicAdapter;", "Lcom/amazon/collectandtransferservice/EnableCashloadResponse$Adapter;", "gson", "Lcom/google/gson/Gson;", "(Lcom/google/gson/Gson;)V", "enableCashloadExternalResponseSubTypeAdapter", "Lcom/google/gson/TypeAdapter;", "Lcom/amazon/collectandtransferservice/EnableCashloadExternalResponse;", "convertToSimpleType", "", "type", "read", "Lcom/amazon/collectandtransferservice/EnableCashloadResponse;", "reader", "Lcom/google/gson/stream/JsonReader;", "readType", "write", "", "writer", "Lcom/google/gson/stream/JsonWriter;", "value", "RabbitAndroidCoralClients_release"}, k = 1, mv = {1, 1, 16})
    public static class PolymorphicAdapter extends Adapter {
        private final TypeAdapter<EnableCashloadExternalResponse> enableCashloadExternalResponseSubTypeAdapter;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PolymorphicAdapter(Gson gson) {
            super(gson);
            Intrinsics.checkParameterIsNotNull(gson, "gson");
            TypeAdapter<EnableCashloadExternalResponse> adapter = gson.getAdapter(EnableCashloadExternalResponse.class);
            Intrinsics.checkExpressionValueIsNotNull(adapter, "gson.getAdapter(EnableCa…rnalResponse::class.java)");
            this.enableCashloadExternalResponseSubTypeAdapter = adapter;
        }

        private final String convertToSimpleType(String type) {
            return (String) StringsKt__StringsKt.split$default((CharSequence) type, new String[]{":"}, false, 0, 6, (Object) null).get(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.amazon.collectandtransferservice.EnableCashloadResponse.Adapter, com.google.gson.TypeAdapter
        public EnableCashloadResponse read(JsonReader reader) throws IOException {
            Intrinsics.checkParameterIsNotNull(reader, "reader");
            if (reader.peek() == JsonToken.NULL) {
                reader.nextNull();
                return null;
            }
            CoralJsonReader coralJsonReaderCoralTypeReader = CoralGsonSupportKt.coralTypeReader(reader);
            String strPeekCoralType = coralJsonReaderCoralTypeReader.peekCoralType();
            return strPeekCoralType != null ? readType(strPeekCoralType, coralJsonReaderCoralTypeReader) : readType("EnableCashloadResponse:http://internal.amazon.com/coral/com.amazon.collectandtransferservice/", coralJsonReaderCoralTypeReader);
        }

        public final EnableCashloadResponse readType(String type, JsonReader reader) throws IOException {
            Intrinsics.checkParameterIsNotNull(type, "type");
            Intrinsics.checkParameterIsNotNull(reader, "reader");
            String strConvertToSimpleType = convertToSimpleType(type);
            if (Intrinsics.areEqual(strConvertToSimpleType, convertToSimpleType("EnableCashloadExternalResponse:http://internal.amazon.com/coral/com.amazon.collectandtransferservice/"))) {
                return this.enableCashloadExternalResponseSubTypeAdapter.read(reader);
            }
            if (Intrinsics.areEqual(strConvertToSimpleType, convertToSimpleType("EnableCashloadResponse:http://internal.amazon.com/coral/com.amazon.collectandtransferservice/"))) {
                return super.read(reader);
            }
            Logger.log$default(CoralGsonSupportKt.getLogger(), TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Ignoring unknown EnableCashloadResponse sub type: ", strConvertToSimpleType), null, 2, null);
            reader.skipValue();
            return null;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.amazon.collectandtransferservice.EnableCashloadResponse.Adapter, com.google.gson.TypeAdapter
        public void write(JsonWriter writer, EnableCashloadResponse value) throws IOException {
            Intrinsics.checkParameterIsNotNull(writer, "writer");
            if (value == null) {
                writer.nullValue();
            } else if (value instanceof EnableCashloadExternalResponse) {
                this.enableCashloadExternalResponseSubTypeAdapter.write(writer, value);
            } else {
                super.write(writer, value);
            }
        }
    }

    public EnableCashloadResponse(Builder builder) {
        Intrinsics.checkParameterIsNotNull(builder, "builder");
        this.allowableCashloadLimit = builder.allowableCashloadLimit;
    }

    @JvmStatic
    public static final EnableCashloadResponse build(EnableCashloadResponse enableCashloadResponse, Consumer<Builder> consumer) {
        return INSTANCE.build(enableCashloadResponse, consumer);
    }

    @JvmStatic
    public static final EnableCashloadResponse build(Consumer<Builder> consumer) {
        return Companion.build$default(INSTANCE, (EnableCashloadResponse) null, consumer, 1, (Object) null);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!Intrinsics.areEqual(getClass(), other != null ? other.getClass() : null)) {
            return false;
        }
        if (other != null) {
            return Intrinsics.areEqual(this.allowableCashloadLimit, ((EnableCashloadResponse) other).allowableCashloadLimit);
        }
        throw new TypeCastException("null cannot be cast to non-null type com.amazon.collectandtransferservice.EnableCashloadResponse");
    }

    public int hashCode() {
        Currency currency = this.allowableCashloadLimit;
        if (currency != null) {
            return currency.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "EnableCashloadResponse(allowableCashloadLimit=" + this.allowableCashloadLimit + ')';
    }
}
