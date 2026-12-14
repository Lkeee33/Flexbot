package aws.sdk.kotlin.services.rekognition.model;

import aws.sdk.kotlin.services.comprehend.model.BoundingBox$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: DetectLabelsImageQuality.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class DetectLabelsImageQuality {
    public static final Companion Companion = new Companion(0);
    public final Float brightness;
    public final Float contrast;
    public final Float sharpness;

    /* JADX INFO: compiled from: DetectLabelsImageQuality.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/DetectLabelsImageQuality$Builder;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public Float brightness;
        public Float contrast;
        public Float sharpness;
    }

    /* JADX INFO: compiled from: DetectLabelsImageQuality.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/DetectLabelsImageQuality$Companion;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public DetectLabelsImageQuality(Builder builder) {
        this.brightness = builder.brightness;
        this.contrast = builder.contrast;
        this.sharpness = builder.sharpness;
    }

    public static DetectLabelsImageQuality copy$default(DetectLabelsImageQuality x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.rekognition.model.DetectLabelsImageQuality$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(DetectLabelsImageQuality.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.brightness = x2.brightness;
        builder.contrast = x2.contrast;
        builder.sharpness = x2.sharpness;
        block.invoke(builder);
        return new DetectLabelsImageQuality(builder);
    }

    public final boolean equals(Object obj) {
        boolean zEquals;
        boolean zEquals2;
        boolean zEquals3;
        if (this == obj) {
            return true;
        }
        if (obj == null || DetectLabelsImageQuality.class != obj.getClass()) {
            return false;
        }
        DetectLabelsImageQuality detectLabelsImageQuality = (DetectLabelsImageQuality) obj;
        Float f2 = detectLabelsImageQuality.sharpness;
        Float f3 = detectLabelsImageQuality.contrast;
        Float f4 = detectLabelsImageQuality.brightness;
        Float f5 = this.brightness;
        if (f5 != null) {
            zEquals = f5.equals(f4);
        } else {
            zEquals = f4 == null;
        }
        if (!zEquals) {
            return false;
        }
        Float f6 = this.contrast;
        if (f6 != null) {
            zEquals2 = f6.equals(f3);
        } else {
            zEquals2 = f3 == null;
        }
        if (!zEquals2) {
            return false;
        }
        Float f7 = this.sharpness;
        if (f7 != null) {
            zEquals3 = f7.equals(f2);
        } else {
            zEquals3 = f2 == null;
        }
        return zEquals3;
    }

    public final int hashCode() {
        Float f2 = this.brightness;
        int iHashCode = (f2 != null ? f2.hashCode() : 0) * 31;
        Float f3 = this.contrast;
        int iHashCode2 = (iHashCode + (f3 != null ? f3.hashCode() : 0)) * 31;
        Float f4 = this.sharpness;
        return iHashCode2 + (f4 != null ? f4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DetectLabelsImageQuality(");
        StringBuilder sbM = BoundingBox$$ExternalSyntheticOutline0.m(BoundingBox$$ExternalSyntheticOutline0.m(new StringBuilder("brightness="), this.brightness, AbstractJsonLexerKt.COMMA, sb, "contrast="), this.contrast, AbstractJsonLexerKt.COMMA, sb, "sharpness=");
        sbM.append(this.sharpness);
        sb.append(sbM.toString());
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
