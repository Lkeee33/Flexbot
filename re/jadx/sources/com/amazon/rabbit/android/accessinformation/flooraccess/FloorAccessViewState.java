package com.amazon.rabbit.android.accessinformation.flooraccess;

import a.B$$ExternalSyntheticOutline0;
import a.J$$ExternalSyntheticOutline0;
import a.L$$ExternalSyntheticOutline0;
import a.V$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.business.metrics.PickupPreReqMetricsDelegateImpl;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FloorAccessModels.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/flooraccess/FloorAccessViewState;", "", PickupPreReqMetricsDelegateImpl.START, "Search", "Lcom/amazon/rabbit/android/accessinformation/flooraccess/FloorAccessViewState$Search;", "Lcom/amazon/rabbit/android/accessinformation/flooraccess/FloorAccessViewState$Start;", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface FloorAccessViewState {

    /* JADX INFO: compiled from: FloorAccessModels.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J7\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001d"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/flooraccess/FloorAccessViewState$Search;", "Lcom/amazon/rabbit/android/accessinformation/flooraccess/FloorAccessViewState;", "currentUnitNumber", "", "matchingUnitNumbers", "", "validInput", "", "originalSelectedUnitNumber", "<init>", "(Ljava/lang/String;Ljava/util/List;ZLjava/lang/String;)V", "getCurrentUnitNumber", "()Ljava/lang/String;", "getMatchingUnitNumbers", "()Ljava/util/List;", "getValidInput", "()Z", "getOriginalSelectedUnitNumber", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "", "toString", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Search implements FloorAccessViewState {
        public static final int $stable = 8;
        private final String currentUnitNumber;
        private final List<String> matchingUnitNumbers;
        private final String originalSelectedUnitNumber;
        private final boolean validInput;

        public Search(String currentUnitNumber, List<String> matchingUnitNumbers, boolean z2, String originalSelectedUnitNumber) {
            Intrinsics.checkNotNullParameter(currentUnitNumber, "currentUnitNumber");
            Intrinsics.checkNotNullParameter(matchingUnitNumbers, "matchingUnitNumbers");
            Intrinsics.checkNotNullParameter(originalSelectedUnitNumber, "originalSelectedUnitNumber");
            this.currentUnitNumber = currentUnitNumber;
            this.matchingUnitNumbers = matchingUnitNumbers;
            this.validInput = z2;
            this.originalSelectedUnitNumber = originalSelectedUnitNumber;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Search copy$default(Search search, String str, List list, boolean z2, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = search.currentUnitNumber;
            }
            if ((i2 & 2) != 0) {
                list = search.matchingUnitNumbers;
            }
            if ((i2 & 4) != 0) {
                z2 = search.validInput;
            }
            if ((i2 & 8) != 0) {
                str2 = search.originalSelectedUnitNumber;
            }
            return search.copy(str, list, z2, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCurrentUnitNumber() {
            return this.currentUnitNumber;
        }

        public final List<String> component2() {
            return this.matchingUnitNumbers;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getValidInput() {
            return this.validInput;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getOriginalSelectedUnitNumber() {
            return this.originalSelectedUnitNumber;
        }

        public final Search copy(String currentUnitNumber, List<String> matchingUnitNumbers, boolean validInput, String originalSelectedUnitNumber) {
            Intrinsics.checkNotNullParameter(currentUnitNumber, "currentUnitNumber");
            Intrinsics.checkNotNullParameter(matchingUnitNumbers, "matchingUnitNumbers");
            Intrinsics.checkNotNullParameter(originalSelectedUnitNumber, "originalSelectedUnitNumber");
            return new Search(currentUnitNumber, matchingUnitNumbers, validInput, originalSelectedUnitNumber);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Search)) {
                return false;
            }
            Search search = (Search) other;
            return Intrinsics.areEqual(this.currentUnitNumber, search.currentUnitNumber) && Intrinsics.areEqual(this.matchingUnitNumbers, search.matchingUnitNumbers) && this.validInput == search.validInput && Intrinsics.areEqual(this.originalSelectedUnitNumber, search.originalSelectedUnitNumber);
        }

        public final String getCurrentUnitNumber() {
            return this.currentUnitNumber;
        }

        public final List<String> getMatchingUnitNumbers() {
            return this.matchingUnitNumbers;
        }

        public final String getOriginalSelectedUnitNumber() {
            return this.originalSelectedUnitNumber;
        }

        public final boolean getValidInput() {
            return this.validInput;
        }

        public int hashCode() {
            return this.originalSelectedUnitNumber.hashCode() + J$$ExternalSyntheticOutline0.m(B$$ExternalSyntheticOutline0.m(this.currentUnitNumber.hashCode() * 31, 31, this.matchingUnitNumbers), 31, this.validInput);
        }

        public String toString() {
            String str = this.currentUnitNumber;
            List<String> list = this.matchingUnitNumbers;
            return L$$ExternalSyntheticOutline0.m(", originalSelectedUnitNumber=", this.originalSelectedUnitNumber, CrashDetailKeys.CLOSED_PARENTHESIS, V$$ExternalSyntheticOutline0.m("Search(currentUnitNumber=", str, ", matchingUnitNumbers=", ", validInput=", list), this.validInput);
        }
    }

    /* JADX INFO: compiled from: FloorAccessModels.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001cB!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J)\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/flooraccess/FloorAccessViewState$Start;", "Lcom/amazon/rabbit/android/accessinformation/flooraccess/FloorAccessViewState;", "accessPointImageBase64", "", "selectedUnitNumber", "grantFloorAccessButtonState", "Lcom/amazon/rabbit/android/accessinformation/flooraccess/FloorAccessViewState$Start$GrantFloorAccessButtonState;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/accessinformation/flooraccess/FloorAccessViewState$Start$GrantFloorAccessButtonState;)V", "getAccessPointImageBase64", "()Ljava/lang/String;", "getSelectedUnitNumber", "getGrantFloorAccessButtonState", "()Lcom/amazon/rabbit/android/accessinformation/flooraccess/FloorAccessViewState$Start$GrantFloorAccessButtonState;", "searchEnabled", "", "getSearchEnabled$RabbitAndroidAccessInformation_release", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "GrantFloorAccessButtonState", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Start implements FloorAccessViewState {
        public static final int $stable = 0;
        private final String accessPointImageBase64;
        private final GrantFloorAccessButtonState grantFloorAccessButtonState;
        private final boolean searchEnabled;
        private final String selectedUnitNumber;

        /* JADX INFO: compiled from: FloorAccessModels.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/flooraccess/FloorAccessViewState$Start$GrantFloorAccessButtonState;", "", "<init>", "(Ljava/lang/String;I)V", "ENABLED", "DISABLED", "LOADING", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public enum GrantFloorAccessButtonState {
            ENABLED,
            DISABLED,
            LOADING;

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

            public static EnumEntries<GrantFloorAccessButtonState> getEntries() {
                return $ENTRIES;
            }
        }

        public Start(String str, String selectedUnitNumber, GrantFloorAccessButtonState grantFloorAccessButtonState) {
            Intrinsics.checkNotNullParameter(selectedUnitNumber, "selectedUnitNumber");
            Intrinsics.checkNotNullParameter(grantFloorAccessButtonState, "grantFloorAccessButtonState");
            this.accessPointImageBase64 = str;
            this.selectedUnitNumber = selectedUnitNumber;
            this.grantFloorAccessButtonState = grantFloorAccessButtonState;
            this.searchEnabled = grantFloorAccessButtonState != GrantFloorAccessButtonState.LOADING;
        }

        public static /* synthetic */ Start copy$default(Start start, String str, String str2, GrantFloorAccessButtonState grantFloorAccessButtonState, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = start.accessPointImageBase64;
            }
            if ((i2 & 2) != 0) {
                str2 = start.selectedUnitNumber;
            }
            if ((i2 & 4) != 0) {
                grantFloorAccessButtonState = start.grantFloorAccessButtonState;
            }
            return start.copy(str, str2, grantFloorAccessButtonState);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAccessPointImageBase64() {
            return this.accessPointImageBase64;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSelectedUnitNumber() {
            return this.selectedUnitNumber;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final GrantFloorAccessButtonState getGrantFloorAccessButtonState() {
            return this.grantFloorAccessButtonState;
        }

        public final Start copy(String accessPointImageBase64, String selectedUnitNumber, GrantFloorAccessButtonState grantFloorAccessButtonState) {
            Intrinsics.checkNotNullParameter(selectedUnitNumber, "selectedUnitNumber");
            Intrinsics.checkNotNullParameter(grantFloorAccessButtonState, "grantFloorAccessButtonState");
            return new Start(accessPointImageBase64, selectedUnitNumber, grantFloorAccessButtonState);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Start)) {
                return false;
            }
            Start start = (Start) other;
            return Intrinsics.areEqual(this.accessPointImageBase64, start.accessPointImageBase64) && Intrinsics.areEqual(this.selectedUnitNumber, start.selectedUnitNumber) && this.grantFloorAccessButtonState == start.grantFloorAccessButtonState;
        }

        public final String getAccessPointImageBase64() {
            return this.accessPointImageBase64;
        }

        public final GrantFloorAccessButtonState getGrantFloorAccessButtonState() {
            return this.grantFloorAccessButtonState;
        }

        /* JADX INFO: renamed from: getSearchEnabled$RabbitAndroidAccessInformation_release, reason: from getter */
        public final boolean getSearchEnabled() {
            return this.searchEnabled;
        }

        public final String getSelectedUnitNumber() {
            return this.selectedUnitNumber;
        }

        public int hashCode() {
            String str = this.accessPointImageBase64;
            return this.grantFloorAccessButtonState.hashCode() + c$$ExternalSyntheticOutline0.m((str == null ? 0 : str.hashCode()) * 31, 31, this.selectedUnitNumber);
        }

        public String toString() {
            String str = this.accessPointImageBase64;
            String str2 = this.selectedUnitNumber;
            GrantFloorAccessButtonState grantFloorAccessButtonState = this.grantFloorAccessButtonState;
            StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("Start(accessPointImageBase64=", str, ", selectedUnitNumber=", str2, ", grantFloorAccessButtonState=");
            sbM.append(grantFloorAccessButtonState);
            sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
            return sbM.toString();
        }
    }
}
