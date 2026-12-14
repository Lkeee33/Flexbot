package aws.sdk.kotlin.services.comprehend.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: SentimentScore.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class SentimentScore {
    public static final Companion Companion = new Companion(0);
    public final Float mixed;
    public final Float negative;
    public final Float neutral;
    public final Float positive;

    /* JADX INFO: compiled from: SentimentScore.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/SentimentScore$Builder;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public Float mixed;
        public Float negative;
        public Float neutral;
        public Float positive;
    }

    /* JADX INFO: compiled from: SentimentScore.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/SentimentScore$Companion;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public SentimentScore(Builder builder) {
        this.mixed = builder.mixed;
        this.negative = builder.negative;
        this.neutral = builder.neutral;
        this.positive = builder.positive;
    }

    public static SentimentScore copy$default(SentimentScore x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.comprehend.model.SentimentScore$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(SentimentScore.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.mixed = x2.mixed;
        builder.negative = x2.negative;
        builder.neutral = x2.neutral;
        builder.positive = x2.positive;
        block.invoke(builder);
        return new SentimentScore(builder);
    }

    public final boolean equals(Object obj) {
        boolean zEquals;
        boolean zEquals2;
        boolean zEquals3;
        boolean zEquals4;
        if (this == obj) {
            return true;
        }
        if (obj == null || SentimentScore.class != obj.getClass()) {
            return false;
        }
        SentimentScore sentimentScore = (SentimentScore) obj;
        Float f2 = sentimentScore.positive;
        Float f3 = sentimentScore.neutral;
        Float f4 = sentimentScore.negative;
        Float f5 = sentimentScore.mixed;
        Float f6 = this.mixed;
        if (f6 != null) {
            zEquals = f6.equals(f5);
        } else {
            zEquals = f5 == null;
        }
        if (!zEquals) {
            return false;
        }
        Float f7 = this.negative;
        if (f7 != null) {
            zEquals2 = f7.equals(f4);
        } else {
            zEquals2 = f4 == null;
        }
        if (!zEquals2) {
            return false;
        }
        Float f8 = this.neutral;
        if (f8 != null) {
            zEquals3 = f8.equals(f3);
        } else {
            zEquals3 = f3 == null;
        }
        if (!zEquals3) {
            return false;
        }
        Float f9 = this.positive;
        if (f9 != null) {
            zEquals4 = f9.equals(f2);
        } else {
            zEquals4 = f2 == null;
        }
        return zEquals4;
    }

    public final int hashCode() {
        Float f2 = this.mixed;
        int iHashCode = (f2 != null ? f2.hashCode() : 0) * 31;
        Float f3 = this.negative;
        int iHashCode2 = (iHashCode + (f3 != null ? f3.hashCode() : 0)) * 31;
        Float f4 = this.neutral;
        int iHashCode3 = (iHashCode2 + (f4 != null ? f4.hashCode() : 0)) * 31;
        Float f5 = this.positive;
        return iHashCode3 + (f5 != null ? f5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SentimentScore(");
        StringBuilder sbM = BoundingBox$$ExternalSyntheticOutline0.m(BoundingBox$$ExternalSyntheticOutline0.m(BoundingBox$$ExternalSyntheticOutline0.m(new StringBuilder("mixed="), this.mixed, AbstractJsonLexerKt.COMMA, sb, "negative="), this.negative, AbstractJsonLexerKt.COMMA, sb, "neutral="), this.neutral, AbstractJsonLexerKt.COMMA, sb, "positive=");
        sbM.append(this.positive);
        sb.append(sbM.toString());
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
