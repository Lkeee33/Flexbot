package aws.sdk.kotlin.services.translate.model;

import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: JobDetails.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class JobDetails {
    public static final Companion Companion = new Companion(0);
    public final Integer documentsWithErrorsCount;
    public final Integer inputDocumentsCount;
    public final Integer translatedDocumentsCount;

    /* JADX INFO: compiled from: JobDetails.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/translate/model/JobDetails$Builder;", "", "<init>", "()V", "translate"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public Integer documentsWithErrorsCount;
        public Integer inputDocumentsCount;
        public Integer translatedDocumentsCount;
    }

    /* JADX INFO: compiled from: JobDetails.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/translate/model/JobDetails$Companion;", "", "<init>", "()V", "translate"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public JobDetails(Builder builder) {
        this.documentsWithErrorsCount = builder.documentsWithErrorsCount;
        this.inputDocumentsCount = builder.inputDocumentsCount;
        this.translatedDocumentsCount = builder.translatedDocumentsCount;
    }

    public static JobDetails copy$default(JobDetails x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.translate.model.JobDetails$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(JobDetails.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.documentsWithErrorsCount = x2.documentsWithErrorsCount;
        builder.inputDocumentsCount = x2.inputDocumentsCount;
        builder.translatedDocumentsCount = x2.translatedDocumentsCount;
        block.invoke(builder);
        return new JobDetails(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || JobDetails.class != obj.getClass()) {
            return false;
        }
        JobDetails jobDetails = (JobDetails) obj;
        return Intrinsics.areEqual(this.documentsWithErrorsCount, jobDetails.documentsWithErrorsCount) && Intrinsics.areEqual(this.inputDocumentsCount, jobDetails.inputDocumentsCount) && Intrinsics.areEqual(this.translatedDocumentsCount, jobDetails.translatedDocumentsCount);
    }

    public final int hashCode() {
        Integer num = this.documentsWithErrorsCount;
        int iIntValue = (num != null ? num.intValue() : 0) * 31;
        Integer num2 = this.inputDocumentsCount;
        int iIntValue2 = (iIntValue + (num2 != null ? num2.intValue() : 0)) * 31;
        Integer num3 = this.translatedDocumentsCount;
        return iIntValue2 + (num3 != null ? num3.intValue() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("JobDetails(");
        StringBuilder sbM = MotionLayout$$ExternalSyntheticOutline0.m(MotionLayout$$ExternalSyntheticOutline0.m(new StringBuilder("documentsWithErrorsCount="), this.documentsWithErrorsCount, AbstractJsonLexerKt.COMMA, sb, "inputDocumentsCount="), this.inputDocumentsCount, AbstractJsonLexerKt.COMMA, sb, "translatedDocumentsCount=");
        sbM.append(this.translatedDocumentsCount);
        sb.append(sbM.toString());
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
