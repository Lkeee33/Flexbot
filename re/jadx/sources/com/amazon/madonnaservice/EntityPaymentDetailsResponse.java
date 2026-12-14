package com.amazon.madonnaservice;

import androidx.room.RoomMasterTable$$ExternalSyntheticOutline0;
import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes25.dex */
@JsonAdapter(nullSafe = false, value = AdapterFactory.class)
public class EntityPaymentDetailsResponse {
    public final List<EntityPaymentDetails> paymentDetailsList;
    public final String responseCode;
    public final String responseMessage;

    public static class Adapter extends TypeAdapter<EntityPaymentDetailsResponse> {
        private static final Logger log = Logger.getLogger("RabbitParser");
        private TypeAdapter<List<EntityPaymentDetails>> EntityPaymentDetailsListTypeAdapter;

        public Adapter(Gson gson) {
            this.EntityPaymentDetailsListTypeAdapter = gson.getAdapter(new TypeToken<List<EntityPaymentDetails>>() { // from class: com.amazon.madonnaservice.EntityPaymentDetailsResponse.Adapter.1
            });
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        public EntityPaymentDetailsResponse read(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            Builder builder = new Builder();
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if (jsonReader.peek() == JsonToken.NULL) {
                    jsonReader.nextNull();
                } else {
                    try {
                        int iHashCode = strNextName.hashCode();
                        if (iHashCode != 1438723534) {
                            if (iHashCode != 1547331718) {
                                if (iHashCode == 1880767514 && strNextName.equals("paymentDetailsList")) {
                                    builder.paymentDetailsList = this.EntityPaymentDetailsListTypeAdapter.read(jsonReader);
                                } else {
                                    jsonReader.skipValue();
                                }
                            } else if (strNextName.equals("responseMessage")) {
                                builder.responseMessage = jsonReader.nextString();
                            } else {
                                jsonReader.skipValue();
                            }
                        } else if (strNextName.equals("responseCode")) {
                            builder.responseCode = jsonReader.nextString();
                        } else {
                            jsonReader.skipValue();
                        }
                    } catch (IllegalArgumentException | NullPointerException e2) {
                        RoomMasterTable$$ExternalSyntheticOutline0.m(strNextName, " failed to parse when parsing EntityPaymentDetailsResponse.", log, Level.INFO, e2);
                    }
                }
            }
            jsonReader.endObject();
            return builder.build();
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter, EntityPaymentDetailsResponse entityPaymentDetailsResponse) throws IOException {
            if (entityPaymentDetailsResponse == null) {
                jsonWriter.nullValue();
                return;
            }
            jsonWriter.beginObject();
            jsonWriter.name("paymentDetailsList");
            this.EntityPaymentDetailsListTypeAdapter.write(jsonWriter, entityPaymentDetailsResponse.paymentDetailsList);
            jsonWriter.name("responseCode");
            jsonWriter.value(entityPaymentDetailsResponse.responseCode);
            jsonWriter.name("responseMessage");
            jsonWriter.value(entityPaymentDetailsResponse.responseMessage);
            jsonWriter.endObject();
        }
    }

    public static class AdapterFactory implements TypeAdapterFactory {
        @Override // com.google.gson.TypeAdapterFactory
        public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
            if (typeToken.equals(TypeToken.get(EntityPaymentDetailsResponse.class))) {
                return new Adapter(gson);
            }
            return null;
        }
    }

    public static class Builder {
        public List<EntityPaymentDetails> paymentDetailsList;
        public String responseCode;
        public String responseMessage;

        public Builder() {
        }

        public Builder(EntityPaymentDetailsResponse entityPaymentDetailsResponse) {
            this.paymentDetailsList = entityPaymentDetailsResponse.paymentDetailsList;
            this.responseCode = entityPaymentDetailsResponse.responseCode;
            this.responseMessage = entityPaymentDetailsResponse.responseMessage;
        }

        public EntityPaymentDetailsResponse build() {
            return new EntityPaymentDetailsResponse(this);
        }

        public Builder withPaymentDetailsList(List<EntityPaymentDetails> list) {
            this.paymentDetailsList = list;
            return this;
        }

        public Builder withResponseCode(String str) {
            this.responseCode = str;
            return this;
        }

        public Builder withResponseMessage(String str) {
            this.responseMessage = str;
            return this;
        }
    }

    private EntityPaymentDetailsResponse(Builder builder) {
        this.responseCode = builder.responseCode;
        this.paymentDetailsList = (List) MoreObjects.firstNonNull(builder.paymentDetailsList, Collections.EMPTY_LIST);
        this.responseMessage = builder.responseMessage;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            EntityPaymentDetailsResponse entityPaymentDetailsResponse = (EntityPaymentDetailsResponse) obj;
            if (Objects.equal(this.paymentDetailsList, entityPaymentDetailsResponse.paymentDetailsList) && Objects.equal(this.responseCode, entityPaymentDetailsResponse.responseCode) && Objects.equal(this.responseMessage, entityPaymentDetailsResponse.responseMessage)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hashCode(this.paymentDetailsList, this.responseCode, this.responseMessage);
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add(this.paymentDetailsList, "paymentDetailsList");
        stringHelper.add(this.responseCode, "responseCode");
        stringHelper.add(this.responseMessage, "responseMessage");
        return stringHelper.toString();
    }
}
