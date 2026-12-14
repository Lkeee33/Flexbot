package com.amazon.rabbit.android.shared.requirepinvalidation;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.firebase.FirebaseCommonRegistrar$$ExternalSyntheticLambda0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: RequirePINValidationInteractor.kt */
/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/shared/requirepinvalidation/RequirePINValidationCommand;", "", "<init>", "()V", "CheckIsAttemptedBefore", "Complete", "Lcom/amazon/rabbit/android/shared/requirepinvalidation/RequirePINValidationCommand$CheckIsAttemptedBefore;", "Lcom/amazon/rabbit/android/shared/requirepinvalidation/RequirePINValidationCommand$Complete;", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class RequirePINValidationCommand {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: RequirePINValidationInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/shared/requirepinvalidation/RequirePINValidationCommand$CheckIsAttemptedBefore;", "Lcom/amazon/rabbit/android/shared/requirepinvalidation/RequirePINValidationCommand;", "<init>", "()V", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class CheckIsAttemptedBefore extends RequirePINValidationCommand {
        public static final int $stable = 0;
        public static final CheckIsAttemptedBefore INSTANCE = new CheckIsAttemptedBefore();

        private CheckIsAttemptedBefore() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: RequirePINValidationInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/shared/requirepinvalidation/RequirePINValidationCommand$Complete;", "Lcom/amazon/rabbit/android/shared/requirepinvalidation/RequirePINValidationCommand;", "success", "", "<init>", "(Z)V", "getSuccess", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Complete extends RequirePINValidationCommand {
        public static final int $stable = 0;
        private final boolean success;

        public Complete(boolean z2) {
            super(null);
            this.success = z2;
        }

        public static /* synthetic */ Complete copy$default(Complete complete, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = complete.success;
            }
            return complete.copy(z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getSuccess() {
            return this.success;
        }

        public final Complete copy(boolean success) {
            return new Complete(success);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Complete) && this.success == ((Complete) other).success;
        }

        public final boolean getSuccess() {
            return this.success;
        }

        public int hashCode() {
            return Boolean.hashCode(this.success);
        }

        public String toString() {
            return FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m("Complete(success=", CrashDetailKeys.CLOSED_PARENTHESIS, this.success);
        }
    }

    private RequirePINValidationCommand() {
    }

    public /* synthetic */ RequirePINValidationCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
