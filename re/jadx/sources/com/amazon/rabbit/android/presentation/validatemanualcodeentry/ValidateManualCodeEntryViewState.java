package com.amazon.rabbit.android.presentation.validatemanualcodeentry;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ValidateManualCodeEntryInteractor.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X \u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/presentation/validatemanualcodeentry/ValidateManualCodeEntryViewState;", "", "<init>", "()V", "contract", "Lcom/amazon/rabbit/android/presentation/validatemanualcodeentry/ValidateManualCodeEntryContract;", "getContract$RabbitAndroidCommon_release", "()Lcom/amazon/rabbit/android/presentation/validatemanualcodeentry/ValidateManualCodeEntryContract;", "NoCodeEntered", "IncorrectCodeEntered", "CorrectCodeEntered", "Lcom/amazon/rabbit/android/presentation/validatemanualcodeentry/ValidateManualCodeEntryViewState$CorrectCodeEntered;", "Lcom/amazon/rabbit/android/presentation/validatemanualcodeentry/ValidateManualCodeEntryViewState$IncorrectCodeEntered;", "Lcom/amazon/rabbit/android/presentation/validatemanualcodeentry/ValidateManualCodeEntryViewState$NoCodeEntered;", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ValidateManualCodeEntryViewState {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: ValidateManualCodeEntryInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0090\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/presentation/validatemanualcodeentry/ValidateManualCodeEntryViewState$CorrectCodeEntered;", "Lcom/amazon/rabbit/android/presentation/validatemanualcodeentry/ValidateManualCodeEntryViewState;", "contract", "Lcom/amazon/rabbit/android/presentation/validatemanualcodeentry/ValidateManualCodeEntryContract;", "<init>", "(Lcom/amazon/rabbit/android/presentation/validatemanualcodeentry/ValidateManualCodeEntryContract;)V", "getContract$RabbitAndroidCommon_release", "()Lcom/amazon/rabbit/android/presentation/validatemanualcodeentry/ValidateManualCodeEntryContract;", "component1", "component1$RabbitAndroidCommon_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CorrectCodeEntered extends ValidateManualCodeEntryViewState {
        public static final int $stable = 0;
        private final ValidateManualCodeEntryContract contract;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CorrectCodeEntered(ValidateManualCodeEntryContract contract) {
            super(null);
            Intrinsics.checkNotNullParameter(contract, "contract");
            this.contract = contract;
        }

        public static /* synthetic */ CorrectCodeEntered copy$default(CorrectCodeEntered correctCodeEntered, ValidateManualCodeEntryContract validateManualCodeEntryContract, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                validateManualCodeEntryContract = correctCodeEntered.contract;
            }
            return correctCodeEntered.copy(validateManualCodeEntryContract);
        }

        /* JADX INFO: renamed from: component1$RabbitAndroidCommon_release, reason: from getter */
        public final ValidateManualCodeEntryContract getContract() {
            return this.contract;
        }

        public final CorrectCodeEntered copy(ValidateManualCodeEntryContract contract) {
            Intrinsics.checkNotNullParameter(contract, "contract");
            return new CorrectCodeEntered(contract);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CorrectCodeEntered) && Intrinsics.areEqual(this.contract, ((CorrectCodeEntered) other).contract);
        }

        @Override // com.amazon.rabbit.android.presentation.validatemanualcodeentry.ValidateManualCodeEntryViewState
        public ValidateManualCodeEntryContract getContract$RabbitAndroidCommon_release() {
            return this.contract;
        }

        public int hashCode() {
            return this.contract.hashCode();
        }

        public String toString() {
            return "CorrectCodeEntered(contract=" + this.contract + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ValidateManualCodeEntryInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0090\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/presentation/validatemanualcodeentry/ValidateManualCodeEntryViewState$IncorrectCodeEntered;", "Lcom/amazon/rabbit/android/presentation/validatemanualcodeentry/ValidateManualCodeEntryViewState;", "contract", "Lcom/amazon/rabbit/android/presentation/validatemanualcodeentry/ValidateManualCodeEntryContract;", "<init>", "(Lcom/amazon/rabbit/android/presentation/validatemanualcodeentry/ValidateManualCodeEntryContract;)V", "getContract$RabbitAndroidCommon_release", "()Lcom/amazon/rabbit/android/presentation/validatemanualcodeentry/ValidateManualCodeEntryContract;", "component1", "component1$RabbitAndroidCommon_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class IncorrectCodeEntered extends ValidateManualCodeEntryViewState {
        public static final int $stable = 0;
        private final ValidateManualCodeEntryContract contract;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IncorrectCodeEntered(ValidateManualCodeEntryContract contract) {
            super(null);
            Intrinsics.checkNotNullParameter(contract, "contract");
            this.contract = contract;
        }

        public static /* synthetic */ IncorrectCodeEntered copy$default(IncorrectCodeEntered incorrectCodeEntered, ValidateManualCodeEntryContract validateManualCodeEntryContract, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                validateManualCodeEntryContract = incorrectCodeEntered.contract;
            }
            return incorrectCodeEntered.copy(validateManualCodeEntryContract);
        }

        /* JADX INFO: renamed from: component1$RabbitAndroidCommon_release, reason: from getter */
        public final ValidateManualCodeEntryContract getContract() {
            return this.contract;
        }

        public final IncorrectCodeEntered copy(ValidateManualCodeEntryContract contract) {
            Intrinsics.checkNotNullParameter(contract, "contract");
            return new IncorrectCodeEntered(contract);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof IncorrectCodeEntered) && Intrinsics.areEqual(this.contract, ((IncorrectCodeEntered) other).contract);
        }

        @Override // com.amazon.rabbit.android.presentation.validatemanualcodeentry.ValidateManualCodeEntryViewState
        public ValidateManualCodeEntryContract getContract$RabbitAndroidCommon_release() {
            return this.contract;
        }

        public int hashCode() {
            return this.contract.hashCode();
        }

        public String toString() {
            return "IncorrectCodeEntered(contract=" + this.contract + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ValidateManualCodeEntryInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\rJ\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0090\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/presentation/validatemanualcodeentry/ValidateManualCodeEntryViewState$NoCodeEntered;", "Lcom/amazon/rabbit/android/presentation/validatemanualcodeentry/ValidateManualCodeEntryViewState;", "contract", "Lcom/amazon/rabbit/android/presentation/validatemanualcodeentry/ValidateManualCodeEntryContract;", "shouldAnimate", "", "<init>", "(Lcom/amazon/rabbit/android/presentation/validatemanualcodeentry/ValidateManualCodeEntryContract;Z)V", "getContract$RabbitAndroidCommon_release", "()Lcom/amazon/rabbit/android/presentation/validatemanualcodeentry/ValidateManualCodeEntryContract;", "getShouldAnimate", "()Z", "component1", "component1$RabbitAndroidCommon_release", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class NoCodeEntered extends ValidateManualCodeEntryViewState {
        public static final int $stable = 0;
        private final ValidateManualCodeEntryContract contract;
        private final boolean shouldAnimate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NoCodeEntered(ValidateManualCodeEntryContract contract, boolean z2) {
            super(null);
            Intrinsics.checkNotNullParameter(contract, "contract");
            this.contract = contract;
            this.shouldAnimate = z2;
        }

        public static /* synthetic */ NoCodeEntered copy$default(NoCodeEntered noCodeEntered, ValidateManualCodeEntryContract validateManualCodeEntryContract, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                validateManualCodeEntryContract = noCodeEntered.contract;
            }
            if ((i2 & 2) != 0) {
                z2 = noCodeEntered.shouldAnimate;
            }
            return noCodeEntered.copy(validateManualCodeEntryContract, z2);
        }

        /* JADX INFO: renamed from: component1$RabbitAndroidCommon_release, reason: from getter */
        public final ValidateManualCodeEntryContract getContract() {
            return this.contract;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getShouldAnimate() {
            return this.shouldAnimate;
        }

        public final NoCodeEntered copy(ValidateManualCodeEntryContract contract, boolean shouldAnimate) {
            Intrinsics.checkNotNullParameter(contract, "contract");
            return new NoCodeEntered(contract, shouldAnimate);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NoCodeEntered)) {
                return false;
            }
            NoCodeEntered noCodeEntered = (NoCodeEntered) other;
            return Intrinsics.areEqual(this.contract, noCodeEntered.contract) && this.shouldAnimate == noCodeEntered.shouldAnimate;
        }

        @Override // com.amazon.rabbit.android.presentation.validatemanualcodeentry.ValidateManualCodeEntryViewState
        public ValidateManualCodeEntryContract getContract$RabbitAndroidCommon_release() {
            return this.contract;
        }

        public final boolean getShouldAnimate() {
            return this.shouldAnimate;
        }

        public int hashCode() {
            return Boolean.hashCode(this.shouldAnimate) + (this.contract.hashCode() * 31);
        }

        public String toString() {
            return "NoCodeEntered(contract=" + this.contract + ", shouldAnimate=" + this.shouldAnimate + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private ValidateManualCodeEntryViewState() {
    }

    public /* synthetic */ ValidateManualCodeEntryViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract ValidateManualCodeEntryContract getContract$RabbitAndroidCommon_release();
}
