package com.iloq.mobile.keyupdater.remote;

import a.c$$ExternalSyntheticOutline0;
import androidx.annotation.Keep;
import androidx.collection.SieveCache$$ExternalSyntheticOutline0;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GetUrlRequest.kt */
/* JADX INFO: loaded from: classes15.dex */
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J1\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/iloq/mobile/keyupdater/remote/GetUrlRequest;", "", "customerCode", "", "defaultAddress", "serviceCode", "interfaceVersion", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getCustomerCode", "()Ljava/lang/String;", "getDefaultAddress", "getInterfaceVersion", "()I", "getServiceCode", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "iLoqMobileKeyUpdater_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class GetUrlRequest {

    @SerializedName("CustomerCode")
    private final String customerCode;

    @SerializedName("DefaultAddress")
    private final String defaultAddress;

    @SerializedName("InterfaceVersion")
    private final int interfaceVersion;

    @SerializedName("ServiceCode")
    private final String serviceCode;

    public GetUrlRequest(String customerCode, String defaultAddress, String serviceCode, int i2) {
        Intrinsics.checkNotNullParameter(customerCode, "customerCode");
        Intrinsics.checkNotNullParameter(defaultAddress, "defaultAddress");
        Intrinsics.checkNotNullParameter(serviceCode, "serviceCode");
        this.customerCode = customerCode;
        this.defaultAddress = defaultAddress;
        this.serviceCode = serviceCode;
        this.interfaceVersion = i2;
    }

    public /* synthetic */ GetUrlRequest(String str, String str2, String str3, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i3 & 4) != 0 ? "PhoneService" : str3, (i3 & 8) != 0 ? 1 : i2);
    }

    public static /* synthetic */ GetUrlRequest copy$default(GetUrlRequest getUrlRequest, String str, String str2, String str3, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = getUrlRequest.customerCode;
        }
        if ((i3 & 2) != 0) {
            str2 = getUrlRequest.defaultAddress;
        }
        if ((i3 & 4) != 0) {
            str3 = getUrlRequest.serviceCode;
        }
        if ((i3 & 8) != 0) {
            i2 = getUrlRequest.interfaceVersion;
        }
        return getUrlRequest.copy(str, str2, str3, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCustomerCode() {
        return this.customerCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDefaultAddress() {
        return this.defaultAddress;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getServiceCode() {
        return this.serviceCode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getInterfaceVersion() {
        return this.interfaceVersion;
    }

    public final GetUrlRequest copy(String customerCode, String defaultAddress, String serviceCode, int interfaceVersion) {
        Intrinsics.checkNotNullParameter(customerCode, "customerCode");
        Intrinsics.checkNotNullParameter(defaultAddress, "defaultAddress");
        Intrinsics.checkNotNullParameter(serviceCode, "serviceCode");
        return new GetUrlRequest(customerCode, defaultAddress, serviceCode, interfaceVersion);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetUrlRequest)) {
            return false;
        }
        GetUrlRequest getUrlRequest = (GetUrlRequest) other;
        return Intrinsics.areEqual(this.customerCode, getUrlRequest.customerCode) && Intrinsics.areEqual(this.defaultAddress, getUrlRequest.defaultAddress) && Intrinsics.areEqual(this.serviceCode, getUrlRequest.serviceCode) && this.interfaceVersion == getUrlRequest.interfaceVersion;
    }

    public final String getCustomerCode() {
        return this.customerCode;
    }

    public final String getDefaultAddress() {
        return this.defaultAddress;
    }

    public final int getInterfaceVersion() {
        return this.interfaceVersion;
    }

    public final String getServiceCode() {
        return this.serviceCode;
    }

    public int hashCode() {
        return Integer.hashCode(this.interfaceVersion) + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.customerCode.hashCode() * 31, 31, this.defaultAddress), 31, this.serviceCode);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GetUrlRequest(customerCode=");
        sb.append(this.customerCode);
        sb.append(", defaultAddress=");
        sb.append(this.defaultAddress);
        sb.append(", serviceCode=");
        sb.append(this.serviceCode);
        sb.append(", interfaceVersion=");
        return SieveCache$$ExternalSyntheticOutline0.m(sb, this.interfaceVersion, ')');
    }
}
