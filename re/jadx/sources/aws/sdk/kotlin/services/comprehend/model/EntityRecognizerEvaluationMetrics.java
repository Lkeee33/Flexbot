package aws.sdk.kotlin.services.comprehend.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: EntityRecognizerEvaluationMetrics.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class EntityRecognizerEvaluationMetrics {
    public static final Companion Companion = new Companion(0);
    public final Double f1Score;
    public final Double precision;
    public final Double recall;

    /* JADX INFO: compiled from: EntityRecognizerEvaluationMetrics.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/EntityRecognizerEvaluationMetrics$Builder;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public Double f1Score;
        public Double precision;
        public Double recall;
    }

    /* JADX INFO: compiled from: EntityRecognizerEvaluationMetrics.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/EntityRecognizerEvaluationMetrics$Companion;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public EntityRecognizerEvaluationMetrics(Builder builder) {
        this.f1Score = builder.f1Score;
        this.precision = builder.precision;
        this.recall = builder.recall;
    }

    public static EntityRecognizerEvaluationMetrics copy$default(EntityRecognizerEvaluationMetrics x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.comprehend.model.EntityRecognizerEvaluationMetrics$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(EntityRecognizerEvaluationMetrics.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.f1Score = x2.f1Score;
        builder.precision = x2.precision;
        builder.recall = x2.recall;
        block.invoke(builder);
        return new EntityRecognizerEvaluationMetrics(builder);
    }

    public final boolean equals(Object obj) {
        boolean zEquals;
        boolean zEquals2;
        boolean zEquals3;
        if (this == obj) {
            return true;
        }
        if (obj == null || EntityRecognizerEvaluationMetrics.class != obj.getClass()) {
            return false;
        }
        EntityRecognizerEvaluationMetrics entityRecognizerEvaluationMetrics = (EntityRecognizerEvaluationMetrics) obj;
        Double d2 = entityRecognizerEvaluationMetrics.recall;
        Double d3 = entityRecognizerEvaluationMetrics.precision;
        Double d4 = entityRecognizerEvaluationMetrics.f1Score;
        Double d5 = this.f1Score;
        if (d5 != null) {
            zEquals = d5.equals(d4);
        } else {
            zEquals = d4 == null;
        }
        if (!zEquals) {
            return false;
        }
        Double d6 = this.precision;
        if (d6 != null) {
            zEquals2 = d6.equals(d3);
        } else {
            zEquals2 = d3 == null;
        }
        if (!zEquals2) {
            return false;
        }
        Double d7 = this.recall;
        if (d7 != null) {
            zEquals3 = d7.equals(d2);
        } else {
            zEquals3 = d2 == null;
        }
        return zEquals3;
    }

    public final int hashCode() {
        Double d2 = this.f1Score;
        int iHashCode = (d2 != null ? d2.hashCode() : 0) * 31;
        Double d3 = this.precision;
        int iHashCode2 = (iHashCode + (d3 != null ? d3.hashCode() : 0)) * 31;
        Double d4 = this.recall;
        return iHashCode2 + (d4 != null ? d4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EntityRecognizerEvaluationMetrics(");
        sb.append("f1Score=" + this.f1Score + AbstractJsonLexerKt.COMMA);
        sb.append("precision=" + this.precision + AbstractJsonLexerKt.COMMA);
        StringBuilder sb2 = new StringBuilder("recall=");
        sb2.append(this.recall);
        sb.append(sb2.toString());
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
