package com.amazon.rabbit.android.questionverification.presentation.textquestions;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.questionverification.presentation.QuestionContract;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TextQuestionInteractor.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0001\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/questionverification/presentation/textquestions/TextQuestionViewState;", "", "<init>", "()V", "contract", "Lcom/amazon/rabbit/android/questionverification/presentation/QuestionContract;", "getContract", "()Lcom/amazon/rabbit/android/questionverification/presentation/QuestionContract;", "SetupScreen", "Lcom/amazon/rabbit/android/questionverification/presentation/textquestions/TextQuestionViewState$SetupScreen;", "RabbitAndroidQuestionVerification_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class TextQuestionViewState {

    /* JADX INFO: compiled from: TextQuestionInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/questionverification/presentation/textquestions/TextQuestionViewState$SetupScreen;", "Lcom/amazon/rabbit/android/questionverification/presentation/textquestions/TextQuestionViewState;", "contract", "Lcom/amazon/rabbit/android/questionverification/presentation/QuestionContract;", "<init>", "(Lcom/amazon/rabbit/android/questionverification/presentation/QuestionContract;)V", "getContract", "()Lcom/amazon/rabbit/android/questionverification/presentation/QuestionContract;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidQuestionVerification_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SetupScreen extends TextQuestionViewState {
        private final QuestionContract contract;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SetupScreen(QuestionContract contract) {
            super(null);
            Intrinsics.checkNotNullParameter(contract, "contract");
            this.contract = contract;
        }

        public static /* synthetic */ SetupScreen copy$default(SetupScreen setupScreen, QuestionContract questionContract, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                questionContract = setupScreen.contract;
            }
            return setupScreen.copy(questionContract);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final QuestionContract getContract() {
            return this.contract;
        }

        public final SetupScreen copy(QuestionContract contract) {
            Intrinsics.checkNotNullParameter(contract, "contract");
            return new SetupScreen(contract);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SetupScreen) && Intrinsics.areEqual(this.contract, ((SetupScreen) other).contract);
        }

        @Override // com.amazon.rabbit.android.questionverification.presentation.textquestions.TextQuestionViewState
        public QuestionContract getContract() {
            return this.contract;
        }

        public int hashCode() {
            return this.contract.hashCode();
        }

        public String toString() {
            return "SetupScreen(contract=" + this.contract + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private TextQuestionViewState() {
    }

    public /* synthetic */ TextQuestionViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract QuestionContract getContract();
}
