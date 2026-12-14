package aws.sdk.kotlin.services.rekognition.model;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: DetectModerationLabelsRequest.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class DetectModerationLabelsRequest {
    public static final Companion Companion = new Companion(0);
    public final Image image;

    /* JADX INFO: compiled from: DetectModerationLabelsRequest.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/DetectModerationLabelsRequest$Builder;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public Image image;
    }

    /* JADX INFO: compiled from: DetectModerationLabelsRequest.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/DetectModerationLabelsRequest$Companion;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public DetectModerationLabelsRequest(Builder builder) {
        this.image = builder.image;
    }

    public static DetectModerationLabelsRequest copy$default(DetectModerationLabelsRequest x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.rekognition.model.DetectModerationLabelsRequest$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(DetectModerationLabelsRequest.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        x2.getClass();
        builder.image = x2.image;
        block.invoke(builder);
        return new DetectModerationLabelsRequest(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || DetectModerationLabelsRequest.class != obj.getClass()) {
            return false;
        }
        return Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.image, ((DetectModerationLabelsRequest) obj).image) && Intrinsics.areEqual((Object) null, (Object) null);
    }

    public final int hashCode() {
        Image image = this.image;
        return (image != null ? image.hashCode() : 0) * 961;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DetectModerationLabelsRequest(humanLoopConfig=null,");
        sb.append("image=" + this.image + AbstractJsonLexerKt.COMMA);
        sb.append("minConfidence=null,projectVersion=null)");
        return sb.toString();
    }
}
