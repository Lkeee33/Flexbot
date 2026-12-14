package com.amazon.rabbit.android.accessinformation.flooraccess;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FloorAccessModels.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0005\u0007\b\t\n\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/flooraccess/FloorAccessViewAction;", "", "ShowSearchScreen", "GoBack", "SelectUnitNumber", "SearchForUnitNumber", "GrantFloorAccess", "Lcom/amazon/rabbit/android/accessinformation/flooraccess/FloorAccessViewAction$GoBack;", "Lcom/amazon/rabbit/android/accessinformation/flooraccess/FloorAccessViewAction$GrantFloorAccess;", "Lcom/amazon/rabbit/android/accessinformation/flooraccess/FloorAccessViewAction$SearchForUnitNumber;", "Lcom/amazon/rabbit/android/accessinformation/flooraccess/FloorAccessViewAction$SelectUnitNumber;", "Lcom/amazon/rabbit/android/accessinformation/flooraccess/FloorAccessViewAction$ShowSearchScreen;", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface FloorAccessViewAction {

    /* JADX INFO: compiled from: FloorAccessModels.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/flooraccess/FloorAccessViewAction$GoBack;", "Lcom/amazon/rabbit/android/accessinformation/flooraccess/FloorAccessViewAction;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class GoBack implements FloorAccessViewAction {
        public static final int $stable = 0;
        public static final GoBack INSTANCE = new GoBack();

        private GoBack() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof GoBack);
        }

        public int hashCode() {
            return 567562444;
        }

        public String toString() {
            return "GoBack";
        }
    }

    /* JADX INFO: compiled from: FloorAccessModels.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/flooraccess/FloorAccessViewAction$GrantFloorAccess;", "Lcom/amazon/rabbit/android/accessinformation/flooraccess/FloorAccessViewAction;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class GrantFloorAccess implements FloorAccessViewAction {
        public static final int $stable = 0;
        public static final GrantFloorAccess INSTANCE = new GrantFloorAccess();

        private GrantFloorAccess() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof GrantFloorAccess);
        }

        public int hashCode() {
            return -283166607;
        }

        public String toString() {
            return "GrantFloorAccess";
        }
    }

    /* JADX INFO: compiled from: FloorAccessModels.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/flooraccess/FloorAccessViewAction$SearchForUnitNumber;", "Lcom/amazon/rabbit/android/accessinformation/flooraccess/FloorAccessViewAction;", "unitNumber", "", "<init>", "(Ljava/lang/String;)V", "getUnitNumber", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SearchForUnitNumber implements FloorAccessViewAction {
        public static final int $stable = 0;
        private final String unitNumber;

        public SearchForUnitNumber(String unitNumber) {
            Intrinsics.checkNotNullParameter(unitNumber, "unitNumber");
            this.unitNumber = unitNumber;
        }

        public static /* synthetic */ SearchForUnitNumber copy$default(SearchForUnitNumber searchForUnitNumber, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = searchForUnitNumber.unitNumber;
            }
            return searchForUnitNumber.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUnitNumber() {
            return this.unitNumber;
        }

        public final SearchForUnitNumber copy(String unitNumber) {
            Intrinsics.checkNotNullParameter(unitNumber, "unitNumber");
            return new SearchForUnitNumber(unitNumber);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SearchForUnitNumber) && Intrinsics.areEqual(this.unitNumber, ((SearchForUnitNumber) other).unitNumber);
        }

        public final String getUnitNumber() {
            return this.unitNumber;
        }

        public int hashCode() {
            return this.unitNumber.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("SearchForUnitNumber(unitNumber=", this.unitNumber, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: FloorAccessModels.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/flooraccess/FloorAccessViewAction$SelectUnitNumber;", "Lcom/amazon/rabbit/android/accessinformation/flooraccess/FloorAccessViewAction;", "unitNumber", "", "<init>", "(Ljava/lang/String;)V", "getUnitNumber", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SelectUnitNumber implements FloorAccessViewAction {
        public static final int $stable = 0;
        private final String unitNumber;

        public SelectUnitNumber(String unitNumber) {
            Intrinsics.checkNotNullParameter(unitNumber, "unitNumber");
            this.unitNumber = unitNumber;
        }

        public static /* synthetic */ SelectUnitNumber copy$default(SelectUnitNumber selectUnitNumber, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = selectUnitNumber.unitNumber;
            }
            return selectUnitNumber.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUnitNumber() {
            return this.unitNumber;
        }

        public final SelectUnitNumber copy(String unitNumber) {
            Intrinsics.checkNotNullParameter(unitNumber, "unitNumber");
            return new SelectUnitNumber(unitNumber);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SelectUnitNumber) && Intrinsics.areEqual(this.unitNumber, ((SelectUnitNumber) other).unitNumber);
        }

        public final String getUnitNumber() {
            return this.unitNumber;
        }

        public int hashCode() {
            return this.unitNumber.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("SelectUnitNumber(unitNumber=", this.unitNumber, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: FloorAccessModels.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/flooraccess/FloorAccessViewAction$ShowSearchScreen;", "Lcom/amazon/rabbit/android/accessinformation/flooraccess/FloorAccessViewAction;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ShowSearchScreen implements FloorAccessViewAction {
        public static final int $stable = 0;
        public static final ShowSearchScreen INSTANCE = new ShowSearchScreen();

        private ShowSearchScreen() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ShowSearchScreen);
        }

        public int hashCode() {
            return 851582574;
        }

        public String toString() {
            return "ShowSearchScreen";
        }
    }
}
