package com.amazon.rabbit.android.presentation.cvenrollment;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.business.metrics.PickupPreReqMetricsDelegateImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: LicensePlateEnrollmentInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/presentation/cvenrollment/LicensePlateEnrollmentCommand;", "", "<init>", "()V", "ShowSubmitErrorToast", "ShowConnectivityErrorToast", PickupPreReqMetricsDelegateImpl.FINISH, "Lcom/amazon/rabbit/android/presentation/cvenrollment/LicensePlateEnrollmentCommand$Finish;", "Lcom/amazon/rabbit/android/presentation/cvenrollment/LicensePlateEnrollmentCommand$ShowConnectivityErrorToast;", "Lcom/amazon/rabbit/android/presentation/cvenrollment/LicensePlateEnrollmentCommand$ShowSubmitErrorToast;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class LicensePlateEnrollmentCommand {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: LicensePlateEnrollmentInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/cvenrollment/LicensePlateEnrollmentCommand$Finish;", "Lcom/amazon/rabbit/android/presentation/cvenrollment/LicensePlateEnrollmentCommand;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Finish extends LicensePlateEnrollmentCommand {
        public static final int $stable = 0;
        public static final Finish INSTANCE = new Finish();

        private Finish() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: LicensePlateEnrollmentInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/cvenrollment/LicensePlateEnrollmentCommand$ShowConnectivityErrorToast;", "Lcom/amazon/rabbit/android/presentation/cvenrollment/LicensePlateEnrollmentCommand;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ShowConnectivityErrorToast extends LicensePlateEnrollmentCommand {
        public static final int $stable = 0;
        public static final ShowConnectivityErrorToast INSTANCE = new ShowConnectivityErrorToast();

        private ShowConnectivityErrorToast() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: LicensePlateEnrollmentInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/cvenrollment/LicensePlateEnrollmentCommand$ShowSubmitErrorToast;", "Lcom/amazon/rabbit/android/presentation/cvenrollment/LicensePlateEnrollmentCommand;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ShowSubmitErrorToast extends LicensePlateEnrollmentCommand {
        public static final int $stable = 0;
        public static final ShowSubmitErrorToast INSTANCE = new ShowSubmitErrorToast();

        private ShowSubmitErrorToast() {
            super(null);
        }
    }

    private LicensePlateEnrollmentCommand() {
    }

    public /* synthetic */ LicensePlateEnrollmentCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
