package com.amazon.rabbit.unifiedpickups.presentation.customerreturn.instructions;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.firebase.FirebaseCommonRegistrar$$ExternalSyntheticLambda0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: CustomerReturnInstructionsInteractor.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/instructions/CustomerReturnInstructionsCommand;", "", "<init>", "()V", "Complete", "Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/instructions/CustomerReturnInstructionsCommand$Complete;", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class CustomerReturnInstructionsCommand {

    /* JADX INFO: compiled from: CustomerReturnInstructionsInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0083\u0004J\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/instructions/CustomerReturnInstructionsCommand$Complete;", "Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/instructions/CustomerReturnInstructionsCommand;", "isPrimary", "", "<init>", "(Z)V", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Complete extends CustomerReturnInstructionsCommand {
        private final boolean isPrimary;

        public Complete(boolean z2) {
            super(null);
            this.isPrimary = z2;
        }

        public static /* synthetic */ Complete copy$default(Complete complete, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = complete.isPrimary;
            }
            return complete.copy(z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getIsPrimary() {
            return this.isPrimary;
        }

        public final Complete copy(boolean isPrimary) {
            return new Complete(isPrimary);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Complete) && this.isPrimary == ((Complete) other).isPrimary;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isPrimary);
        }

        public final boolean isPrimary() {
            return this.isPrimary;
        }

        public String toString() {
            return FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m("Complete(isPrimary=", CrashDetailKeys.CLOSED_PARENTHESIS, this.isPrimary);
        }
    }

    private CustomerReturnInstructionsCommand() {
    }

    public /* synthetic */ CustomerReturnInstructionsCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
