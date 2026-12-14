package aws.sdk.kotlin.services.comprehend.model;

import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.caverock.androidsvg.SVGParser$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: EntityRecognizerMetadataEntityTypesListItem.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class EntityRecognizerMetadataEntityTypesListItem {
    public static final Companion Companion = new Companion(0);
    public final EntityTypesEvaluationMetrics evaluationMetrics;
    public final Integer numberOfTrainMentions;
    public final String type;

    /* JADX INFO: compiled from: EntityRecognizerMetadataEntityTypesListItem.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/EntityRecognizerMetadataEntityTypesListItem$Builder;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public EntityTypesEvaluationMetrics evaluationMetrics;
        public Integer numberOfTrainMentions;
        public String type;
    }

    /* JADX INFO: compiled from: EntityRecognizerMetadataEntityTypesListItem.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/EntityRecognizerMetadataEntityTypesListItem$Companion;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public EntityRecognizerMetadataEntityTypesListItem(Builder builder) {
        this.evaluationMetrics = builder.evaluationMetrics;
        this.numberOfTrainMentions = builder.numberOfTrainMentions;
        this.type = builder.type;
    }

    public static EntityRecognizerMetadataEntityTypesListItem copy$default(EntityRecognizerMetadataEntityTypesListItem x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.comprehend.model.EntityRecognizerMetadataEntityTypesListItem$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(EntityRecognizerMetadataEntityTypesListItem.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.evaluationMetrics = x2.evaluationMetrics;
        builder.numberOfTrainMentions = x2.numberOfTrainMentions;
        builder.type = x2.type;
        block.invoke(builder);
        return new EntityRecognizerMetadataEntityTypesListItem(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || EntityRecognizerMetadataEntityTypesListItem.class != obj.getClass()) {
            return false;
        }
        EntityRecognizerMetadataEntityTypesListItem entityRecognizerMetadataEntityTypesListItem = (EntityRecognizerMetadataEntityTypesListItem) obj;
        return Intrinsics.areEqual(this.evaluationMetrics, entityRecognizerMetadataEntityTypesListItem.evaluationMetrics) && Intrinsics.areEqual(this.numberOfTrainMentions, entityRecognizerMetadataEntityTypesListItem.numberOfTrainMentions) && Intrinsics.areEqual(this.type, entityRecognizerMetadataEntityTypesListItem.type);
    }

    public final int hashCode() {
        EntityTypesEvaluationMetrics entityTypesEvaluationMetrics = this.evaluationMetrics;
        int iHashCode = (entityTypesEvaluationMetrics != null ? entityTypesEvaluationMetrics.hashCode() : 0) * 31;
        Integer num = this.numberOfTrainMentions;
        int iIntValue = (iHashCode + (num != null ? num.intValue() : 0)) * 31;
        String str = this.type;
        return iIntValue + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EntityRecognizerMetadataEntityTypesListItem(");
        sb.append("evaluationMetrics=" + this.evaluationMetrics + AbstractJsonLexerKt.COMMA);
        return SVGParser$$ExternalSyntheticOutline0.m(MotionLayout$$ExternalSyntheticOutline0.m(new StringBuilder("numberOfTrainMentions="), this.numberOfTrainMentions, AbstractJsonLexerKt.COMMA, sb, "type="), this.type, sb, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
