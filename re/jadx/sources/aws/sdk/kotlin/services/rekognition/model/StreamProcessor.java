package aws.sdk.kotlin.services.rekognition.model;

import androidx.media3.common.util.Util$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: StreamProcessor.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class StreamProcessor {
    public static final Companion Companion = new Companion(0);
    public final String name;
    public final StreamProcessorStatus status;

    /* JADX INFO: compiled from: StreamProcessor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/StreamProcessor$Builder;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public String name;
        public StreamProcessorStatus status;
    }

    /* JADX INFO: compiled from: StreamProcessor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/StreamProcessor$Companion;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public StreamProcessor(Builder builder) {
        this.name = builder.name;
        this.status = builder.status;
    }

    public static StreamProcessor copy$default(StreamProcessor x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.rekognition.model.StreamProcessor$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(StreamProcessor.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.name = x2.name;
        builder.status = x2.status;
        block.invoke(builder);
        return new StreamProcessor(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || StreamProcessor.class != obj.getClass()) {
            return false;
        }
        StreamProcessor streamProcessor = (StreamProcessor) obj;
        return Intrinsics.areEqual(this.name, streamProcessor.name) && Intrinsics.areEqual(this.status, streamProcessor.status);
    }

    public final int hashCode() {
        String str = this.name;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        StreamProcessorStatus streamProcessorStatus = this.status;
        return iHashCode + (streamProcessorStatus != null ? streamProcessorStatus.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StreamProcessor(");
        StringBuilder sbM = Util$$ExternalSyntheticOutline0.m(new StringBuilder("name="), this.name, AbstractJsonLexerKt.COMMA, sb, "status=");
        sbM.append(this.status);
        sb.append(sbM.toString());
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
