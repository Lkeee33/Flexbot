package com.withpersona.sdk2.inquiry.steps.ui.components.utils;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CountryCodeUtils.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class PhoneNumberInfo {
    public final String countryCode;
    public final String localPhoneNumber;

    public PhoneNumberInfo(String countryCode, String localPhoneNumber) {
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(localPhoneNumber, "localPhoneNumber");
        this.countryCode = countryCode;
        this.localPhoneNumber = localPhoneNumber;
    }

    public static PhoneNumberInfo copy$default(PhoneNumberInfo phoneNumberInfo, String countryCode, String localPhoneNumber, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            countryCode = phoneNumberInfo.countryCode;
        }
        if ((i2 & 2) != 0) {
            localPhoneNumber = phoneNumberInfo.localPhoneNumber;
        }
        phoneNumberInfo.getClass();
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(localPhoneNumber, "localPhoneNumber");
        return new PhoneNumberInfo(countryCode, localPhoneNumber);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PhoneNumberInfo)) {
            return false;
        }
        PhoneNumberInfo phoneNumberInfo = (PhoneNumberInfo) obj;
        return Intrinsics.areEqual(this.countryCode, phoneNumberInfo.countryCode) && Intrinsics.areEqual(this.localPhoneNumber, phoneNumberInfo.localPhoneNumber);
    }

    public final int hashCode() {
        return this.localPhoneNumber.hashCode() + (this.countryCode.hashCode() * 31);
    }

    public final String toString() {
        return Q$$ExternalSyntheticOutline0.m("PhoneNumberInfo(countryCode=", this.countryCode, ", localPhoneNumber=", this.localPhoneNumber, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
