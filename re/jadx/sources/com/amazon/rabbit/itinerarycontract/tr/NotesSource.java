package com.amazon.rabbit.itinerarycontract.tr;

import com.amazon.rabbit.android.reusablephotocomponent.capturephoto.takephoto.TakePhotoTaskHandlerContractKt;
import com.amazon.rabbit.metrics.RouteAssignmentMetricsDelegateImpl;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NotesSource.kt */
/* JADX INFO: loaded from: classes8.dex */
@JsonAdapter(nullSafe = false, value = Adapter.class)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0087\u0001\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002\u000f\u0010B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/itinerarycontract/tr/NotesSource;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "toString", "DEXTER_UI", "TREASURE_TROVE", RouteAssignmentMetricsDelegateImpl.SUBTYPE.GSF, "CUSTOMER_SERVICE_CENTER", "DELIVERY_HINT", "COMP_WEBSITE_UI", TakePhotoTaskHandlerContractKt.DEFAULT, "Adapter", "Companion", "RabbitOnRoadCoralClients-Kotlin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public enum NotesSource {
    DEXTER_UI("DexterUI"),
    TREASURE_TROVE("TreasureTrove"),
    GSF(RouteAssignmentMetricsDelegateImpl.SUBTYPE.GSF),
    CUSTOMER_SERVICE_CENTER("CustomerServiceCenter"),
    DELIVERY_HINT("DELIVERY_HINT"),
    COMP_WEBSITE_UI("COMPWebsiteUI"),
    DEFAULT("");


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String value;

    /* JADX INFO: compiled from: NotesSource.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001a\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/itinerarycontract/tr/NotesSource$Adapter;", "Lcom/google/gson/TypeAdapter;", "Lcom/amazon/rabbit/itinerarycontract/tr/NotesSource;", "()V", "read", "reader", "Lcom/google/gson/stream/JsonReader;", "write", "", "writer", "Lcom/google/gson/stream/JsonWriter;", "v", "RabbitOnRoadCoralClients-Kotlin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Adapter extends TypeAdapter<NotesSource> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        public NotesSource read(JsonReader reader) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            if (reader.peek() == JsonToken.NULL) {
                reader.nextNull();
                return null;
            }
            Companion companion = NotesSource.INSTANCE;
            String strNextString = reader.nextString();
            Intrinsics.checkNotNullExpressionValue(strNextString, "reader.nextString()");
            return companion.forValue(strNextString);
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter writer, NotesSource v2) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            if (v2 == null) {
                writer.nullValue();
            } else {
                writer.value(v2.getValue());
            }
        }
    }

    /* JADX INFO: compiled from: NotesSource.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/itinerarycontract/tr/NotesSource$Companion;", "", "()V", "forValue", "Lcom/amazon/rabbit/itinerarycontract/tr/NotesSource;", "strValue", "", "RabbitOnRoadCoralClients-Kotlin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @JvmStatic
        public final NotesSource forValue(String strValue) {
            Intrinsics.checkNotNullParameter(strValue, "strValue");
            switch (strValue.hashCode()) {
                case -1473324046:
                    if (strValue.equals("DELIVERY_HINT")) {
                        return NotesSource.DELIVERY_HINT;
                    }
                    break;
                case 0:
                    if (strValue.equals("")) {
                        return NotesSource.DEFAULT;
                    }
                    break;
                case 70874:
                    if (strValue.equals(RouteAssignmentMetricsDelegateImpl.SUBTYPE.GSF)) {
                        return NotesSource.GSF;
                    }
                    break;
                case 1141971980:
                    if (strValue.equals("CustomerServiceCenter")) {
                        return NotesSource.CUSTOMER_SERVICE_CENTER;
                    }
                    break;
                case 1241324766:
                    if (strValue.equals("DexterUI")) {
                        return NotesSource.DEXTER_UI;
                    }
                    break;
                case 1384422033:
                    if (strValue.equals("TreasureTrove")) {
                        return NotesSource.TREASURE_TROVE;
                    }
                    break;
                case 1431317024:
                    if (strValue.equals("COMPWebsiteUI")) {
                        return NotesSource.COMP_WEBSITE_UI;
                    }
                    break;
            }
            throw new IllegalArgumentException("Enum without UNKNOWN received an unknown enum value: ".concat(strValue));
        }
    }

    NotesSource(String str) {
        this.value = str;
    }

    @JvmStatic
    public static final NotesSource forValue(String str) {
        return INSTANCE.forValue(str);
    }

    public final String getValue() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }
}
