package aws.sdk.kotlin.services.rekognition.model;

import androidx.compose.runtime.ProduceFrameSignal$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: DetectLabelsImageForeground.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class DetectLabelsImageForeground {
    public static final Companion Companion = new Companion(0);
    public final ArrayList dominantColors;
    public final DetectLabelsImageQuality quality;

    /* JADX INFO: compiled from: DetectLabelsImageForeground.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/DetectLabelsImageForeground$Builder;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public ArrayList dominantColors;
        public DetectLabelsImageQuality quality;
    }

    /* JADX INFO: compiled from: DetectLabelsImageForeground.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/DetectLabelsImageForeground$Companion;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public DetectLabelsImageForeground(Builder builder) {
        this.dominantColors = builder.dominantColors;
        this.quality = builder.quality;
    }

    public static DetectLabelsImageForeground copy$default(DetectLabelsImageForeground x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.rekognition.model.DetectLabelsImageForeground$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(DetectLabelsImageForeground.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.dominantColors = x2.dominantColors;
        builder.quality = x2.quality;
        block.invoke(builder);
        return new DetectLabelsImageForeground(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || DetectLabelsImageForeground.class != obj.getClass()) {
            return false;
        }
        DetectLabelsImageForeground detectLabelsImageForeground = (DetectLabelsImageForeground) obj;
        return Intrinsics.areEqual(this.dominantColors, detectLabelsImageForeground.dominantColors) && Intrinsics.areEqual(this.quality, detectLabelsImageForeground.quality);
    }

    public final int hashCode() {
        ArrayList arrayList = this.dominantColors;
        int iHashCode = (arrayList != null ? arrayList.hashCode() : 0) * 31;
        DetectLabelsImageQuality detectLabelsImageQuality = this.quality;
        return iHashCode + (detectLabelsImageQuality != null ? detectLabelsImageQuality.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DetectLabelsImageForeground(");
        StringBuilder sbM = ProduceFrameSignal$$ExternalSyntheticOutline0.m(new StringBuilder("dominantColors="), this.dominantColors, AbstractJsonLexerKt.COMMA, sb, "quality=");
        sbM.append(this.quality);
        sb.append(sbM.toString());
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
