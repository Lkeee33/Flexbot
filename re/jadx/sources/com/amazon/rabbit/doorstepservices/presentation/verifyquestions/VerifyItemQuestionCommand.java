package com.amazon.rabbit.doorstepservices.presentation.verifyquestions;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.doorstepservices.business.ItemQuestionsContract;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VerifyItemQuestionsInteractor.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/verifyquestions/VerifyItemQuestionCommand;", "", "<init>", "()V", "Complete", "ShowReadyToSubmitModal", "HideKeyboard", "ClearScreen", "Lcom/amazon/rabbit/doorstepservices/presentation/verifyquestions/VerifyItemQuestionCommand$ClearScreen;", "Lcom/amazon/rabbit/doorstepservices/presentation/verifyquestions/VerifyItemQuestionCommand$Complete;", "Lcom/amazon/rabbit/doorstepservices/presentation/verifyquestions/VerifyItemQuestionCommand$HideKeyboard;", "Lcom/amazon/rabbit/doorstepservices/presentation/verifyquestions/VerifyItemQuestionCommand$ShowReadyToSubmitModal;", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class VerifyItemQuestionCommand {

    /* JADX INFO: compiled from: VerifyItemQuestionsInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/verifyquestions/VerifyItemQuestionCommand$ClearScreen;", "Lcom/amazon/rabbit/doorstepservices/presentation/verifyquestions/VerifyItemQuestionCommand;", "<init>", "()V", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ClearScreen extends VerifyItemQuestionCommand {
        public static final ClearScreen INSTANCE = new ClearScreen();

        private ClearScreen() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: VerifyItemQuestionsInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/verifyquestions/VerifyItemQuestionCommand$Complete;", "Lcom/amazon/rabbit/doorstepservices/presentation/verifyquestions/VerifyItemQuestionCommand;", "contract", "Lcom/amazon/rabbit/doorstepservices/business/ItemQuestionsContract;", "<init>", "(Lcom/amazon/rabbit/doorstepservices/business/ItemQuestionsContract;)V", "getContract$RabbitAndroidDoorStepServices_release", "()Lcom/amazon/rabbit/doorstepservices/business/ItemQuestionsContract;", "component1", "component1$RabbitAndroidDoorStepServices_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Complete extends VerifyItemQuestionCommand {
        private final ItemQuestionsContract contract;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Complete(ItemQuestionsContract contract) {
            super(null);
            Intrinsics.checkNotNullParameter(contract, "contract");
            this.contract = contract;
        }

        public static /* synthetic */ Complete copy$default(Complete complete, ItemQuestionsContract itemQuestionsContract, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                itemQuestionsContract = complete.contract;
            }
            return complete.copy(itemQuestionsContract);
        }

        /* JADX INFO: renamed from: component1$RabbitAndroidDoorStepServices_release, reason: from getter */
        public final ItemQuestionsContract getContract() {
            return this.contract;
        }

        public final Complete copy(ItemQuestionsContract contract) {
            Intrinsics.checkNotNullParameter(contract, "contract");
            return new Complete(contract);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Complete) && Intrinsics.areEqual(this.contract, ((Complete) other).contract);
        }

        public final ItemQuestionsContract getContract$RabbitAndroidDoorStepServices_release() {
            return this.contract;
        }

        public int hashCode() {
            return this.contract.hashCode();
        }

        public String toString() {
            return "Complete(contract=" + this.contract + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: VerifyItemQuestionsInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/verifyquestions/VerifyItemQuestionCommand$HideKeyboard;", "Lcom/amazon/rabbit/doorstepservices/presentation/verifyquestions/VerifyItemQuestionCommand;", "<init>", "()V", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class HideKeyboard extends VerifyItemQuestionCommand {
        public static final HideKeyboard INSTANCE = new HideKeyboard();

        private HideKeyboard() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: VerifyItemQuestionsInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/verifyquestions/VerifyItemQuestionCommand$ShowReadyToSubmitModal;", "Lcom/amazon/rabbit/doorstepservices/presentation/verifyquestions/VerifyItemQuestionCommand;", "<init>", "()V", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ShowReadyToSubmitModal extends VerifyItemQuestionCommand {
        public static final ShowReadyToSubmitModal INSTANCE = new ShowReadyToSubmitModal();

        private ShowReadyToSubmitModal() {
            super(null);
        }
    }

    private VerifyItemQuestionCommand() {
    }

    public /* synthetic */ VerifyItemQuestionCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
