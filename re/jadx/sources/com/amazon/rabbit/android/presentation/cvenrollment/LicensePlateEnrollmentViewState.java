package com.amazon.rabbit.android.presentation.cvenrollment;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.firebase.FirebaseCommonRegistrar$$ExternalSyntheticLambda0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: LicensePlateEnrollmentInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/presentation/cvenrollment/LicensePlateEnrollmentViewState;", "", "<init>", "()V", "Form", "Submitting", "Confirmation", "Lcom/amazon/rabbit/android/presentation/cvenrollment/LicensePlateEnrollmentViewState$Confirmation;", "Lcom/amazon/rabbit/android/presentation/cvenrollment/LicensePlateEnrollmentViewState$Form;", "Lcom/amazon/rabbit/android/presentation/cvenrollment/LicensePlateEnrollmentViewState$Submitting;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class LicensePlateEnrollmentViewState {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: LicensePlateEnrollmentInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/cvenrollment/LicensePlateEnrollmentViewState$Confirmation;", "Lcom/amazon/rabbit/android/presentation/cvenrollment/LicensePlateEnrollmentViewState;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Confirmation extends LicensePlateEnrollmentViewState {
        public static final int $stable = 0;
        public static final Confirmation INSTANCE = new Confirmation();

        private Confirmation() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: LicensePlateEnrollmentInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/presentation/cvenrollment/LicensePlateEnrollmentViewState$Form;", "Lcom/amazon/rabbit/android/presentation/cvenrollment/LicensePlateEnrollmentViewState;", "submitEnabled", "", "<init>", "(Z)V", "getSubmitEnabled", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Form extends LicensePlateEnrollmentViewState {
        public static final int $stable = 0;
        private final boolean submitEnabled;

        public Form() {
            this(false, 1, null);
        }

        public Form(boolean z2) {
            super(null);
            this.submitEnabled = z2;
        }

        public /* synthetic */ Form(boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? false : z2);
        }

        public static /* synthetic */ Form copy$default(Form form, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = form.submitEnabled;
            }
            return form.copy(z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getSubmitEnabled() {
            return this.submitEnabled;
        }

        public final Form copy(boolean submitEnabled) {
            return new Form(submitEnabled);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Form) && this.submitEnabled == ((Form) other).submitEnabled;
        }

        public final boolean getSubmitEnabled() {
            return this.submitEnabled;
        }

        public int hashCode() {
            return Boolean.hashCode(this.submitEnabled);
        }

        public String toString() {
            return FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m("Form(submitEnabled=", CrashDetailKeys.CLOSED_PARENTHESIS, this.submitEnabled);
        }
    }

    /* JADX INFO: compiled from: LicensePlateEnrollmentInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/cvenrollment/LicensePlateEnrollmentViewState$Submitting;", "Lcom/amazon/rabbit/android/presentation/cvenrollment/LicensePlateEnrollmentViewState;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Submitting extends LicensePlateEnrollmentViewState {
        public static final int $stable = 0;
        public static final Submitting INSTANCE = new Submitting();

        private Submitting() {
            super(null);
        }
    }

    private LicensePlateEnrollmentViewState() {
    }

    public /* synthetic */ LicensePlateEnrollmentViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
