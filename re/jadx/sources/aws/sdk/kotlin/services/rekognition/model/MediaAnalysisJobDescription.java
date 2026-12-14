package aws.sdk.kotlin.services.rekognition.model;

import a.c$$ExternalSyntheticOutline0;
import androidx.core.content.LocusIdCompat$$ExternalSyntheticOutline0;
import androidx.media3.common.util.Util$$ExternalSyntheticOutline0;
import aws.smithy.kotlin.runtime.time.Instant;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: MediaAnalysisJobDescription.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class MediaAnalysisJobDescription {
    public static final Companion Companion = new Companion(0);
    public final Instant completionTimestamp;
    public final Instant creationTimestamp;
    public final MediaAnalysisJobFailureDetails failureDetails;
    public final MediaAnalysisInput input;
    public final String jobId;
    public final String jobName;
    public final String kmsKeyId;
    public final MediaAnalysisManifestSummary manifestSummary;
    public final MediaAnalysisOperationsConfig operationsConfig;
    public final MediaAnalysisOutputConfig outputConfig;
    public final MediaAnalysisResults results;
    public final MediaAnalysisJobStatus status;

    /* JADX INFO: compiled from: MediaAnalysisJobDescription.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/MediaAnalysisJobDescription$Builder;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public Instant completionTimestamp;
        public Instant creationTimestamp;
        public MediaAnalysisJobFailureDetails failureDetails;
        public MediaAnalysisInput input;
        public String jobId;
        public String jobName;
        public String kmsKeyId;
        public MediaAnalysisManifestSummary manifestSummary;
        public MediaAnalysisOperationsConfig operationsConfig;
        public MediaAnalysisOutputConfig outputConfig;
        public MediaAnalysisResults results;
        public MediaAnalysisJobStatus status;
    }

    /* JADX INFO: compiled from: MediaAnalysisJobDescription.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/MediaAnalysisJobDescription$Companion;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public MediaAnalysisJobDescription(Builder builder) {
        this.completionTimestamp = builder.completionTimestamp;
        Instant instant = builder.creationTimestamp;
        if (instant == null) {
            throw new IllegalArgumentException("A non-null value must be provided for creationTimestamp");
        }
        this.creationTimestamp = instant;
        this.failureDetails = builder.failureDetails;
        this.input = builder.input;
        String str = builder.jobId;
        if (str == null) {
            throw new IllegalArgumentException("A non-null value must be provided for jobId");
        }
        this.jobId = str;
        this.jobName = builder.jobName;
        this.kmsKeyId = builder.kmsKeyId;
        this.manifestSummary = builder.manifestSummary;
        this.operationsConfig = builder.operationsConfig;
        this.outputConfig = builder.outputConfig;
        this.results = builder.results;
        MediaAnalysisJobStatus mediaAnalysisJobStatus = builder.status;
        if (mediaAnalysisJobStatus == null) {
            throw new IllegalArgumentException("A non-null value must be provided for status");
        }
        this.status = mediaAnalysisJobStatus;
    }

    public static MediaAnalysisJobDescription copy$default(MediaAnalysisJobDescription x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.rekognition.model.MediaAnalysisJobDescription$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(MediaAnalysisJobDescription.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.completionTimestamp = x2.completionTimestamp;
        builder.creationTimestamp = x2.creationTimestamp;
        builder.failureDetails = x2.failureDetails;
        builder.input = x2.input;
        builder.jobId = x2.jobId;
        builder.jobName = x2.jobName;
        builder.kmsKeyId = x2.kmsKeyId;
        builder.manifestSummary = x2.manifestSummary;
        builder.operationsConfig = x2.operationsConfig;
        builder.outputConfig = x2.outputConfig;
        builder.results = x2.results;
        builder.status = x2.status;
        block.invoke(builder);
        return new MediaAnalysisJobDescription(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || MediaAnalysisJobDescription.class != obj.getClass()) {
            return false;
        }
        MediaAnalysisJobDescription mediaAnalysisJobDescription = (MediaAnalysisJobDescription) obj;
        return Intrinsics.areEqual(this.completionTimestamp, mediaAnalysisJobDescription.completionTimestamp) && Intrinsics.areEqual(this.creationTimestamp, mediaAnalysisJobDescription.creationTimestamp) && Intrinsics.areEqual(this.failureDetails, mediaAnalysisJobDescription.failureDetails) && Intrinsics.areEqual(this.input, mediaAnalysisJobDescription.input) && Intrinsics.areEqual(this.jobId, mediaAnalysisJobDescription.jobId) && Intrinsics.areEqual(this.jobName, mediaAnalysisJobDescription.jobName) && Intrinsics.areEqual(this.kmsKeyId, mediaAnalysisJobDescription.kmsKeyId) && Intrinsics.areEqual(this.manifestSummary, mediaAnalysisJobDescription.manifestSummary) && Intrinsics.areEqual(this.operationsConfig, mediaAnalysisJobDescription.operationsConfig) && Intrinsics.areEqual(this.outputConfig, mediaAnalysisJobDescription.outputConfig) && Intrinsics.areEqual(this.results, mediaAnalysisJobDescription.results) && Intrinsics.areEqual(this.status, mediaAnalysisJobDescription.status);
    }

    public final int hashCode() {
        Instant instant = this.completionTimestamp;
        int iHashCode = (this.creationTimestamp.value.hashCode() + ((instant != null ? instant.value.hashCode() : 0) * 31)) * 31;
        MediaAnalysisJobFailureDetails mediaAnalysisJobFailureDetails = this.failureDetails;
        int iHashCode2 = (iHashCode + (mediaAnalysisJobFailureDetails != null ? mediaAnalysisJobFailureDetails.hashCode() : 0)) * 31;
        MediaAnalysisInput mediaAnalysisInput = this.input;
        int iM = c$$ExternalSyntheticOutline0.m((iHashCode2 + (mediaAnalysisInput != null ? mediaAnalysisInput.hashCode() : 0)) * 31, 31, this.jobId);
        String str = this.jobName;
        int iHashCode3 = (iM + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.kmsKeyId;
        int iHashCode4 = (iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31;
        MediaAnalysisManifestSummary mediaAnalysisManifestSummary = this.manifestSummary;
        int iHashCode5 = (iHashCode4 + (mediaAnalysisManifestSummary != null ? mediaAnalysisManifestSummary.hashCode() : 0)) * 31;
        MediaAnalysisOperationsConfig mediaAnalysisOperationsConfig = this.operationsConfig;
        int iHashCode6 = (iHashCode5 + (mediaAnalysisOperationsConfig != null ? mediaAnalysisOperationsConfig.hashCode() : 0)) * 31;
        MediaAnalysisOutputConfig mediaAnalysisOutputConfig = this.outputConfig;
        int iHashCode7 = (iHashCode6 + (mediaAnalysisOutputConfig != null ? mediaAnalysisOutputConfig.hashCode() : 0)) * 31;
        MediaAnalysisResults mediaAnalysisResults = this.results;
        return this.status.hashCode() + ((iHashCode7 + (mediaAnalysisResults != null ? mediaAnalysisResults.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MediaAnalysisJobDescription(");
        StringBuilder sbM = LocusIdCompat$$ExternalSyntheticOutline0.m(LocusIdCompat$$ExternalSyntheticOutline0.m(new StringBuilder("completionTimestamp="), this.completionTimestamp, AbstractJsonLexerKt.COMMA, sb, "creationTimestamp="), this.creationTimestamp, AbstractJsonLexerKt.COMMA, sb, "failureDetails=");
        sbM.append(this.failureDetails);
        sbM.append(AbstractJsonLexerKt.COMMA);
        sb.append(sbM.toString());
        sb.append("input=" + this.input + AbstractJsonLexerKt.COMMA);
        StringBuilder sbM2 = Util$$ExternalSyntheticOutline0.m(Util$$ExternalSyntheticOutline0.m(Util$$ExternalSyntheticOutline0.m(new StringBuilder("jobId="), this.jobId, AbstractJsonLexerKt.COMMA, sb, "jobName="), this.jobName, AbstractJsonLexerKt.COMMA, sb, "kmsKeyId="), this.kmsKeyId, AbstractJsonLexerKt.COMMA, sb, "manifestSummary=");
        sbM2.append(this.manifestSummary);
        sbM2.append(AbstractJsonLexerKt.COMMA);
        sb.append(sbM2.toString());
        sb.append("operationsConfig=" + this.operationsConfig + AbstractJsonLexerKt.COMMA);
        sb.append("outputConfig=" + this.outputConfig + AbstractJsonLexerKt.COMMA);
        sb.append("results=" + this.results + AbstractJsonLexerKt.COMMA);
        StringBuilder sb2 = new StringBuilder("status=");
        sb2.append(this.status);
        sb.append(sb2.toString());
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
