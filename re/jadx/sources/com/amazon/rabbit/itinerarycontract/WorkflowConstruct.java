package com.amazon.rabbit.itinerarycontract;

import a.c$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface;
import com.amazon.rabbit.android.data.deg.EnrichmentsDaoConstants;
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

/* JADX INFO: compiled from: WorkflowConstruct.kt */
/* JADX INFO: loaded from: classes8.dex */
@JsonAdapter(nullSafe = false, value = AdapterFactory.class)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0004\u0012\u0013\u0014\u0015B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0006H\u0016R\u0010\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/itinerarycontract/WorkflowConstruct;", "", "builder", "Lcom/amazon/rabbit/itinerarycontract/WorkflowConstruct$Builder;", "(Lcom/amazon/rabbit/itinerarycontract/WorkflowConstruct$Builder;)V", "data", "", EnrichmentsDaoConstants.COL_EXPECTED_EXECUTOR_TARGET_ID, "targetType", "Lcom/amazon/rabbit/itinerarycontract/TargetType;", "type", "Lcom/amazon/rabbit/itinerarycontract/WorkflowConstructType;", "equals", "", "other", "hashCode", "", "toString", "Adapter", "AdapterFactory", "Builder", "Companion", "RabbitOnRoadCoralClients-Kotlin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class WorkflowConstruct {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public final String data;
    public final String targetId;
    public final TargetType targetType;
    public final WorkflowConstructType type;

    /* JADX INFO: compiled from: WorkflowConstruct.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0012\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u001a\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002H\u0016R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/itinerarycontract/WorkflowConstruct$Adapter;", "Lcom/google/gson/TypeAdapter;", "Lcom/amazon/rabbit/itinerarycontract/WorkflowConstruct;", "gson", "Lcom/google/gson/Gson;", "(Lcom/google/gson/Gson;)V", "targetTypeTypeAdapter", "Lcom/amazon/rabbit/itinerarycontract/TargetType;", "workflowConstructTypeTypeAdapter", "Lcom/amazon/rabbit/itinerarycontract/WorkflowConstructType;", "read", "reader", "Lcom/google/gson/stream/JsonReader;", "write", "", "writer", "Lcom/google/gson/stream/JsonWriter;", "value", "RabbitOnRoadCoralClients-Kotlin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Adapter extends TypeAdapter<WorkflowConstruct> {
        private final TypeAdapter<TargetType> targetTypeTypeAdapter;
        private final TypeAdapter<WorkflowConstructType> workflowConstructTypeTypeAdapter;

        public Adapter(Gson gson) {
            Intrinsics.checkNotNullParameter(gson, "gson");
            Type type = new TypeToken<TargetType>() { // from class: com.amazon.rabbit.itinerarycontract.WorkflowConstruct$Adapter$special$$inlined$adapter$1
            }.getType();
            Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
            TypeAdapter<TargetType> adapter = gson.getAdapter(TypeToken.get(CoralGsonSupportKt.removeTypeBounds(type)));
            Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.google.gson.TypeAdapter<T of com.amazon.rabbit.coral.runtime.CoralGsonSupportKt.adapter>");
            this.targetTypeTypeAdapter = adapter;
            Type type2 = new TypeToken<WorkflowConstructType>() { // from class: com.amazon.rabbit.itinerarycontract.WorkflowConstruct$Adapter$special$$inlined$adapter$2
            }.getType();
            Intrinsics.checkNotNullExpressionValue(type2, "object : TypeToken<T>() {}.type");
            TypeAdapter<WorkflowConstructType> adapter2 = gson.getAdapter(TypeToken.get(CoralGsonSupportKt.removeTypeBounds(type2)));
            Intrinsics.checkNotNull(adapter2, "null cannot be cast to non-null type com.google.gson.TypeAdapter<T of com.amazon.rabbit.coral.runtime.CoralGsonSupportKt.adapter>");
            this.workflowConstructTypeTypeAdapter = adapter2;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.gson.TypeAdapter
        public WorkflowConstruct read(JsonReader reader) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            WorkflowConstruct workflowConstruct = null;
            Object[] objArr = 0;
            if (reader.peek() == JsonToken.NULL) {
                reader.nextNull();
                return null;
            }
            Builder builder = new Builder(workflowConstruct, 1, objArr == true ? 1 : 0);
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
                                    case -441951604:
                                        if (strNextName.equals(EnrichmentsDaoConstants.COL_EXPECTED_EXECUTOR_TARGET_ID)) {
                                            builder.targetId = reader.nextString();
                                        }
                                        break;
                                    case 3076010:
                                        if (strNextName.equals("data")) {
                                            builder.data = reader.nextString();
                                        }
                                        break;
                                    case 3575610:
                                        if (strNextName.equals("type")) {
                                            builder.type = this.workflowConstructTypeTypeAdapter.read(reader);
                                        }
                                        break;
                                    case 486622315:
                                        if (strNextName.equals("targetType")) {
                                            builder.targetType = this.targetTypeTypeAdapter.read(reader);
                                        }
                                        break;
                                    default:
                                        break;
                                }
                            } catch (IllegalArgumentException e2) {
                                CoralGsonSupportKt.getLogger().log("failed to parse WorkflowConstruct." + strNextName, e2);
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
        public void write(JsonWriter writer, WorkflowConstruct value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            if (value == null) {
                writer.nullValue();
                return;
            }
            writer.beginObject();
            writer.name("data");
            writer.value(value.data);
            writer.name(EnrichmentsDaoConstants.COL_EXPECTED_EXECUTOR_TARGET_ID);
            writer.value(value.targetId);
            writer.name("targetType");
            this.targetTypeTypeAdapter.write(writer, value.targetType);
            writer.name("type");
            this.workflowConstructTypeTypeAdapter.write(writer, value.type);
            writer.endObject();
        }
    }

    /* JADX INFO: compiled from: WorkflowConstruct.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J,\u0010\u0003\u001a\n\u0012\u0004\u0012\u0002H\u0005\u0018\u00010\u0004\"\u0004\b\u0000\u0010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00050\tH\u0016¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/itinerarycontract/WorkflowConstruct$AdapterFactory;", "Lcom/google/gson/TypeAdapterFactory;", "()V", "create", "Lcom/google/gson/TypeAdapter;", ExifInterface.GPS_DIRECTION_TRUE, "gson", "Lcom/google/gson/Gson;", "type", "Lcom/google/gson/reflect/TypeToken;", "RabbitOnRoadCoralClients-Kotlin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class AdapterFactory implements TypeAdapterFactory {
        @Override // com.google.gson.TypeAdapterFactory
        public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
            if (Intrinsics.areEqual(type, NativeModuleInitializer$$ExternalSyntheticLambda42.m(gson, "gson", type, "type", WorkflowConstruct.class))) {
                return new Adapter(gson);
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: WorkflowConstruct.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\f\u001a\u00020\u0003J\b\u0010\r\u001a\u00020\u0006H\u0016J\u0010\u0010\u000e\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\u000f\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\u0010\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0010\u0010\u0011\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u000bR\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/itinerarycontract/WorkflowConstruct$Builder;", "", "from", "Lcom/amazon/rabbit/itinerarycontract/WorkflowConstruct;", "(Lcom/amazon/rabbit/itinerarycontract/WorkflowConstruct;)V", "data", "", EnrichmentsDaoConstants.COL_EXPECTED_EXECUTOR_TARGET_ID, "targetType", "Lcom/amazon/rabbit/itinerarycontract/TargetType;", "type", "Lcom/amazon/rabbit/itinerarycontract/WorkflowConstructType;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "toString", "withData", "withTargetId", "withTargetType", "withType", "RabbitOnRoadCoralClients-Kotlin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Builder {
        public String data;
        public String targetId;
        public TargetType targetType;
        public WorkflowConstructType type;

        /* JADX WARN: Multi-variable type inference failed */
        public Builder() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public Builder(WorkflowConstruct workflowConstruct) {
            this.type = workflowConstruct != null ? workflowConstruct.type : null;
            this.data = workflowConstruct != null ? workflowConstruct.data : null;
            this.targetId = workflowConstruct != null ? workflowConstruct.targetId : null;
            this.targetType = workflowConstruct != null ? workflowConstruct.targetType : null;
        }

        public /* synthetic */ Builder(WorkflowConstruct workflowConstruct, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : workflowConstruct);
        }

        public final WorkflowConstruct build() {
            return new WorkflowConstruct(this);
        }

        public String toString() {
            return "WorkflowConstruct(data=" + this.data + ", targetId=" + this.targetId + ", targetType=" + this.targetType + ", type=" + this.type + ')';
        }

        public final Builder withData(String data) {
            this.data = data;
            return this;
        }

        public final Builder withTargetId(String targetId) {
            this.targetId = targetId;
            return this;
        }

        public final Builder withTargetType(TargetType targetType) {
            this.targetType = targetType;
            return this;
        }

        public final Builder withType(WorkflowConstructType type) {
            this.type = type;
            return this;
        }
    }

    /* JADX INFO: compiled from: WorkflowConstruct.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\n\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0086\bø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\n\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\fH\u0007¢\u0006\u0004\b\n\u0010\u000e\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/itinerarycontract/WorkflowConstruct$Companion;", "", "<init>", "()V", "Lcom/amazon/rabbit/itinerarycontract/WorkflowConstruct;", "copy", "Lkotlin/Function1;", "Lcom/amazon/rabbit/itinerarycontract/WorkflowConstruct$Builder;", "", "block", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "(Lcom/amazon/rabbit/itinerarycontract/WorkflowConstruct;Lkotlin/jvm/functions/Function1;)Lcom/amazon/rabbit/itinerarycontract/WorkflowConstruct;", "Lcom/amazon/rabbit/coral/runtime/Consumer;", "consumer", "(Lcom/amazon/rabbit/itinerarycontract/WorkflowConstruct;Lcom/amazon/rabbit/coral/runtime/Consumer;)Lcom/amazon/rabbit/itinerarycontract/WorkflowConstruct;", "RabbitOnRoadCoralClients-Kotlin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ WorkflowConstruct build$default(Companion companion, WorkflowConstruct workflowConstruct, Consumer consumer, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                workflowConstruct = null;
            }
            return companion.build(workflowConstruct, (Consumer<Builder>) consumer);
        }

        public static /* synthetic */ WorkflowConstruct build$default(Companion companion, WorkflowConstruct workflowConstruct, Function1 block, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                workflowConstruct = null;
            }
            Intrinsics.checkNotNullParameter(block, "block");
            Builder builder = new Builder(workflowConstruct);
            block.invoke(builder);
            return builder.build();
        }

        @JvmStatic
        public final WorkflowConstruct build(Consumer<Builder> consumer) {
            Intrinsics.checkNotNullParameter(consumer, "consumer");
            return build$default(this, (WorkflowConstruct) null, consumer, 1, (Object) null);
        }

        @JvmStatic
        public final WorkflowConstruct build(WorkflowConstruct copy, Consumer<Builder> consumer) {
            Intrinsics.checkNotNullParameter(consumer, "consumer");
            Builder builder = new Builder(copy);
            consumer.accept(builder);
            return builder.build();
        }

        public final WorkflowConstruct build(WorkflowConstruct copy, Function1<? super Builder, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            Builder builder = new Builder(copy);
            block.invoke(builder);
            return builder.build();
        }
    }

    public WorkflowConstruct(Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        WorkflowConstructType workflowConstructType = builder.type;
        if (workflowConstructType == null) {
            throw new IllegalArgumentException("Missing required field type");
        }
        this.type = workflowConstructType;
        String str = builder.data;
        if (str == null) {
            throw new IllegalArgumentException("Missing required field data");
        }
        this.data = str;
        String str2 = builder.targetId;
        if (str2 == null) {
            throw new IllegalArgumentException("Missing required field targetId");
        }
        this.targetId = str2;
        TargetType targetType = builder.targetType;
        if (targetType == null) {
            throw new IllegalArgumentException("Missing required field targetType");
        }
        this.targetType = targetType;
    }

    @JvmStatic
    public static final WorkflowConstruct build(Consumer<Builder> consumer) {
        return INSTANCE.build(consumer);
    }

    @JvmStatic
    public static final WorkflowConstruct build(WorkflowConstruct workflowConstruct, Consumer<Builder> consumer) {
        return INSTANCE.build(workflowConstruct, consumer);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!Intrinsics.areEqual(WorkflowConstruct.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.itinerarycontract.WorkflowConstruct");
        WorkflowConstruct workflowConstruct = (WorkflowConstruct) other;
        return Intrinsics.areEqual(this.data, workflowConstruct.data) && Intrinsics.areEqual(this.targetId, workflowConstruct.targetId) && this.targetType == workflowConstruct.targetType && this.type == workflowConstruct.type;
    }

    public int hashCode() {
        return this.type.hashCode() + ((this.targetType.hashCode() + c$$ExternalSyntheticOutline0.m(this.data.hashCode() * 31, 31, this.targetId)) * 31);
    }

    public String toString() {
        return "WorkflowConstruct(data=" + this.data + ", targetId=" + this.targetId + ", targetType=" + this.targetType + ", type=" + this.type + ')';
    }
}
