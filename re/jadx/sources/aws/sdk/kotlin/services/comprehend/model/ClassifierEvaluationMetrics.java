package aws.sdk.kotlin.services.comprehend.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: ClassifierEvaluationMetrics.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class ClassifierEvaluationMetrics {
    public static final Companion Companion = new Companion(0);
    public final Double accuracy;
    public final Double f1Score;
    public final Double hammingLoss;
    public final Double microF1Score;
    public final Double microPrecision;
    public final Double microRecall;
    public final Double precision;
    public final Double recall;

    /* JADX INFO: compiled from: ClassifierEvaluationMetrics.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/ClassifierEvaluationMetrics$Builder;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public Double accuracy;
        public Double f1Score;
        public Double hammingLoss;
        public Double microF1Score;
        public Double microPrecision;
        public Double microRecall;
        public Double precision;
        public Double recall;
    }

    /* JADX INFO: compiled from: ClassifierEvaluationMetrics.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/ClassifierEvaluationMetrics$Companion;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public ClassifierEvaluationMetrics(Builder builder) {
        this.accuracy = builder.accuracy;
        this.f1Score = builder.f1Score;
        this.hammingLoss = builder.hammingLoss;
        this.microF1Score = builder.microF1Score;
        this.microPrecision = builder.microPrecision;
        this.microRecall = builder.microRecall;
        this.precision = builder.precision;
        this.recall = builder.recall;
    }

    public static ClassifierEvaluationMetrics copy$default(ClassifierEvaluationMetrics x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.comprehend.model.ClassifierEvaluationMetrics$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(ClassifierEvaluationMetrics.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.accuracy = x2.accuracy;
        builder.f1Score = x2.f1Score;
        builder.hammingLoss = x2.hammingLoss;
        builder.microF1Score = x2.microF1Score;
        builder.microPrecision = x2.microPrecision;
        builder.microRecall = x2.microRecall;
        builder.precision = x2.precision;
        builder.recall = x2.recall;
        block.invoke(builder);
        return new ClassifierEvaluationMetrics(builder);
    }

    public final boolean equals(Object obj) {
        boolean zEquals;
        boolean zEquals2;
        boolean zEquals3;
        boolean zEquals4;
        boolean zEquals5;
        boolean zEquals6;
        boolean zEquals7;
        boolean zEquals8;
        if (this == obj) {
            return true;
        }
        if (obj == null || ClassifierEvaluationMetrics.class != obj.getClass()) {
            return false;
        }
        ClassifierEvaluationMetrics classifierEvaluationMetrics = (ClassifierEvaluationMetrics) obj;
        Double d2 = classifierEvaluationMetrics.recall;
        Double d3 = classifierEvaluationMetrics.precision;
        Double d4 = classifierEvaluationMetrics.microRecall;
        Double d5 = classifierEvaluationMetrics.microPrecision;
        Double d6 = classifierEvaluationMetrics.microF1Score;
        Double d7 = classifierEvaluationMetrics.hammingLoss;
        Double d8 = classifierEvaluationMetrics.f1Score;
        Double d9 = classifierEvaluationMetrics.accuracy;
        Double d10 = this.accuracy;
        if (d10 != null) {
            zEquals = d10.equals(d9);
        } else {
            zEquals = d9 == null;
        }
        if (!zEquals) {
            return false;
        }
        Double d11 = this.f1Score;
        if (d11 != null) {
            zEquals2 = d11.equals(d8);
        } else {
            zEquals2 = d8 == null;
        }
        if (!zEquals2) {
            return false;
        }
        Double d12 = this.hammingLoss;
        if (d12 != null) {
            zEquals3 = d12.equals(d7);
        } else {
            zEquals3 = d7 == null;
        }
        if (!zEquals3) {
            return false;
        }
        Double d13 = this.microF1Score;
        if (d13 != null) {
            zEquals4 = d13.equals(d6);
        } else {
            zEquals4 = d6 == null;
        }
        if (!zEquals4) {
            return false;
        }
        Double d14 = this.microPrecision;
        if (d14 != null) {
            zEquals5 = d14.equals(d5);
        } else {
            zEquals5 = d5 == null;
        }
        if (!zEquals5) {
            return false;
        }
        Double d15 = this.microRecall;
        if (d15 != null) {
            zEquals6 = d15.equals(d4);
        } else {
            zEquals6 = d4 == null;
        }
        if (!zEquals6) {
            return false;
        }
        Double d16 = this.precision;
        if (d16 != null) {
            zEquals7 = d16.equals(d3);
        } else {
            zEquals7 = d3 == null;
        }
        if (!zEquals7) {
            return false;
        }
        Double d17 = this.recall;
        if (d17 != null) {
            zEquals8 = d17.equals(d2);
        } else {
            zEquals8 = d2 == null;
        }
        return zEquals8;
    }

    public final int hashCode() {
        Double d2 = this.accuracy;
        int iHashCode = (d2 != null ? d2.hashCode() : 0) * 31;
        Double d3 = this.f1Score;
        int iHashCode2 = (iHashCode + (d3 != null ? d3.hashCode() : 0)) * 31;
        Double d4 = this.hammingLoss;
        int iHashCode3 = (iHashCode2 + (d4 != null ? d4.hashCode() : 0)) * 31;
        Double d5 = this.microF1Score;
        int iHashCode4 = (iHashCode3 + (d5 != null ? d5.hashCode() : 0)) * 31;
        Double d6 = this.microPrecision;
        int iHashCode5 = (iHashCode4 + (d6 != null ? d6.hashCode() : 0)) * 31;
        Double d7 = this.microRecall;
        int iHashCode6 = (iHashCode5 + (d7 != null ? d7.hashCode() : 0)) * 31;
        Double d8 = this.precision;
        int iHashCode7 = (iHashCode6 + (d8 != null ? d8.hashCode() : 0)) * 31;
        Double d9 = this.recall;
        return iHashCode7 + (d9 != null ? d9.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ClassifierEvaluationMetrics(");
        sb.append("accuracy=" + this.accuracy + AbstractJsonLexerKt.COMMA);
        sb.append("f1Score=" + this.f1Score + AbstractJsonLexerKt.COMMA);
        sb.append("hammingLoss=" + this.hammingLoss + AbstractJsonLexerKt.COMMA);
        sb.append("microF1Score=" + this.microF1Score + AbstractJsonLexerKt.COMMA);
        sb.append("microPrecision=" + this.microPrecision + AbstractJsonLexerKt.COMMA);
        sb.append("microRecall=" + this.microRecall + AbstractJsonLexerKt.COMMA);
        sb.append("precision=" + this.precision + AbstractJsonLexerKt.COMMA);
        StringBuilder sb2 = new StringBuilder("recall=");
        sb2.append(this.recall);
        sb.append(sb2.toString());
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
