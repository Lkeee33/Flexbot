package com.amazon.rabbit.android.questionverification.presentation.optionalquestions;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.questionverification.presentation.QuestionContractOutput;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OptionalQuestionInteractor.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/questionverification/presentation/optionalquestions/OptionalQuestionCommand;", "", "<init>", "()V", "Complete", "Lcom/amazon/rabbit/android/questionverification/presentation/optionalquestions/OptionalQuestionCommand$Complete;", "RabbitAndroidQuestionVerification_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class OptionalQuestionCommand {

    /* JADX INFO: compiled from: OptionalQuestionInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/questionverification/presentation/optionalquestions/OptionalQuestionCommand$Complete;", "Lcom/amazon/rabbit/android/questionverification/presentation/optionalquestions/OptionalQuestionCommand;", "contractOutput", "Lcom/amazon/rabbit/android/questionverification/presentation/QuestionContractOutput;", "<init>", "(Lcom/amazon/rabbit/android/questionverification/presentation/QuestionContractOutput;)V", "getContractOutput$RabbitAndroidQuestionVerification_release", "()Lcom/amazon/rabbit/android/questionverification/presentation/QuestionContractOutput;", "component1", "component1$RabbitAndroidQuestionVerification_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidQuestionVerification_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Complete extends OptionalQuestionCommand {
        private final QuestionContractOutput contractOutput;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Complete(QuestionContractOutput contractOutput) {
            super(null);
            Intrinsics.checkNotNullParameter(contractOutput, "contractOutput");
            this.contractOutput = contractOutput;
        }

        public static /* synthetic */ Complete copy$default(Complete complete, QuestionContractOutput questionContractOutput, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                questionContractOutput = complete.contractOutput;
            }
            return complete.copy(questionContractOutput);
        }

        /* JADX INFO: renamed from: component1$RabbitAndroidQuestionVerification_release, reason: from getter */
        public final QuestionContractOutput getContractOutput() {
            return this.contractOutput;
        }

        public final Complete copy(QuestionContractOutput contractOutput) {
            Intrinsics.checkNotNullParameter(contractOutput, "contractOutput");
            return new Complete(contractOutput);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Complete) && Intrinsics.areEqual(this.contractOutput, ((Complete) other).contractOutput);
        }

        public final QuestionContractOutput getContractOutput$RabbitAndroidQuestionVerification_release() {
            return this.contractOutput;
        }

        public int hashCode() {
            return this.contractOutput.hashCode();
        }

        public String toString() {
            return "Complete(contractOutput=" + this.contractOutput + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private OptionalQuestionCommand() {
    }

    public /* synthetic */ OptionalQuestionCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
