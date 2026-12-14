package aws.sdk.kotlin.services.rekognition.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: MediaAnalysisResults.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class MediaAnalysisResults {
    public static final Companion Companion = new Companion(0);
    public final MediaAnalysisModelVersions modelVersions;
    public final S3Object s3Object;

    /* JADX INFO: compiled from: MediaAnalysisResults.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/MediaAnalysisResults$Builder;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public MediaAnalysisModelVersions modelVersions;
        public S3Object s3Object;
    }

    /* JADX INFO: compiled from: MediaAnalysisResults.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/MediaAnalysisResults$Companion;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public MediaAnalysisResults(Builder builder) {
        this.modelVersions = builder.modelVersions;
        this.s3Object = builder.s3Object;
    }

    public static MediaAnalysisResults copy$default(MediaAnalysisResults x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.rekognition.model.MediaAnalysisResults$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(MediaAnalysisResults.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.modelVersions = x2.modelVersions;
        builder.s3Object = x2.s3Object;
        block.invoke(builder);
        return new MediaAnalysisResults(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || MediaAnalysisResults.class != obj.getClass()) {
            return false;
        }
        MediaAnalysisResults mediaAnalysisResults = (MediaAnalysisResults) obj;
        return Intrinsics.areEqual(this.modelVersions, mediaAnalysisResults.modelVersions) && Intrinsics.areEqual(this.s3Object, mediaAnalysisResults.s3Object);
    }

    public final int hashCode() {
        MediaAnalysisModelVersions mediaAnalysisModelVersions = this.modelVersions;
        int iHashCode = (mediaAnalysisModelVersions != null ? mediaAnalysisModelVersions.hashCode() : 0) * 31;
        S3Object s3Object = this.s3Object;
        return iHashCode + (s3Object != null ? s3Object.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MediaAnalysisResults(");
        sb.append("modelVersions=" + this.modelVersions + AbstractJsonLexerKt.COMMA);
        StringBuilder sb2 = new StringBuilder("s3Object=");
        sb2.append(this.s3Object);
        sb.append(sb2.toString());
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
