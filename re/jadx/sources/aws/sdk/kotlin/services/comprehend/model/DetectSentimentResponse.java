package aws.sdk.kotlin.services.comprehend.model;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DetectSentimentResponse.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class DetectSentimentResponse {
    public static final Companion Companion = new Companion(0);
    public final SentimentType sentiment;
    public final SentimentScore sentimentScore;

    /* JADX INFO: compiled from: DetectSentimentResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/DetectSentimentResponse$Builder;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public SentimentType sentiment;
        public SentimentScore sentimentScore;
    }

    /* JADX INFO: compiled from: DetectSentimentResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/DetectSentimentResponse$Companion;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public DetectSentimentResponse(Builder builder) {
        this.sentiment = builder.sentiment;
        this.sentimentScore = builder.sentimentScore;
    }

    public static DetectSentimentResponse copy$default(DetectSentimentResponse x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.comprehend.model.DetectSentimentResponse$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(DetectSentimentResponse.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.sentiment = x2.sentiment;
        builder.sentimentScore = x2.sentimentScore;
        block.invoke(builder);
        return new DetectSentimentResponse(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || DetectSentimentResponse.class != obj.getClass()) {
            return false;
        }
        DetectSentimentResponse detectSentimentResponse = (DetectSentimentResponse) obj;
        return Intrinsics.areEqual(this.sentiment, detectSentimentResponse.sentiment) && Intrinsics.areEqual(this.sentimentScore, detectSentimentResponse.sentimentScore);
    }

    public final int hashCode() {
        SentimentType sentimentType = this.sentiment;
        int iHashCode = (sentimentType != null ? sentimentType.hashCode() : 0) * 31;
        SentimentScore sentimentScore = this.sentimentScore;
        return iHashCode + (sentimentScore != null ? sentimentScore.hashCode() : 0);
    }

    public final String toString() {
        return "DetectSentimentResponse(*** Sensitive Data Redacted ***)";
    }
}
