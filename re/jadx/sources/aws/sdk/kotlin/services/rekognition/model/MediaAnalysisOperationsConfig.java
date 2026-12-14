package aws.sdk.kotlin.services.rekognition.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MediaAnalysisOperationsConfig.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class MediaAnalysisOperationsConfig {
    public static final Companion Companion = new Companion(0);
    public final MediaAnalysisDetectModerationLabelsConfig detectModerationLabels;

    /* JADX INFO: compiled from: MediaAnalysisOperationsConfig.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/MediaAnalysisOperationsConfig$Builder;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public MediaAnalysisDetectModerationLabelsConfig detectModerationLabels;
    }

    /* JADX INFO: compiled from: MediaAnalysisOperationsConfig.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/MediaAnalysisOperationsConfig$Companion;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public MediaAnalysisOperationsConfig(Builder builder) {
        this.detectModerationLabels = builder.detectModerationLabels;
    }

    public static MediaAnalysisOperationsConfig copy$default(MediaAnalysisOperationsConfig x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.rekognition.model.MediaAnalysisOperationsConfig$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(MediaAnalysisOperationsConfig.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.detectModerationLabels = x2.detectModerationLabels;
        block.invoke(builder);
        return new MediaAnalysisOperationsConfig(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && MediaAnalysisOperationsConfig.class == obj.getClass() && Intrinsics.areEqual(this.detectModerationLabels, ((MediaAnalysisOperationsConfig) obj).detectModerationLabels);
    }

    public final int hashCode() {
        MediaAnalysisDetectModerationLabelsConfig mediaAnalysisDetectModerationLabelsConfig = this.detectModerationLabels;
        if (mediaAnalysisDetectModerationLabelsConfig != null) {
            return mediaAnalysisDetectModerationLabelsConfig.hashCode();
        }
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MediaAnalysisOperationsConfig(");
        sb.append("detectModerationLabels=" + this.detectModerationLabels);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
