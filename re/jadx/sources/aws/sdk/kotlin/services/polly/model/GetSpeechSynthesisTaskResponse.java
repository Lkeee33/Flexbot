package aws.sdk.kotlin.services.polly.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GetSpeechSynthesisTaskResponse.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class GetSpeechSynthesisTaskResponse {
    public static final Companion Companion = new Companion(0);
    public final SynthesisTask synthesisTask;

    /* JADX INFO: compiled from: GetSpeechSynthesisTaskResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/polly/model/GetSpeechSynthesisTaskResponse$Builder;", "", "<init>", "()V", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public SynthesisTask synthesisTask;
    }

    /* JADX INFO: compiled from: GetSpeechSynthesisTaskResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/polly/model/GetSpeechSynthesisTaskResponse$Companion;", "", "<init>", "()V", "polly"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public GetSpeechSynthesisTaskResponse(Builder builder) {
        this.synthesisTask = builder.synthesisTask;
    }

    public static GetSpeechSynthesisTaskResponse copy$default(GetSpeechSynthesisTaskResponse x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.polly.model.GetSpeechSynthesisTaskResponse$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(GetSpeechSynthesisTaskResponse.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.synthesisTask = x2.synthesisTask;
        block.invoke(builder);
        return new GetSpeechSynthesisTaskResponse(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && GetSpeechSynthesisTaskResponse.class == obj.getClass() && Intrinsics.areEqual(this.synthesisTask, ((GetSpeechSynthesisTaskResponse) obj).synthesisTask);
    }

    public final int hashCode() {
        SynthesisTask synthesisTask = this.synthesisTask;
        if (synthesisTask != null) {
            return synthesisTask.hashCode();
        }
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GetSpeechSynthesisTaskResponse(");
        sb.append("synthesisTask=" + this.synthesisTask);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
