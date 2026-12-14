package aws.sdk.kotlin.services.rekognition.model;

import aws.sdk.kotlin.services.comprehend.model.BoundingBox$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: ImageQuality.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class ImageQuality {
    public static final Companion Companion = new Companion(0);
    public final Float brightness;
    public final Float sharpness;

    /* JADX INFO: compiled from: ImageQuality.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/ImageQuality$Builder;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public Float brightness;
        public Float sharpness;
    }

    /* JADX INFO: compiled from: ImageQuality.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/ImageQuality$Companion;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public ImageQuality(Builder builder) {
        this.brightness = builder.brightness;
        this.sharpness = builder.sharpness;
    }

    public static ImageQuality copy$default(ImageQuality x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.rekognition.model.ImageQuality$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(ImageQuality.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.brightness = x2.brightness;
        builder.sharpness = x2.sharpness;
        block.invoke(builder);
        return new ImageQuality(builder);
    }

    public final boolean equals(Object obj) {
        boolean zEquals;
        boolean zEquals2;
        if (this == obj) {
            return true;
        }
        if (obj == null || ImageQuality.class != obj.getClass()) {
            return false;
        }
        ImageQuality imageQuality = (ImageQuality) obj;
        Float f2 = imageQuality.sharpness;
        Float f3 = imageQuality.brightness;
        Float f4 = this.brightness;
        if (f4 != null) {
            zEquals = f4.equals(f3);
        } else {
            zEquals = f3 == null;
        }
        if (!zEquals) {
            return false;
        }
        Float f5 = this.sharpness;
        if (f5 != null) {
            zEquals2 = f5.equals(f2);
        } else {
            zEquals2 = f2 == null;
        }
        return zEquals2;
    }

    public final int hashCode() {
        Float f2 = this.brightness;
        int iHashCode = (f2 != null ? f2.hashCode() : 0) * 31;
        Float f3 = this.sharpness;
        return iHashCode + (f3 != null ? f3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImageQuality(");
        StringBuilder sbM = BoundingBox$$ExternalSyntheticOutline0.m(new StringBuilder("brightness="), this.brightness, AbstractJsonLexerKt.COMMA, sb, "sharpness=");
        sbM.append(this.sharpness);
        sb.append(sbM.toString());
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
