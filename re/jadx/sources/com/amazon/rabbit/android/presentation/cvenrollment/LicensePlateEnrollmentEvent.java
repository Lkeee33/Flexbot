package com.amazon.rabbit.android.presentation.cvenrollment;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LicensePlateEnrollmentInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\b\u0004\u0005\u0006\u0007\b\t\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\b\f\r\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/presentation/cvenrollment/LicensePlateEnrollmentEvent;", "", "<init>", "()V", "ScreenLaunched", "PlateChanged", "SubmitClicked", "SubmitSucceeded", "SubmitFailedNoConnectivity", "SubmitFailedGeneric", "DismissClicked", "BackPressed", "Lcom/amazon/rabbit/android/presentation/cvenrollment/LicensePlateEnrollmentEvent$BackPressed;", "Lcom/amazon/rabbit/android/presentation/cvenrollment/LicensePlateEnrollmentEvent$DismissClicked;", "Lcom/amazon/rabbit/android/presentation/cvenrollment/LicensePlateEnrollmentEvent$PlateChanged;", "Lcom/amazon/rabbit/android/presentation/cvenrollment/LicensePlateEnrollmentEvent$ScreenLaunched;", "Lcom/amazon/rabbit/android/presentation/cvenrollment/LicensePlateEnrollmentEvent$SubmitClicked;", "Lcom/amazon/rabbit/android/presentation/cvenrollment/LicensePlateEnrollmentEvent$SubmitFailedGeneric;", "Lcom/amazon/rabbit/android/presentation/cvenrollment/LicensePlateEnrollmentEvent$SubmitFailedNoConnectivity;", "Lcom/amazon/rabbit/android/presentation/cvenrollment/LicensePlateEnrollmentEvent$SubmitSucceeded;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class LicensePlateEnrollmentEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: LicensePlateEnrollmentInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/cvenrollment/LicensePlateEnrollmentEvent$BackPressed;", "Lcom/amazon/rabbit/android/presentation/cvenrollment/LicensePlateEnrollmentEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class BackPressed extends LicensePlateEnrollmentEvent {
        public static final int $stable = 0;
        public static final BackPressed INSTANCE = new BackPressed();

        private BackPressed() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: LicensePlateEnrollmentInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/cvenrollment/LicensePlateEnrollmentEvent$DismissClicked;", "Lcom/amazon/rabbit/android/presentation/cvenrollment/LicensePlateEnrollmentEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DismissClicked extends LicensePlateEnrollmentEvent {
        public static final int $stable = 0;
        public static final DismissClicked INSTANCE = new DismissClicked();

        private DismissClicked() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: LicensePlateEnrollmentInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/presentation/cvenrollment/LicensePlateEnrollmentEvent$PlateChanged;", "Lcom/amazon/rabbit/android/presentation/cvenrollment/LicensePlateEnrollmentEvent;", "plate", "", "<init>", "(Ljava/lang/String;)V", "getPlate", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class PlateChanged extends LicensePlateEnrollmentEvent {
        public static final int $stable = 0;
        private final String plate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PlateChanged(String plate) {
            super(null);
            Intrinsics.checkNotNullParameter(plate, "plate");
            this.plate = plate;
        }

        public static /* synthetic */ PlateChanged copy$default(PlateChanged plateChanged, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = plateChanged.plate;
            }
            return plateChanged.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPlate() {
            return this.plate;
        }

        public final PlateChanged copy(String plate) {
            Intrinsics.checkNotNullParameter(plate, "plate");
            return new PlateChanged(plate);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PlateChanged) && Intrinsics.areEqual(this.plate, ((PlateChanged) other).plate);
        }

        public final String getPlate() {
            return this.plate;
        }

        public int hashCode() {
            return this.plate.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("PlateChanged(plate=", this.plate, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: LicensePlateEnrollmentInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/cvenrollment/LicensePlateEnrollmentEvent$ScreenLaunched;", "Lcom/amazon/rabbit/android/presentation/cvenrollment/LicensePlateEnrollmentEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ScreenLaunched extends LicensePlateEnrollmentEvent {
        public static final int $stable = 0;
        public static final ScreenLaunched INSTANCE = new ScreenLaunched();

        private ScreenLaunched() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: LicensePlateEnrollmentInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/presentation/cvenrollment/LicensePlateEnrollmentEvent$SubmitClicked;", "Lcom/amazon/rabbit/android/presentation/cvenrollment/LicensePlateEnrollmentEvent;", "plate", "", "<init>", "(Ljava/lang/String;)V", "getPlate", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SubmitClicked extends LicensePlateEnrollmentEvent {
        public static final int $stable = 0;
        private final String plate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SubmitClicked(String plate) {
            super(null);
            Intrinsics.checkNotNullParameter(plate, "plate");
            this.plate = plate;
        }

        public static /* synthetic */ SubmitClicked copy$default(SubmitClicked submitClicked, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = submitClicked.plate;
            }
            return submitClicked.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPlate() {
            return this.plate;
        }

        public final SubmitClicked copy(String plate) {
            Intrinsics.checkNotNullParameter(plate, "plate");
            return new SubmitClicked(plate);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SubmitClicked) && Intrinsics.areEqual(this.plate, ((SubmitClicked) other).plate);
        }

        public final String getPlate() {
            return this.plate;
        }

        public int hashCode() {
            return this.plate.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("SubmitClicked(plate=", this.plate, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: LicensePlateEnrollmentInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/cvenrollment/LicensePlateEnrollmentEvent$SubmitFailedGeneric;", "Lcom/amazon/rabbit/android/presentation/cvenrollment/LicensePlateEnrollmentEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SubmitFailedGeneric extends LicensePlateEnrollmentEvent {
        public static final int $stable = 0;
        public static final SubmitFailedGeneric INSTANCE = new SubmitFailedGeneric();

        private SubmitFailedGeneric() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: LicensePlateEnrollmentInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/cvenrollment/LicensePlateEnrollmentEvent$SubmitFailedNoConnectivity;", "Lcom/amazon/rabbit/android/presentation/cvenrollment/LicensePlateEnrollmentEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SubmitFailedNoConnectivity extends LicensePlateEnrollmentEvent {
        public static final int $stable = 0;
        public static final SubmitFailedNoConnectivity INSTANCE = new SubmitFailedNoConnectivity();

        private SubmitFailedNoConnectivity() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: LicensePlateEnrollmentInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/cvenrollment/LicensePlateEnrollmentEvent$SubmitSucceeded;", "Lcom/amazon/rabbit/android/presentation/cvenrollment/LicensePlateEnrollmentEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SubmitSucceeded extends LicensePlateEnrollmentEvent {
        public static final int $stable = 0;
        public static final SubmitSucceeded INSTANCE = new SubmitSucceeded();

        private SubmitSucceeded() {
            super(null);
        }
    }

    private LicensePlateEnrollmentEvent() {
    }

    public /* synthetic */ LicensePlateEnrollmentEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
