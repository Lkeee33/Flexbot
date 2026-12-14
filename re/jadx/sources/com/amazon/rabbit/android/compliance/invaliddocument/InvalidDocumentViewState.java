package com.amazon.rabbit.android.compliance.invaliddocument;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InvalidDocumentBRIC.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/compliance/invaliddocument/InvalidDocumentViewState;", "", "<init>", "()V", "Setup", "Lcom/amazon/rabbit/android/compliance/invaliddocument/InvalidDocumentViewState$Setup;", "RabbitDriverDocumentVerification-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class InvalidDocumentViewState {

    /* JADX INFO: compiled from: InvalidDocumentBRIC.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/compliance/invaliddocument/InvalidDocumentViewState$Setup;", "Lcom/amazon/rabbit/android/compliance/invaliddocument/InvalidDocumentViewState;", "contract", "Lcom/amazon/rabbit/android/compliance/invaliddocument/InvalidDocumentContract;", "<init>", "(Lcom/amazon/rabbit/android/compliance/invaliddocument/InvalidDocumentContract;)V", "getContract", "()Lcom/amazon/rabbit/android/compliance/invaliddocument/InvalidDocumentContract;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverDocumentVerification-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Setup extends InvalidDocumentViewState {
        private final InvalidDocumentContract contract;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Setup(InvalidDocumentContract contract) {
            super(null);
            Intrinsics.checkNotNullParameter(contract, "contract");
            this.contract = contract;
        }

        public static /* synthetic */ Setup copy$default(Setup setup, InvalidDocumentContract invalidDocumentContract, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                invalidDocumentContract = setup.contract;
            }
            return setup.copy(invalidDocumentContract);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final InvalidDocumentContract getContract() {
            return this.contract;
        }

        public final Setup copy(InvalidDocumentContract contract) {
            Intrinsics.checkNotNullParameter(contract, "contract");
            return new Setup(contract);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Setup) && Intrinsics.areEqual(this.contract, ((Setup) other).contract);
        }

        public final InvalidDocumentContract getContract() {
            return this.contract;
        }

        public int hashCode() {
            return this.contract.hashCode();
        }

        public String toString() {
            return "Setup(contract=" + this.contract + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private InvalidDocumentViewState() {
    }

    public /* synthetic */ InvalidDocumentViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
