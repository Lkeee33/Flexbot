package com.amazon.rabbit.android.payments.sdk.presentation.cashcollection;

import a.D$$ExternalSyntheticOutline1;
import a.G$$ExternalSyntheticOutline0;
import a.J$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.camera.core.impl.AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0;
import androidx.camera.view.PendingValue$$ExternalSyntheticOutline0;
import androidx.core.flagging.Flags$Companion$$ExternalSyntheticApiModelOutline0;
import com.amazon.rabbit.android.data.currency.Money;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.math.BigDecimal;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CashCollectionContract.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u001e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bw\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\u0010\u0010\u000f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0006HÆ\u0003J\t\u0010#\u001a\u00020\bHÆ\u0003J\t\u0010$\u001a\u00020\u0006HÆ\u0003J\t\u0010%\u001a\u00020\u0006HÆ\u0003J\t\u0010&\u001a\u00020\fHÆ\u0003J\t\u0010'\u001a\u00020\u0006HÆ\u0003J\t\u0010(\u001a\u00020\fHÆ\u0003J\u0013\u0010)\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u0010HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0083\u0001\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\f2\u0012\b\u0002\u0010\u000f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0014\u0010,\u001a\u00020\u00062\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010.\u001a\u00020/HÖ\u0081\u0004J\n\u00100\u001a\u00020\fHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0017R\u0011\u0010\n\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\r\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0017R\u0011\u0010\u000e\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u001b\u0010\u000f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001b¨\u00061"}, d2 = {"Lcom/amazon/rabbit/android/payments/sdk/presentation/cashcollection/CashCollectionContract;", "", "amountDue", "Lcom/amazon/rabbit/android/data/currency/Money;", "maxCashLoad", "isOVDVerified", "", "maxOverpay", "Ljava/math/BigDecimal;", "isCashLoadSupported", "isExactButtonDisabled", "cashLoadLimitExceedString", "", "isPrepaidStop", "stopId", "correlationIds", "", "ovdVerificationCode", "<init>", "(Lcom/amazon/rabbit/android/data/currency/Money;Lcom/amazon/rabbit/android/data/currency/Money;ZLjava/math/BigDecimal;ZZLjava/lang/String;ZLjava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getAmountDue", "()Lcom/amazon/rabbit/android/data/currency/Money;", "getMaxCashLoad", "()Z", "getMaxOverpay", "()Ljava/math/BigDecimal;", "getCashLoadLimitExceedString", "()Ljava/lang/String;", "getStopId", "getCorrelationIds", "()Ljava/util/List;", "getOvdVerificationCode", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "hashCode", "", "toString", "RabbitPaymentsSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CashCollectionContract {
    private final Money amountDue;
    private final String cashLoadLimitExceedString;
    private final List<String> correlationIds;
    private final boolean isCashLoadSupported;
    private final boolean isExactButtonDisabled;
    private final boolean isOVDVerified;
    private final boolean isPrepaidStop;
    private final Money maxCashLoad;
    private final BigDecimal maxOverpay;
    private final String ovdVerificationCode;
    private final String stopId;

    public CashCollectionContract(Money amountDue, Money maxCashLoad, boolean z2, BigDecimal maxOverpay, boolean z3, boolean z4, String cashLoadLimitExceedString, boolean z5, String stopId, List<String> list, String str) {
        Intrinsics.checkNotNullParameter(amountDue, "amountDue");
        Intrinsics.checkNotNullParameter(maxCashLoad, "maxCashLoad");
        Intrinsics.checkNotNullParameter(maxOverpay, "maxOverpay");
        Intrinsics.checkNotNullParameter(cashLoadLimitExceedString, "cashLoadLimitExceedString");
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        this.amountDue = amountDue;
        this.maxCashLoad = maxCashLoad;
        this.isOVDVerified = z2;
        this.maxOverpay = maxOverpay;
        this.isCashLoadSupported = z3;
        this.isExactButtonDisabled = z4;
        this.cashLoadLimitExceedString = cashLoadLimitExceedString;
        this.isPrepaidStop = z5;
        this.stopId = stopId;
        this.correlationIds = list;
        this.ovdVerificationCode = str;
    }

    public /* synthetic */ CashCollectionContract(Money money, Money money2, boolean z2, BigDecimal bigDecimal, boolean z3, boolean z4, String str, boolean z5, String str2, List list, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        Money money3;
        Money money4;
        BigDecimal bigDecimal2;
        if ((i2 & 2) != 0) {
            money3 = money;
            money4 = new Money(BigDecimal.ZERO, money3.currency);
        } else {
            money3 = money;
            money4 = money2;
        }
        boolean z6 = (i2 & 4) != 0 ? false : z2;
        if ((i2 & 8) != 0) {
            BigDecimal ZERO = BigDecimal.ZERO;
            Intrinsics.checkNotNullExpressionValue(ZERO, "ZERO");
            bigDecimal2 = ZERO;
        } else {
            bigDecimal2 = bigDecimal;
        }
        this(money3, money4, z6, bigDecimal2, (i2 & 16) != 0 ? false : z3, z4, str, (i2 & 128) != 0 ? false : z5, str2, list, (i2 & 1024) != 0 ? null : str3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CashCollectionContract copy$default(CashCollectionContract cashCollectionContract, Money money, Money money2, boolean z2, BigDecimal bigDecimal, boolean z3, boolean z4, String str, boolean z5, String str2, List list, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            money = cashCollectionContract.amountDue;
        }
        if ((i2 & 2) != 0) {
            money2 = cashCollectionContract.maxCashLoad;
        }
        if ((i2 & 4) != 0) {
            z2 = cashCollectionContract.isOVDVerified;
        }
        if ((i2 & 8) != 0) {
            bigDecimal = cashCollectionContract.maxOverpay;
        }
        if ((i2 & 16) != 0) {
            z3 = cashCollectionContract.isCashLoadSupported;
        }
        if ((i2 & 32) != 0) {
            z4 = cashCollectionContract.isExactButtonDisabled;
        }
        if ((i2 & 64) != 0) {
            str = cashCollectionContract.cashLoadLimitExceedString;
        }
        if ((i2 & 128) != 0) {
            z5 = cashCollectionContract.isPrepaidStop;
        }
        if ((i2 & 256) != 0) {
            str2 = cashCollectionContract.stopId;
        }
        if ((i2 & 512) != 0) {
            list = cashCollectionContract.correlationIds;
        }
        if ((i2 & 1024) != 0) {
            str3 = cashCollectionContract.ovdVerificationCode;
        }
        List list2 = list;
        String str4 = str3;
        boolean z6 = z5;
        String str5 = str2;
        boolean z7 = z4;
        String str6 = str;
        boolean z8 = z3;
        boolean z9 = z2;
        return cashCollectionContract.copy(money, money2, z9, bigDecimal, z8, z7, str6, z6, str5, list2, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Money getAmountDue() {
        return this.amountDue;
    }

    public final List<String> component10() {
        return this.correlationIds;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getOvdVerificationCode() {
        return this.ovdVerificationCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Money getMaxCashLoad() {
        return this.maxCashLoad;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsOVDVerified() {
        return this.isOVDVerified;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final BigDecimal getMaxOverpay() {
        return this.maxOverpay;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsCashLoadSupported() {
        return this.isCashLoadSupported;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsExactButtonDisabled() {
        return this.isExactButtonDisabled;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCashLoadLimitExceedString() {
        return this.cashLoadLimitExceedString;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsPrepaidStop() {
        return this.isPrepaidStop;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getStopId() {
        return this.stopId;
    }

    public final CashCollectionContract copy(Money amountDue, Money maxCashLoad, boolean isOVDVerified, BigDecimal maxOverpay, boolean isCashLoadSupported, boolean isExactButtonDisabled, String cashLoadLimitExceedString, boolean isPrepaidStop, String stopId, List<String> correlationIds, String ovdVerificationCode) {
        Intrinsics.checkNotNullParameter(amountDue, "amountDue");
        Intrinsics.checkNotNullParameter(maxCashLoad, "maxCashLoad");
        Intrinsics.checkNotNullParameter(maxOverpay, "maxOverpay");
        Intrinsics.checkNotNullParameter(cashLoadLimitExceedString, "cashLoadLimitExceedString");
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        return new CashCollectionContract(amountDue, maxCashLoad, isOVDVerified, maxOverpay, isCashLoadSupported, isExactButtonDisabled, cashLoadLimitExceedString, isPrepaidStop, stopId, correlationIds, ovdVerificationCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CashCollectionContract)) {
            return false;
        }
        CashCollectionContract cashCollectionContract = (CashCollectionContract) other;
        return Intrinsics.areEqual(this.amountDue, cashCollectionContract.amountDue) && Intrinsics.areEqual(this.maxCashLoad, cashCollectionContract.maxCashLoad) && this.isOVDVerified == cashCollectionContract.isOVDVerified && Intrinsics.areEqual(this.maxOverpay, cashCollectionContract.maxOverpay) && this.isCashLoadSupported == cashCollectionContract.isCashLoadSupported && this.isExactButtonDisabled == cashCollectionContract.isExactButtonDisabled && Intrinsics.areEqual(this.cashLoadLimitExceedString, cashCollectionContract.cashLoadLimitExceedString) && this.isPrepaidStop == cashCollectionContract.isPrepaidStop && Intrinsics.areEqual(this.stopId, cashCollectionContract.stopId) && Intrinsics.areEqual(this.correlationIds, cashCollectionContract.correlationIds) && Intrinsics.areEqual(this.ovdVerificationCode, cashCollectionContract.ovdVerificationCode);
    }

    public final Money getAmountDue() {
        return this.amountDue;
    }

    public final String getCashLoadLimitExceedString() {
        return this.cashLoadLimitExceedString;
    }

    public final List<String> getCorrelationIds() {
        return this.correlationIds;
    }

    public final Money getMaxCashLoad() {
        return this.maxCashLoad;
    }

    public final BigDecimal getMaxOverpay() {
        return this.maxOverpay;
    }

    public final String getOvdVerificationCode() {
        return this.ovdVerificationCode;
    }

    public final String getStopId() {
        return this.stopId;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m((this.maxOverpay.hashCode() + J$$ExternalSyntheticOutline0.m(PendingValue$$ExternalSyntheticOutline0.m(this.maxCashLoad, this.amountDue.hashCode() * 31, 31), 31, this.isOVDVerified)) * 31, 31, this.isCashLoadSupported), 31, this.isExactButtonDisabled), 31, this.cashLoadLimitExceedString), 31, this.isPrepaidStop), 31, this.stopId);
        List<String> list = this.correlationIds;
        int iHashCode = (iM + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.ovdVerificationCode;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final boolean isCashLoadSupported() {
        return this.isCashLoadSupported;
    }

    public final boolean isExactButtonDisabled() {
        return this.isExactButtonDisabled;
    }

    public final boolean isOVDVerified() {
        return this.isOVDVerified;
    }

    public final boolean isPrepaidStop() {
        return this.isPrepaidStop;
    }

    public String toString() {
        Money money = this.amountDue;
        Money money2 = this.maxCashLoad;
        boolean z2 = this.isOVDVerified;
        BigDecimal bigDecimal = this.maxOverpay;
        boolean z3 = this.isCashLoadSupported;
        boolean z4 = this.isExactButtonDisabled;
        String str = this.cashLoadLimitExceedString;
        boolean z5 = this.isPrepaidStop;
        String str2 = this.stopId;
        List<String> list = this.correlationIds;
        String str3 = this.ovdVerificationCode;
        StringBuilder sb = new StringBuilder("CashCollectionContract(amountDue=");
        sb.append(money);
        sb.append(", maxCashLoad=");
        sb.append(money2);
        sb.append(", isOVDVerified=");
        sb.append(z2);
        sb.append(", maxOverpay=");
        sb.append(bigDecimal);
        sb.append(", isCashLoadSupported=");
        AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(sb, z3, ", isExactButtonDisabled=", z4, ", cashLoadLimitExceedString=");
        Flags$Companion$$ExternalSyntheticApiModelOutline0.m(str, ", isPrepaidStop=", ", stopId=", sb, z5);
        D$$ExternalSyntheticOutline1.m(str2, ", correlationIds=", ", ovdVerificationCode=", sb, list);
        return G$$ExternalSyntheticOutline0.m(sb, str3, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
