package com.amazon.rabbit.widgets.homescreen.data;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: UserDataProvider.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\tJ\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\u0004H&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/widgets/homescreen/data/UserDataProvider;", "", "userData", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/amazon/rabbit/widgets/homescreen/data/UserDataProvider$UserData;", "getUserData", "()Lkotlinx/coroutines/flow/StateFlow;", "setUserData", "", "UserData", "widgets-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface UserDataProvider {

    /* JADX INFO: compiled from: UserDataProvider.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/widgets/homescreen/data/UserDataProvider$UserData;", "", "firstName", "", "lastName", "operationStatus", "personCompanyType", "countryCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getFirstName", "()Ljava/lang/String;", "getLastName", "getOperationStatus", "getPersonCompanyType", "getCountryCode", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "widgets-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class UserData {
        public static final int $stable = 0;
        private final String countryCode;
        private final String firstName;
        private final String lastName;
        private final String operationStatus;
        private final String personCompanyType;

        public UserData(String firstName, String lastName, String operationStatus, String personCompanyType, String countryCode) {
            Intrinsics.checkNotNullParameter(firstName, "firstName");
            Intrinsics.checkNotNullParameter(lastName, "lastName");
            Intrinsics.checkNotNullParameter(operationStatus, "operationStatus");
            Intrinsics.checkNotNullParameter(personCompanyType, "personCompanyType");
            Intrinsics.checkNotNullParameter(countryCode, "countryCode");
            this.firstName = firstName;
            this.lastName = lastName;
            this.operationStatus = operationStatus;
            this.personCompanyType = personCompanyType;
            this.countryCode = countryCode;
        }

        public static /* synthetic */ UserData copy$default(UserData userData, String str, String str2, String str3, String str4, String str5, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = userData.firstName;
            }
            if ((i2 & 2) != 0) {
                str2 = userData.lastName;
            }
            if ((i2 & 4) != 0) {
                str3 = userData.operationStatus;
            }
            if ((i2 & 8) != 0) {
                str4 = userData.personCompanyType;
            }
            if ((i2 & 16) != 0) {
                str5 = userData.countryCode;
            }
            String str6 = str5;
            String str7 = str3;
            return userData.copy(str, str2, str7, str4, str6);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getFirstName() {
            return this.firstName;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getLastName() {
            return this.lastName;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getOperationStatus() {
            return this.operationStatus;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getPersonCompanyType() {
            return this.personCompanyType;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getCountryCode() {
            return this.countryCode;
        }

        public final UserData copy(String firstName, String lastName, String operationStatus, String personCompanyType, String countryCode) {
            Intrinsics.checkNotNullParameter(firstName, "firstName");
            Intrinsics.checkNotNullParameter(lastName, "lastName");
            Intrinsics.checkNotNullParameter(operationStatus, "operationStatus");
            Intrinsics.checkNotNullParameter(personCompanyType, "personCompanyType");
            Intrinsics.checkNotNullParameter(countryCode, "countryCode");
            return new UserData(firstName, lastName, operationStatus, personCompanyType, countryCode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UserData)) {
                return false;
            }
            UserData userData = (UserData) other;
            return Intrinsics.areEqual(this.firstName, userData.firstName) && Intrinsics.areEqual(this.lastName, userData.lastName) && Intrinsics.areEqual(this.operationStatus, userData.operationStatus) && Intrinsics.areEqual(this.personCompanyType, userData.personCompanyType) && Intrinsics.areEqual(this.countryCode, userData.countryCode);
        }

        public final String getCountryCode() {
            return this.countryCode;
        }

        public final String getFirstName() {
            return this.firstName;
        }

        public final String getLastName() {
            return this.lastName;
        }

        public final String getOperationStatus() {
            return this.operationStatus;
        }

        public final String getPersonCompanyType() {
            return this.personCompanyType;
        }

        public int hashCode() {
            return this.countryCode.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.firstName.hashCode() * 31, 31, this.lastName), 31, this.operationStatus), 31, this.personCompanyType);
        }

        public String toString() {
            String str = this.firstName;
            String str2 = this.lastName;
            String str3 = this.operationStatus;
            String str4 = this.personCompanyType;
            String str5 = this.countryCode;
            StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("UserData(firstName=", str, ", lastName=", str2, ", operationStatus=");
            MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", personCompanyType=", str4, ", countryCode=");
            return G$$ExternalSyntheticOutline0.m(sbM, str5, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    StateFlow<UserData> getUserData();

    void setUserData(UserData userData);
}
