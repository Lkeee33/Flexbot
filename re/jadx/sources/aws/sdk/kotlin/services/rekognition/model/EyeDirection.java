package aws.sdk.kotlin.services.rekognition.model;

import aws.sdk.kotlin.services.comprehend.model.BoundingBox$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: EyeDirection.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class EyeDirection {
    public static final Companion Companion = new Companion(0);
    public final Float confidence;
    public final Float pitch;
    public final Float yaw;

    /* JADX INFO: compiled from: EyeDirection.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/EyeDirection$Builder;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public Float confidence;
        public Float pitch;
        public Float yaw;
    }

    /* JADX INFO: compiled from: EyeDirection.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/EyeDirection$Companion;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public EyeDirection(Builder builder) {
        this.confidence = builder.confidence;
        this.pitch = builder.pitch;
        this.yaw = builder.yaw;
    }

    public static EyeDirection copy$default(EyeDirection x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.rekognition.model.EyeDirection$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(EyeDirection.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.confidence = x2.confidence;
        builder.pitch = x2.pitch;
        builder.yaw = x2.yaw;
        block.invoke(builder);
        return new EyeDirection(builder);
    }

    public final boolean equals(Object obj) {
        boolean zEquals;
        boolean zEquals2;
        boolean zEquals3;
        if (this == obj) {
            return true;
        }
        if (obj == null || EyeDirection.class != obj.getClass()) {
            return false;
        }
        EyeDirection eyeDirection = (EyeDirection) obj;
        Float f2 = eyeDirection.yaw;
        Float f3 = eyeDirection.pitch;
        Float f4 = eyeDirection.confidence;
        Float f5 = this.confidence;
        if (f5 != null) {
            zEquals = f5.equals(f4);
        } else {
            zEquals = f4 == null;
        }
        if (!zEquals) {
            return false;
        }
        Float f6 = this.pitch;
        if (f6 != null) {
            zEquals2 = f6.equals(f3);
        } else {
            zEquals2 = f3 == null;
        }
        if (!zEquals2) {
            return false;
        }
        Float f7 = this.yaw;
        if (f7 != null) {
            zEquals3 = f7.equals(f2);
        } else {
            zEquals3 = f2 == null;
        }
        return zEquals3;
    }

    public final int hashCode() {
        Float f2 = this.confidence;
        int iHashCode = (f2 != null ? f2.hashCode() : 0) * 31;
        Float f3 = this.pitch;
        int iHashCode2 = (iHashCode + (f3 != null ? f3.hashCode() : 0)) * 31;
        Float f4 = this.yaw;
        return iHashCode2 + (f4 != null ? f4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EyeDirection(");
        StringBuilder sbM = BoundingBox$$ExternalSyntheticOutline0.m(BoundingBox$$ExternalSyntheticOutline0.m(new StringBuilder("confidence="), this.confidence, AbstractJsonLexerKt.COMMA, sb, "pitch="), this.pitch, AbstractJsonLexerKt.COMMA, sb, "yaw=");
        sbM.append(this.yaw);
        sb.append(sbM.toString());
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
