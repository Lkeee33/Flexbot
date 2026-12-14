package aws.sdk.kotlin.services.rekognition.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.caverock.androidsvg.SVGParser$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: MediaAnalysisJobFailureDetails.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class MediaAnalysisJobFailureDetails {
    public static final Companion Companion = new Companion(0);
    public final MediaAnalysisJobFailureCode code;
    public final String message;

    /* JADX INFO: compiled from: MediaAnalysisJobFailureDetails.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/MediaAnalysisJobFailureDetails$Builder;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public MediaAnalysisJobFailureCode code;
        public String message;
    }

    /* JADX INFO: compiled from: MediaAnalysisJobFailureDetails.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/MediaAnalysisJobFailureDetails$Companion;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public MediaAnalysisJobFailureDetails(Builder builder) {
        this.code = builder.code;
        this.message = builder.message;
    }

    public static MediaAnalysisJobFailureDetails copy$default(MediaAnalysisJobFailureDetails x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.rekognition.model.MediaAnalysisJobFailureDetails$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(MediaAnalysisJobFailureDetails.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.code = x2.code;
        builder.message = x2.message;
        block.invoke(builder);
        return new MediaAnalysisJobFailureDetails(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || MediaAnalysisJobFailureDetails.class != obj.getClass()) {
            return false;
        }
        MediaAnalysisJobFailureDetails mediaAnalysisJobFailureDetails = (MediaAnalysisJobFailureDetails) obj;
        return Intrinsics.areEqual(this.code, mediaAnalysisJobFailureDetails.code) && Intrinsics.areEqual(this.message, mediaAnalysisJobFailureDetails.message);
    }

    public final int hashCode() {
        MediaAnalysisJobFailureCode mediaAnalysisJobFailureCode = this.code;
        int iHashCode = (mediaAnalysisJobFailureCode != null ? mediaAnalysisJobFailureCode.hashCode() : 0) * 31;
        String str = this.message;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MediaAnalysisJobFailureDetails(");
        sb.append("code=" + this.code + AbstractJsonLexerKt.COMMA);
        return SVGParser$$ExternalSyntheticOutline0.m(new StringBuilder("message="), this.message, sb, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
