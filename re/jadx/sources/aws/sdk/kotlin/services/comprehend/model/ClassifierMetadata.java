package aws.sdk.kotlin.services.comprehend.model;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ClassifierMetadata.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class ClassifierMetadata {
    public static final Companion Companion = new Companion(0);
    public final ClassifierEvaluationMetrics evaluationMetrics;
    public final Integer numberOfLabels;
    public final Integer numberOfTestDocuments;
    public final Integer numberOfTrainedDocuments;

    /* JADX INFO: compiled from: ClassifierMetadata.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/ClassifierMetadata$Builder;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public ClassifierEvaluationMetrics evaluationMetrics;
        public Integer numberOfLabels;
        public Integer numberOfTestDocuments;
        public Integer numberOfTrainedDocuments;
    }

    /* JADX INFO: compiled from: ClassifierMetadata.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/ClassifierMetadata$Companion;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public ClassifierMetadata(Builder builder) {
        this.evaluationMetrics = builder.evaluationMetrics;
        this.numberOfLabels = builder.numberOfLabels;
        this.numberOfTestDocuments = builder.numberOfTestDocuments;
        this.numberOfTrainedDocuments = builder.numberOfTrainedDocuments;
    }

    public static ClassifierMetadata copy$default(ClassifierMetadata x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.comprehend.model.ClassifierMetadata$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(ClassifierMetadata.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.evaluationMetrics = x2.evaluationMetrics;
        builder.numberOfLabels = x2.numberOfLabels;
        builder.numberOfTestDocuments = x2.numberOfTestDocuments;
        builder.numberOfTrainedDocuments = x2.numberOfTrainedDocuments;
        block.invoke(builder);
        return new ClassifierMetadata(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ClassifierMetadata.class != obj.getClass()) {
            return false;
        }
        ClassifierMetadata classifierMetadata = (ClassifierMetadata) obj;
        return Intrinsics.areEqual(this.evaluationMetrics, classifierMetadata.evaluationMetrics) && Intrinsics.areEqual(this.numberOfLabels, classifierMetadata.numberOfLabels) && Intrinsics.areEqual(this.numberOfTestDocuments, classifierMetadata.numberOfTestDocuments) && Intrinsics.areEqual(this.numberOfTrainedDocuments, classifierMetadata.numberOfTrainedDocuments);
    }

    public final int hashCode() {
        ClassifierEvaluationMetrics classifierEvaluationMetrics = this.evaluationMetrics;
        int iHashCode = (classifierEvaluationMetrics != null ? classifierEvaluationMetrics.hashCode() : 0) * 31;
        Integer num = this.numberOfLabels;
        int iIntValue = (iHashCode + (num != null ? num.intValue() : 0)) * 31;
        Integer num2 = this.numberOfTestDocuments;
        int iIntValue2 = (iIntValue + (num2 != null ? num2.intValue() : 0)) * 31;
        Integer num3 = this.numberOfTrainedDocuments;
        return iIntValue2 + (num3 != null ? num3.intValue() : 0);
    }

    public final String toString() {
        return "ClassifierMetadata(*** Sensitive Data Redacted ***)";
    }
}
