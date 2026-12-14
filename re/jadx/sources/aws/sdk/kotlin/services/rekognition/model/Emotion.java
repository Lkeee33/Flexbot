package aws.sdk.kotlin.services.rekognition.model;

import aws.sdk.kotlin.services.comprehend.model.BoundingBox$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: Emotion.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class Emotion {
    public static final Companion Companion = new Companion(0);
    public final Float confidence;
    public final EmotionName type;

    /* JADX INFO: compiled from: Emotion.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/Emotion$Builder;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public Float confidence;
        public EmotionName type;
    }

    /* JADX INFO: compiled from: Emotion.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/Emotion$Companion;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public Emotion(Builder builder) {
        this.confidence = builder.confidence;
        this.type = builder.type;
    }

    public static Emotion copy$default(Emotion x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.rekognition.model.Emotion$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(Emotion.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.confidence = x2.confidence;
        builder.type = x2.type;
        block.invoke(builder);
        return new Emotion(builder);
    }

    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this == obj) {
            return true;
        }
        if (obj == null || Emotion.class != obj.getClass()) {
            return false;
        }
        Emotion emotion = (Emotion) obj;
        Float f2 = emotion.confidence;
        Float f3 = this.confidence;
        if (f3 != null) {
            zEquals = f3.equals(f2);
        } else {
            zEquals = f2 == null;
        }
        return zEquals && Intrinsics.areEqual(this.type, emotion.type);
    }

    public final int hashCode() {
        Float f2 = this.confidence;
        int iHashCode = (f2 != null ? f2.hashCode() : 0) * 31;
        EmotionName emotionName = this.type;
        return iHashCode + (emotionName != null ? emotionName.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Emotion(");
        StringBuilder sbM = BoundingBox$$ExternalSyntheticOutline0.m(new StringBuilder("confidence="), this.confidence, AbstractJsonLexerKt.COMMA, sb, "type=");
        sbM.append(this.type);
        sb.append(sbM.toString());
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
