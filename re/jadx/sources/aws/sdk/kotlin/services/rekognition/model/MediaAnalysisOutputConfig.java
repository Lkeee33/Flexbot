package aws.sdk.kotlin.services.rekognition.model;

import androidx.media3.common.util.Util$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.caverock.androidsvg.SVGParser$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: MediaAnalysisOutputConfig.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class MediaAnalysisOutputConfig {
    public static final Companion Companion = new Companion(0);
    public final String s3Bucket;
    public final String s3KeyPrefix;

    /* JADX INFO: compiled from: MediaAnalysisOutputConfig.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/MediaAnalysisOutputConfig$Builder;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public String s3Bucket;
        public String s3KeyPrefix;
    }

    /* JADX INFO: compiled from: MediaAnalysisOutputConfig.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/MediaAnalysisOutputConfig$Companion;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public MediaAnalysisOutputConfig(Builder builder) {
        String str = builder.s3Bucket;
        if (str == null) {
            throw new IllegalArgumentException("A non-null value must be provided for s3Bucket");
        }
        this.s3Bucket = str;
        this.s3KeyPrefix = builder.s3KeyPrefix;
    }

    public static MediaAnalysisOutputConfig copy$default(MediaAnalysisOutputConfig x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.rekognition.model.MediaAnalysisOutputConfig$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(MediaAnalysisOutputConfig.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.s3Bucket = x2.s3Bucket;
        builder.s3KeyPrefix = x2.s3KeyPrefix;
        block.invoke(builder);
        return new MediaAnalysisOutputConfig(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || MediaAnalysisOutputConfig.class != obj.getClass()) {
            return false;
        }
        MediaAnalysisOutputConfig mediaAnalysisOutputConfig = (MediaAnalysisOutputConfig) obj;
        return Intrinsics.areEqual(this.s3Bucket, mediaAnalysisOutputConfig.s3Bucket) && Intrinsics.areEqual(this.s3KeyPrefix, mediaAnalysisOutputConfig.s3KeyPrefix);
    }

    public final int hashCode() {
        int iHashCode = this.s3Bucket.hashCode() * 31;
        String str = this.s3KeyPrefix;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MediaAnalysisOutputConfig(");
        return SVGParser$$ExternalSyntheticOutline0.m(Util$$ExternalSyntheticOutline0.m(new StringBuilder("s3Bucket="), this.s3Bucket, AbstractJsonLexerKt.COMMA, sb, "s3KeyPrefix="), this.s3KeyPrefix, sb, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
