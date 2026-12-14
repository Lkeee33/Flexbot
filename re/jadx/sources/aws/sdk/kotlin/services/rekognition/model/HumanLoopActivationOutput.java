package aws.sdk.kotlin.services.rekognition.model;

import androidx.compose.runtime.ProduceFrameSignal$$ExternalSyntheticOutline0;
import androidx.media3.common.util.Util$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.caverock.androidsvg.SVGParser$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: HumanLoopActivationOutput.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class HumanLoopActivationOutput {
    public static final Companion Companion = new Companion(0);
    public final String humanLoopActivationConditionsEvaluationResults;
    public final ArrayList humanLoopActivationReasons;
    public final String humanLoopArn;

    /* JADX INFO: compiled from: HumanLoopActivationOutput.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/HumanLoopActivationOutput$Builder;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public String humanLoopActivationConditionsEvaluationResults;
        public ArrayList humanLoopActivationReasons;
        public String humanLoopArn;
    }

    /* JADX INFO: compiled from: HumanLoopActivationOutput.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/HumanLoopActivationOutput$Companion;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public HumanLoopActivationOutput(Builder builder) {
        this.humanLoopActivationConditionsEvaluationResults = builder.humanLoopActivationConditionsEvaluationResults;
        this.humanLoopActivationReasons = builder.humanLoopActivationReasons;
        this.humanLoopArn = builder.humanLoopArn;
    }

    public static HumanLoopActivationOutput copy$default(HumanLoopActivationOutput x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.rekognition.model.HumanLoopActivationOutput$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(HumanLoopActivationOutput.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.humanLoopActivationConditionsEvaluationResults = x2.humanLoopActivationConditionsEvaluationResults;
        builder.humanLoopActivationReasons = x2.humanLoopActivationReasons;
        builder.humanLoopArn = x2.humanLoopArn;
        block.invoke(builder);
        return new HumanLoopActivationOutput(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || HumanLoopActivationOutput.class != obj.getClass()) {
            return false;
        }
        HumanLoopActivationOutput humanLoopActivationOutput = (HumanLoopActivationOutput) obj;
        return Intrinsics.areEqual(this.humanLoopActivationConditionsEvaluationResults, humanLoopActivationOutput.humanLoopActivationConditionsEvaluationResults) && Intrinsics.areEqual(this.humanLoopActivationReasons, humanLoopActivationOutput.humanLoopActivationReasons) && Intrinsics.areEqual(this.humanLoopArn, humanLoopActivationOutput.humanLoopArn);
    }

    public final int hashCode() {
        String str = this.humanLoopActivationConditionsEvaluationResults;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        ArrayList arrayList = this.humanLoopActivationReasons;
        int iHashCode2 = (iHashCode + (arrayList != null ? arrayList.hashCode() : 0)) * 31;
        String str2 = this.humanLoopArn;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HumanLoopActivationOutput(");
        return SVGParser$$ExternalSyntheticOutline0.m(ProduceFrameSignal$$ExternalSyntheticOutline0.m(Util$$ExternalSyntheticOutline0.m(new StringBuilder("humanLoopActivationConditionsEvaluationResults="), this.humanLoopActivationConditionsEvaluationResults, AbstractJsonLexerKt.COMMA, sb, "humanLoopActivationReasons="), this.humanLoopActivationReasons, AbstractJsonLexerKt.COMMA, sb, "humanLoopArn="), this.humanLoopArn, sb, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
