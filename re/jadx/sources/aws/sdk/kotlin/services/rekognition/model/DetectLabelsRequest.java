package aws.sdk.kotlin.services.rekognition.model;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: DetectLabelsRequest.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class DetectLabelsRequest {
    public static final Companion Companion = new Companion(0);
    public final Image image;

    /* JADX INFO: compiled from: DetectLabelsRequest.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/DetectLabelsRequest$Builder;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public Image image;
    }

    /* JADX INFO: compiled from: DetectLabelsRequest.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/DetectLabelsRequest$Companion;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public DetectLabelsRequest(Builder builder) {
        this.image = builder.image;
    }

    public static DetectLabelsRequest copy$default(DetectLabelsRequest x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.rekognition.model.DetectLabelsRequest$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(DetectLabelsRequest.Builder builder) {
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
        return new DetectLabelsRequest(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || DetectLabelsRequest.class != obj.getClass()) {
            return false;
        }
        return Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.image, ((DetectLabelsRequest) obj).image) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null);
    }

    public final int hashCode() {
        Image image = this.image;
        return (image != null ? image.hashCode() : 0) * 29791;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DetectLabelsRequest(features=null,");
        sb.append("image=" + this.image + AbstractJsonLexerKt.COMMA);
        sb.append("maxLabels=null,minConfidence=null,settings=null)");
        return sb.toString();
    }
}
