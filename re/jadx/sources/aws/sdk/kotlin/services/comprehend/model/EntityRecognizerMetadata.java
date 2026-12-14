package aws.sdk.kotlin.services.comprehend.model;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EntityRecognizerMetadata.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class EntityRecognizerMetadata {
    public static final Companion Companion = new Companion(0);
    public final ArrayList entityTypes;
    public final EntityRecognizerEvaluationMetrics evaluationMetrics;
    public final Integer numberOfTestDocuments;
    public final Integer numberOfTrainedDocuments;

    /* JADX INFO: compiled from: EntityRecognizerMetadata.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/EntityRecognizerMetadata$Builder;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public ArrayList entityTypes;
        public EntityRecognizerEvaluationMetrics evaluationMetrics;
        public Integer numberOfTestDocuments;
        public Integer numberOfTrainedDocuments;
    }

    /* JADX INFO: compiled from: EntityRecognizerMetadata.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/EntityRecognizerMetadata$Companion;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public EntityRecognizerMetadata(Builder builder) {
        this.entityTypes = builder.entityTypes;
        this.evaluationMetrics = builder.evaluationMetrics;
        this.numberOfTestDocuments = builder.numberOfTestDocuments;
        this.numberOfTrainedDocuments = builder.numberOfTrainedDocuments;
    }

    public static EntityRecognizerMetadata copy$default(EntityRecognizerMetadata x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.comprehend.model.EntityRecognizerMetadata$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(EntityRecognizerMetadata.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.entityTypes = x2.entityTypes;
        builder.evaluationMetrics = x2.evaluationMetrics;
        builder.numberOfTestDocuments = x2.numberOfTestDocuments;
        builder.numberOfTrainedDocuments = x2.numberOfTrainedDocuments;
        block.invoke(builder);
        return new EntityRecognizerMetadata(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || EntityRecognizerMetadata.class != obj.getClass()) {
            return false;
        }
        EntityRecognizerMetadata entityRecognizerMetadata = (EntityRecognizerMetadata) obj;
        return Intrinsics.areEqual(this.entityTypes, entityRecognizerMetadata.entityTypes) && Intrinsics.areEqual(this.evaluationMetrics, entityRecognizerMetadata.evaluationMetrics) && Intrinsics.areEqual(this.numberOfTestDocuments, entityRecognizerMetadata.numberOfTestDocuments) && Intrinsics.areEqual(this.numberOfTrainedDocuments, entityRecognizerMetadata.numberOfTrainedDocuments);
    }

    public final int hashCode() {
        ArrayList arrayList = this.entityTypes;
        int iHashCode = (arrayList != null ? arrayList.hashCode() : 0) * 31;
        EntityRecognizerEvaluationMetrics entityRecognizerEvaluationMetrics = this.evaluationMetrics;
        int iHashCode2 = (iHashCode + (entityRecognizerEvaluationMetrics != null ? entityRecognizerEvaluationMetrics.hashCode() : 0)) * 31;
        Integer num = this.numberOfTestDocuments;
        int iIntValue = (iHashCode2 + (num != null ? num.intValue() : 0)) * 31;
        Integer num2 = this.numberOfTrainedDocuments;
        return iIntValue + (num2 != null ? num2.intValue() : 0);
    }

    public final String toString() {
        return "EntityRecognizerMetadata(*** Sensitive Data Redacted ***)";
    }
}
