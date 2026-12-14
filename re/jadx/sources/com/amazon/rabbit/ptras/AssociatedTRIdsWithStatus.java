package com.amazon.rabbit.ptras;

import a.a$$ExternalSyntheticOutline0;
import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface;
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
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AssociatedTRIdsWithStatus.kt */
/* JADX INFO: loaded from: classes26.dex */
@JsonAdapter(nullSafe = false, value = AdapterFactory.class)
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0004\u000f\u0010\u0011\u0012B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\bH\u0016R\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/ptras/AssociatedTRIdsWithStatus;", "", "builder", "Lcom/amazon/rabbit/ptras/AssociatedTRIdsWithStatus$Builder;", "(Lcom/amazon/rabbit/ptras/AssociatedTRIdsWithStatus$Builder;)V", "assignmentStatusCode", "Lcom/amazon/rabbit/ptras/AssignmentStatusCode;", "trId", "", "equals", "", "other", "hashCode", "", "toString", "Adapter", "AdapterFactory", "Builder", "Companion", "RabbitAndroidCoralClients_release"}, k = 1, mv = {1, 1, 16})
public final class AssociatedTRIdsWithStatus {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public final AssignmentStatusCode assignmentStatusCode;
    public final String trId;

    /* JADX INFO: compiled from: AssociatedTRIdsWithStatus.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\nH\u0016J\u001a\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002H\u0016R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/ptras/AssociatedTRIdsWithStatus$Adapter;", "Lcom/google/gson/TypeAdapter;", "Lcom/amazon/rabbit/ptras/AssociatedTRIdsWithStatus;", "gson", "Lcom/google/gson/Gson;", "(Lcom/google/gson/Gson;)V", "assignmentStatusCodeTypeAdapter", "Lcom/amazon/rabbit/ptras/AssignmentStatusCode;", "read", "reader", "Lcom/google/gson/stream/JsonReader;", "write", "", "writer", "Lcom/google/gson/stream/JsonWriter;", "value", "RabbitAndroidCoralClients_release"}, k = 1, mv = {1, 1, 16})
    public static final class Adapter extends TypeAdapter<AssociatedTRIdsWithStatus> {
        private final TypeAdapter<AssignmentStatusCode> assignmentStatusCodeTypeAdapter;

        public Adapter(Gson gson) {
            Intrinsics.checkParameterIsNotNull(gson, "gson");
            Type type = new TypeToken<AssignmentStatusCode>() { // from class: com.amazon.rabbit.ptras.AssociatedTRIdsWithStatus$Adapter$$special$$inlined$adapter$1
            }.getType();
            Intrinsics.checkExpressionValueIsNotNull(type, "object : TypeToken<T>() {}.type");
            this.assignmentStatusCodeTypeAdapter = gson.getAdapter(TypeToken.get(CoralGsonSupportKt.removeTypeBounds(type)));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.gson.TypeAdapter
        public AssociatedTRIdsWithStatus read(JsonReader reader) throws IOException {
            Intrinsics.checkParameterIsNotNull(reader, "reader");
            AssociatedTRIdsWithStatus associatedTRIdsWithStatus = null;
            Object[] objArr = 0;
            if (reader.peek() == JsonToken.NULL) {
                reader.nextNull();
                return null;
            }
            Builder builder = new Builder(associatedTRIdsWithStatus, 1, objArr == true ? 1 : 0);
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
                                if (iHashCode != 3567673) {
                                    if (iHashCode == 2041687980 && strNextName.equals("assignmentStatusCode")) {
                                        builder.assignmentStatusCode = this.assignmentStatusCodeTypeAdapter.read(reader);
                                    }
                                } else if (strNextName.equals("trId")) {
                                    builder.trId = reader.nextString();
                                }
                            } catch (IllegalArgumentException e2) {
                                CoralGsonSupportKt.getLogger().log("failed to parse AssociatedTRIdsWithStatus." + strNextName, e2);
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
        public void write(JsonWriter writer, AssociatedTRIdsWithStatus value) throws IOException {
            Intrinsics.checkParameterIsNotNull(writer, "writer");
            if (value == null) {
                writer.nullValue();
                return;
            }
            writer.beginObject();
            writer.name("assignmentStatusCode");
            this.assignmentStatusCodeTypeAdapter.write(writer, value.assignmentStatusCode);
            writer.name("trId");
            writer.value(value.trId);
            writer.endObject();
        }
    }

    /* JADX INFO: compiled from: AssociatedTRIdsWithStatus.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J,\u0010\u0003\u001a\n\u0012\u0004\u0012\u0002H\u0005\u0018\u00010\u0004\"\u0004\b\u0000\u0010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00050\tH\u0016¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/ptras/AssociatedTRIdsWithStatus$AdapterFactory;", "Lcom/google/gson/TypeAdapterFactory;", "()V", "create", "Lcom/google/gson/TypeAdapter;", ExifInterface.GPS_DIRECTION_TRUE, "gson", "Lcom/google/gson/Gson;", "type", "Lcom/google/gson/reflect/TypeToken;", "RabbitAndroidCoralClients_release"}, k = 1, mv = {1, 1, 16})
    public static final class AdapterFactory implements TypeAdapterFactory {
        @Override // com.google.gson.TypeAdapterFactory
        public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
            if (Intrinsics.areEqual(type, a$$ExternalSyntheticOutline0.m(gson, "gson", type, "type", AssociatedTRIdsWithStatus.class))) {
                return new Adapter(gson);
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: AssociatedTRIdsWithStatus.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\t\u001a\u00020\u0003J\b\u0010\n\u001a\u00020\bH\u0016J\u0010\u0010\u000b\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\f\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\bR\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/ptras/AssociatedTRIdsWithStatus$Builder;", "", "from", "Lcom/amazon/rabbit/ptras/AssociatedTRIdsWithStatus;", "(Lcom/amazon/rabbit/ptras/AssociatedTRIdsWithStatus;)V", "assignmentStatusCode", "Lcom/amazon/rabbit/ptras/AssignmentStatusCode;", "trId", "", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "toString", "withAssignmentStatusCode", "withTrId", "RabbitAndroidCoralClients_release"}, k = 1, mv = {1, 1, 16})
    public static final class Builder {
        public AssignmentStatusCode assignmentStatusCode;
        public String trId;

        /* JADX WARN: Multi-variable type inference failed */
        public Builder() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public Builder(AssociatedTRIdsWithStatus associatedTRIdsWithStatus) {
            this.trId = associatedTRIdsWithStatus != null ? associatedTRIdsWithStatus.trId : null;
            this.assignmentStatusCode = associatedTRIdsWithStatus != null ? associatedTRIdsWithStatus.assignmentStatusCode : null;
        }

        public /* synthetic */ Builder(AssociatedTRIdsWithStatus associatedTRIdsWithStatus, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : associatedTRIdsWithStatus);
        }

        public final AssociatedTRIdsWithStatus build() {
            return new AssociatedTRIdsWithStatus(this);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("AssociatedTRIdsWithStatus(assignmentStatusCode=");
            sb.append(this.assignmentStatusCode);
            sb.append(", trId=");
            return TwilightCalculator$$ExternalSyntheticOutline0.m(')', this.trId, sb);
        }

        public final Builder withAssignmentStatusCode(AssignmentStatusCode assignmentStatusCode) {
            this.assignmentStatusCode = assignmentStatusCode;
            return this;
        }

        public final Builder withTrId(String trId) {
            this.trId = trId;
            return this;
        }
    }

    /* JADX INFO: compiled from: AssociatedTRIdsWithStatus.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\n\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0086\b¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\n\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\fH\u0007¢\u0006\u0004\b\n\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/ptras/AssociatedTRIdsWithStatus$Companion;", "", "<init>", "()V", "Lcom/amazon/rabbit/ptras/AssociatedTRIdsWithStatus;", "copy", "Lkotlin/Function1;", "Lcom/amazon/rabbit/ptras/AssociatedTRIdsWithStatus$Builder;", "", "block", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "(Lcom/amazon/rabbit/ptras/AssociatedTRIdsWithStatus;Lkotlin/jvm/functions/Function1;)Lcom/amazon/rabbit/ptras/AssociatedTRIdsWithStatus;", "Lcom/amazon/rabbit/coral/runtime/Consumer;", "consumer", "(Lcom/amazon/rabbit/ptras/AssociatedTRIdsWithStatus;Lcom/amazon/rabbit/coral/runtime/Consumer;)Lcom/amazon/rabbit/ptras/AssociatedTRIdsWithStatus;", "RabbitAndroidCoralClients_release"}, k = 1, mv = {1, 4, 0})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ AssociatedTRIdsWithStatus build$default(Companion companion, AssociatedTRIdsWithStatus associatedTRIdsWithStatus, Consumer consumer, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                associatedTRIdsWithStatus = null;
            }
            return companion.build(associatedTRIdsWithStatus, (Consumer<Builder>) consumer);
        }

        public static /* synthetic */ AssociatedTRIdsWithStatus build$default(Companion companion, AssociatedTRIdsWithStatus associatedTRIdsWithStatus, Function1 block, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                associatedTRIdsWithStatus = null;
            }
            Intrinsics.checkParameterIsNotNull(block, "block");
            Builder builder = new Builder(associatedTRIdsWithStatus);
            block.invoke(builder);
            return builder.build();
        }

        @JvmStatic
        public final AssociatedTRIdsWithStatus build(Consumer<Builder> consumer) {
            return build$default(this, (AssociatedTRIdsWithStatus) null, consumer, 1, (Object) null);
        }

        @JvmStatic
        public final AssociatedTRIdsWithStatus build(AssociatedTRIdsWithStatus copy, Consumer<Builder> consumer) {
            Intrinsics.checkParameterIsNotNull(consumer, "consumer");
            Builder builder = new Builder(copy);
            consumer.accept(builder);
            return builder.build();
        }

        public final AssociatedTRIdsWithStatus build(AssociatedTRIdsWithStatus copy, Function1<? super Builder, Unit> block) {
            Intrinsics.checkParameterIsNotNull(block, "block");
            Builder builder = new Builder(copy);
            block.invoke(builder);
            return builder.build();
        }
    }

    public AssociatedTRIdsWithStatus(Builder builder) {
        Intrinsics.checkParameterIsNotNull(builder, "builder");
        this.trId = builder.trId;
        this.assignmentStatusCode = builder.assignmentStatusCode;
    }

    @JvmStatic
    public static final AssociatedTRIdsWithStatus build(Consumer<Builder> consumer) {
        return Companion.build$default(INSTANCE, (AssociatedTRIdsWithStatus) null, consumer, 1, (Object) null);
    }

    @JvmStatic
    public static final AssociatedTRIdsWithStatus build(AssociatedTRIdsWithStatus associatedTRIdsWithStatus, Consumer<Builder> consumer) {
        return INSTANCE.build(associatedTRIdsWithStatus, consumer);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!Intrinsics.areEqual(AssociatedTRIdsWithStatus.class, other != null ? other.getClass() : null)) {
            return false;
        }
        if (other == null) {
            throw new TypeCastException("null cannot be cast to non-null type com.amazon.rabbit.ptras.AssociatedTRIdsWithStatus");
        }
        AssociatedTRIdsWithStatus associatedTRIdsWithStatus = (AssociatedTRIdsWithStatus) other;
        return this.assignmentStatusCode == associatedTRIdsWithStatus.assignmentStatusCode && Intrinsics.areEqual(this.trId, associatedTRIdsWithStatus.trId);
    }

    public int hashCode() {
        AssignmentStatusCode assignmentStatusCode = this.assignmentStatusCode;
        int iHashCode = (assignmentStatusCode != null ? assignmentStatusCode.hashCode() : 0) * 31;
        String str = this.trId;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AssociatedTRIdsWithStatus(assignmentStatusCode=");
        sb.append(this.assignmentStatusCode);
        sb.append(", trId=");
        return TwilightCalculator$$ExternalSyntheticOutline0.m(')', this.trId, sb);
    }
}
