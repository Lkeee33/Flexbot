package com.amazon.rabbit.android.data.payments.model;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.identity.auth.device.utils.AccountConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UserPaymentInfo.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0007HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J;\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/data/payments/model/UserPaymentInfo;", "", "transporterId", "", "bankAccountTail", "accountHolder", AccountConstants.SUB_AUTHENTICATOR_ACCOUNT_TYPE_ATTRIBUTE, "Lcom/amazon/rabbit/android/data/payments/model/BankAccountType;", "countryCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/data/payments/model/BankAccountType;Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UserPaymentInfo {
    public static final int $stable = 0;
    public final String accountHolder;
    public final BankAccountType accountType;
    public final String bankAccountTail;
    public final String countryCode;
    public final String transporterId;

    public UserPaymentInfo(String transporterId, String bankAccountTail, String accountHolder, BankAccountType accountType, String countryCode) {
        Intrinsics.checkNotNullParameter(transporterId, "transporterId");
        Intrinsics.checkNotNullParameter(bankAccountTail, "bankAccountTail");
        Intrinsics.checkNotNullParameter(accountHolder, "accountHolder");
        Intrinsics.checkNotNullParameter(accountType, "accountType");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        this.transporterId = transporterId;
        this.bankAccountTail = bankAccountTail;
        this.accountHolder = accountHolder;
        this.accountType = accountType;
        this.countryCode = countryCode;
    }

    public static /* synthetic */ UserPaymentInfo copy$default(UserPaymentInfo userPaymentInfo, String str, String str2, String str3, BankAccountType bankAccountType, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = userPaymentInfo.transporterId;
        }
        if ((i2 & 2) != 0) {
            str2 = userPaymentInfo.bankAccountTail;
        }
        if ((i2 & 4) != 0) {
            str3 = userPaymentInfo.accountHolder;
        }
        if ((i2 & 8) != 0) {
            bankAccountType = userPaymentInfo.accountType;
        }
        if ((i2 & 16) != 0) {
            str4 = userPaymentInfo.countryCode;
        }
        String str5 = str4;
        String str6 = str3;
        return userPaymentInfo.copy(str, str2, str6, bankAccountType, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTransporterId() {
        return this.transporterId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBankAccountTail() {
        return this.bankAccountTail;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAccountHolder() {
        return this.accountHolder;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final BankAccountType getAccountType() {
        return this.accountType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCountryCode() {
        return this.countryCode;
    }

    public final UserPaymentInfo copy(String transporterId, String bankAccountTail, String accountHolder, BankAccountType accountType, String countryCode) {
        Intrinsics.checkNotNullParameter(transporterId, "transporterId");
        Intrinsics.checkNotNullParameter(bankAccountTail, "bankAccountTail");
        Intrinsics.checkNotNullParameter(accountHolder, "accountHolder");
        Intrinsics.checkNotNullParameter(accountType, "accountType");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        return new UserPaymentInfo(transporterId, bankAccountTail, accountHolder, accountType, countryCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserPaymentInfo)) {
            return false;
        }
        UserPaymentInfo userPaymentInfo = (UserPaymentInfo) other;
        return Intrinsics.areEqual(this.transporterId, userPaymentInfo.transporterId) && Intrinsics.areEqual(this.bankAccountTail, userPaymentInfo.bankAccountTail) && Intrinsics.areEqual(this.accountHolder, userPaymentInfo.accountHolder) && this.accountType == userPaymentInfo.accountType && Intrinsics.areEqual(this.countryCode, userPaymentInfo.countryCode);
    }

    public int hashCode() {
        return this.countryCode.hashCode() + ((this.accountType.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.transporterId.hashCode() * 31, 31, this.bankAccountTail), 31, this.accountHolder)) * 31);
    }

    public String toString() {
        String str = this.transporterId;
        String str2 = this.bankAccountTail;
        String str3 = this.accountHolder;
        BankAccountType bankAccountType = this.accountType;
        String str4 = this.countryCode;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("UserPaymentInfo(transporterId=", str, ", bankAccountTail=", str2, ", accountHolder=");
        sbM.append(str3);
        sbM.append(", accountType=");
        sbM.append(bankAccountType);
        sbM.append(", countryCode=");
        return G$$ExternalSyntheticOutline0.m(sbM, str4, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
