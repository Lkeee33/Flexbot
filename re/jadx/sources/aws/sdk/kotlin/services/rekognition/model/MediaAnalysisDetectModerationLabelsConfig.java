package aws.sdk.kotlin.services.rekognition.model;

import aws.sdk.kotlin.services.comprehend.model.BoundingBox$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.caverock.androidsvg.SVGParser$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: MediaAnalysisDetectModerationLabelsConfig.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class MediaAnalysisDetectModerationLabelsConfig {
    public static final Companion Companion = new Companion(0);
    public final Float minConfidence;
    public final String projectVersion;

    /* JADX INFO: compiled from: MediaAnalysisDetectModerationLabelsConfig.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/MediaAnalysisDetectModerationLabelsConfig$Builder;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public Float minConfidence;
        public String projectVersion;
    }

    /* JADX INFO: compiled from: MediaAnalysisDetectModerationLabelsConfig.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/MediaAnalysisDetectModerationLabelsConfig$Companion;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public MediaAnalysisDetectModerationLabelsConfig(Builder builder) {
        this.minConfidence = builder.minConfidence;
        this.projectVersion = builder.projectVersion;
    }

    public static MediaAnalysisDetectModerationLabelsConfig copy$default(MediaAnalysisDetectModerationLabelsConfig x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.rekognition.model.MediaAnalysisDetectModerationLabelsConfig$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(MediaAnalysisDetectModerationLabelsConfig.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.minConfidence = x2.minConfidence;
        builder.projectVersion = x2.projectVersion;
        block.invoke(builder);
        return new MediaAnalysisDetectModerationLabelsConfig(builder);
    }

    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this == obj) {
            return true;
        }
        if (obj == null || MediaAnalysisDetectModerationLabelsConfig.class != obj.getClass()) {
            return false;
        }
        MediaAnalysisDetectModerationLabelsConfig mediaAnalysisDetectModerationLabelsConfig = (MediaAnalysisDetectModerationLabelsConfig) obj;
        Float f2 = mediaAnalysisDetectModerationLabelsConfig.minConfidence;
        Float f3 = this.minConfidence;
        if (f3 != null) {
            zEquals = f3.equals(f2);
        } else {
            zEquals = f2 == null;
        }
        return zEquals && Intrinsics.areEqual(this.projectVersion, mediaAnalysisDetectModerationLabelsConfig.projectVersion);
    }

    public final int hashCode() {
        Float f2 = this.minConfidence;
        int iHashCode = (f2 != null ? f2.hashCode() : 0) * 31;
        String str = this.projectVersion;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MediaAnalysisDetectModerationLabelsConfig(");
        return SVGParser$$ExternalSyntheticOutline0.m(BoundingBox$$ExternalSyntheticOutline0.m(new StringBuilder("minConfidence="), this.minConfidence, AbstractJsonLexerKt.COMMA, sb, "projectVersion="), this.projectVersion, sb, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
