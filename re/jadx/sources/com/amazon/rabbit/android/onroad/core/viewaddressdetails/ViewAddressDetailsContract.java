package com.amazon.rabbit.android.onroad.core.viewaddressdetails;

import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewAddressDetailsContract.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\n\u0010\u0010\u001a\u00020\u0003H\u0096\u0080\u0004J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\u0012J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\u0014J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\u0016J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\u0018J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\u001aJE\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020 HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006!"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/viewaddressdetails/ViewAddressDetailsContract;", "", "name", "", PlaceEnrichmentDaoImpl.COL_PLACE_ADDRESS, "addressLine2", "cityStateZip", "landmark", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getName$RabbitAndroidOnRoadCore_release", "()Ljava/lang/String;", "getAddress$RabbitAndroidOnRoadCore_release", "getAddressLine2$RabbitAndroidOnRoadCore_release", "getCityStateZip$RabbitAndroidOnRoadCore_release", "getLandmark$RabbitAndroidOnRoadCore_release", "toString", "component1", "component1$RabbitAndroidOnRoadCore_release", "component2", "component2$RabbitAndroidOnRoadCore_release", "component3", "component3$RabbitAndroidOnRoadCore_release", "component4", "component4$RabbitAndroidOnRoadCore_release", "component5", "component5$RabbitAndroidOnRoadCore_release", "copy", "equals", "", "other", "hashCode", "", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ViewAddressDetailsContract {
    private final String address;
    private final String addressLine2;
    private final String cityStateZip;
    private final String landmark;
    private final String name;

    public ViewAddressDetailsContract() {
        this(null, null, null, null, null, 31, null);
    }

    public ViewAddressDetailsContract(String str, String str2, String str3, String str4, String str5) {
        this.name = str;
        this.address = str2;
        this.addressLine2 = str3;
        this.cityStateZip = str4;
        this.landmark = str5;
    }

    public /* synthetic */ ViewAddressDetailsContract(String str, String str2, String str3, String str4, String str5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? null : str5);
    }

    public static /* synthetic */ ViewAddressDetailsContract copy$default(ViewAddressDetailsContract viewAddressDetailsContract, String str, String str2, String str3, String str4, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = viewAddressDetailsContract.name;
        }
        if ((i2 & 2) != 0) {
            str2 = viewAddressDetailsContract.address;
        }
        if ((i2 & 4) != 0) {
            str3 = viewAddressDetailsContract.addressLine2;
        }
        if ((i2 & 8) != 0) {
            str4 = viewAddressDetailsContract.cityStateZip;
        }
        if ((i2 & 16) != 0) {
            str5 = viewAddressDetailsContract.landmark;
        }
        String str6 = str5;
        String str7 = str3;
        return viewAddressDetailsContract.copy(str, str2, str7, str4, str6);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidOnRoadCore_release, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidOnRoadCore_release, reason: from getter */
    public final String getAddress() {
        return this.address;
    }

    /* JADX INFO: renamed from: component3$RabbitAndroidOnRoadCore_release, reason: from getter */
    public final String getAddressLine2() {
        return this.addressLine2;
    }

    /* JADX INFO: renamed from: component4$RabbitAndroidOnRoadCore_release, reason: from getter */
    public final String getCityStateZip() {
        return this.cityStateZip;
    }

    /* JADX INFO: renamed from: component5$RabbitAndroidOnRoadCore_release, reason: from getter */
    public final String getLandmark() {
        return this.landmark;
    }

    public final ViewAddressDetailsContract copy(String name, String address, String addressLine2, String cityStateZip, String landmark) {
        return new ViewAddressDetailsContract(name, address, addressLine2, cityStateZip, landmark);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ViewAddressDetailsContract)) {
            return false;
        }
        ViewAddressDetailsContract viewAddressDetailsContract = (ViewAddressDetailsContract) other;
        return Intrinsics.areEqual(this.name, viewAddressDetailsContract.name) && Intrinsics.areEqual(this.address, viewAddressDetailsContract.address) && Intrinsics.areEqual(this.addressLine2, viewAddressDetailsContract.addressLine2) && Intrinsics.areEqual(this.cityStateZip, viewAddressDetailsContract.cityStateZip) && Intrinsics.areEqual(this.landmark, viewAddressDetailsContract.landmark);
    }

    public final String getAddress$RabbitAndroidOnRoadCore_release() {
        return this.address;
    }

    public final String getAddressLine2$RabbitAndroidOnRoadCore_release() {
        return this.addressLine2;
    }

    public final String getCityStateZip$RabbitAndroidOnRoadCore_release() {
        return this.cityStateZip;
    }

    public final String getLandmark$RabbitAndroidOnRoadCore_release() {
        return this.landmark;
    }

    public final String getName$RabbitAndroidOnRoadCore_release() {
        return this.name;
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.address;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.addressLine2;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.cityStateZip;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.landmark;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("ViewAddressDetailsContract(cityStateZip=", this.cityStateZip, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
