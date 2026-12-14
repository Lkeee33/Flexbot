package com.amazon.kycpaymentsdkservice.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.beans.ConstructorProperties;

/* JADX INFO: loaded from: classes25.dex */
public final class SendKeyDetailsResponse {
    private final int responseCode;

    @ConstructorProperties({"responseCode"})
    public SendKeyDetailsResponse(int i2) {
        this.responseCode = i2;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof SendKeyDetailsResponse) && getResponseCode() == ((SendKeyDetailsResponse) obj).getResponseCode();
    }

    public int getResponseCode() {
        return this.responseCode;
    }

    public int hashCode() {
        return getResponseCode() + 59;
    }

    public String toString() {
        return "SendKeyDetailsResponse(responseCode=" + getResponseCode() + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
