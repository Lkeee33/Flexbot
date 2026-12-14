package com.amazon.rabbit.android.shared.requirepinvalidation;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.delivery.OVDIDPinActivity;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RequirePINValidationInteractor.kt */
/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/shared/requirepinvalidation/RequirePINValidationEvent;", "", "<init>", "()V", "Initialize", "CheckAttemptCount", "SetHint", "Submit", "Lcom/amazon/rabbit/android/shared/requirepinvalidation/RequirePINValidationEvent$CheckAttemptCount;", "Lcom/amazon/rabbit/android/shared/requirepinvalidation/RequirePINValidationEvent$Initialize;", "Lcom/amazon/rabbit/android/shared/requirepinvalidation/RequirePINValidationEvent$SetHint;", "Lcom/amazon/rabbit/android/shared/requirepinvalidation/RequirePINValidationEvent$Submit;", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class RequirePINValidationEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: RequirePINValidationInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/shared/requirepinvalidation/RequirePINValidationEvent$CheckAttemptCount;", "Lcom/amazon/rabbit/android/shared/requirepinvalidation/RequirePINValidationEvent;", "<init>", "()V", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class CheckAttemptCount extends RequirePINValidationEvent {
        public static final int $stable = 0;
        public static final CheckAttemptCount INSTANCE = new CheckAttemptCount();

        private CheckAttemptCount() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: RequirePINValidationInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/shared/requirepinvalidation/RequirePINValidationEvent$Initialize;", "Lcom/amazon/rabbit/android/shared/requirepinvalidation/RequirePINValidationEvent;", "<init>", "()V", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Initialize extends RequirePINValidationEvent {
        public static final int $stable = 0;
        public static final Initialize INSTANCE = new Initialize();

        private Initialize() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: RequirePINValidationInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/shared/requirepinvalidation/RequirePINValidationEvent$SetHint;", "Lcom/amazon/rabbit/android/shared/requirepinvalidation/RequirePINValidationEvent;", "<init>", "()V", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SetHint extends RequirePINValidationEvent {
        public static final int $stable = 0;
        public static final SetHint INSTANCE = new SetHint();

        private SetHint() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: RequirePINValidationInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/shared/requirepinvalidation/RequirePINValidationEvent$Submit;", "Lcom/amazon/rabbit/android/shared/requirepinvalidation/RequirePINValidationEvent;", OVDIDPinActivity.VERIFICATION_CODE, "", "<init>", "(Ljava/lang/String;)V", "getVerificationCode", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Submit extends RequirePINValidationEvent {
        public static final int $stable = 0;
        private final String verificationCode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Submit(String verificationCode) {
            super(null);
            Intrinsics.checkNotNullParameter(verificationCode, "verificationCode");
            this.verificationCode = verificationCode;
        }

        public static /* synthetic */ Submit copy$default(Submit submit, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = submit.verificationCode;
            }
            return submit.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getVerificationCode() {
            return this.verificationCode;
        }

        public final Submit copy(String verificationCode) {
            Intrinsics.checkNotNullParameter(verificationCode, "verificationCode");
            return new Submit(verificationCode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Submit) && Intrinsics.areEqual(this.verificationCode, ((Submit) other).verificationCode);
        }

        public final String getVerificationCode() {
            return this.verificationCode;
        }

        public int hashCode() {
            return this.verificationCode.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Submit(verificationCode=", this.verificationCode, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private RequirePINValidationEvent() {
    }

    public /* synthetic */ RequirePINValidationEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
