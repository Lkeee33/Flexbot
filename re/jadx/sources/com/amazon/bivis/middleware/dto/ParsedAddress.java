package com.amazon.bivis.middleware.dto;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Address.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/bivis/middleware/dto/ParsedAddress;", "", "houseNumber", "", "streetName", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getHouseNumber", "()Ljava/lang/String;", "getStreetName", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ParsedAddress {
    private final String houseNumber;
    private final String streetName;

    public ParsedAddress(String str, String str2) {
        this.houseNumber = str;
        this.streetName = str2;
    }

    public static /* synthetic */ ParsedAddress copy$default(ParsedAddress parsedAddress, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = parsedAddress.houseNumber;
        }
        if ((i2 & 2) != 0) {
            str2 = parsedAddress.streetName;
        }
        return parsedAddress.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHouseNumber() {
        return this.houseNumber;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStreetName() {
        return this.streetName;
    }

    public final ParsedAddress copy(String houseNumber, String streetName) {
        return new ParsedAddress(houseNumber, streetName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParsedAddress)) {
            return false;
        }
        ParsedAddress parsedAddress = (ParsedAddress) other;
        return Intrinsics.areEqual(this.houseNumber, parsedAddress.houseNumber) && Intrinsics.areEqual(this.streetName, parsedAddress.streetName);
    }

    public final String getHouseNumber() {
        return this.houseNumber;
    }

    public final String getStreetName() {
        return this.streetName;
    }

    public int hashCode() {
        String str = this.houseNumber;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.streetName;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return Q$$ExternalSyntheticOutline0.m("ParsedAddress(houseNumber=", this.houseNumber, ", streetName=", this.streetName, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
