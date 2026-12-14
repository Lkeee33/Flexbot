package com.amazon.rabbit.android.onroad.utdagent;

import a.C0742g$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import com.amazon.rabbit.android.data.feedback.dao.FeedbackDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UTDAgentModels.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004J\n\u0010 \u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006!"}, d2 = {"Lcom/amazon/rabbit/android/onroad/utdagent/AlternateDeliveryLocation;", "", "name", "", PlaceEnrichmentDaoImpl.COL_PLACE_ADDRESS, "geocode", "Lcom/amazon/rabbit/android/onroad/utdagent/Geocode;", "locationType", "authorizationMessage", FeedbackDaoConstants.COL_ACCESS_CODE, "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/onroad/utdagent/Geocode;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getAddress", "getGeocode", "()Lcom/amazon/rabbit/android/onroad/utdagent/Geocode;", "getLocationType", "getAuthorizationMessage", "getAccessCode", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AlternateDeliveryLocation {
    private final String accessCode;
    private final String address;
    private final String authorizationMessage;
    private final Geocode geocode;
    private final String locationType;
    private final String name;

    public AlternateDeliveryLocation(String str, String str2, Geocode geocode, String str3, String str4, String str5) {
        this.name = str;
        this.address = str2;
        this.geocode = geocode;
        this.locationType = str3;
        this.authorizationMessage = str4;
        this.accessCode = str5;
    }

    public static /* synthetic */ AlternateDeliveryLocation copy$default(AlternateDeliveryLocation alternateDeliveryLocation, String str, String str2, Geocode geocode, String str3, String str4, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = alternateDeliveryLocation.name;
        }
        if ((i2 & 2) != 0) {
            str2 = alternateDeliveryLocation.address;
        }
        if ((i2 & 4) != 0) {
            geocode = alternateDeliveryLocation.geocode;
        }
        if ((i2 & 8) != 0) {
            str3 = alternateDeliveryLocation.locationType;
        }
        if ((i2 & 16) != 0) {
            str4 = alternateDeliveryLocation.authorizationMessage;
        }
        if ((i2 & 32) != 0) {
            str5 = alternateDeliveryLocation.accessCode;
        }
        String str6 = str4;
        String str7 = str5;
        return alternateDeliveryLocation.copy(str, str2, geocode, str3, str6, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAddress() {
        return this.address;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Geocode getGeocode() {
        return this.geocode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLocationType() {
        return this.locationType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAuthorizationMessage() {
        return this.authorizationMessage;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAccessCode() {
        return this.accessCode;
    }

    public final AlternateDeliveryLocation copy(String name, String address, Geocode geocode, String locationType, String authorizationMessage, String accessCode) {
        return new AlternateDeliveryLocation(name, address, geocode, locationType, authorizationMessage, accessCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AlternateDeliveryLocation)) {
            return false;
        }
        AlternateDeliveryLocation alternateDeliveryLocation = (AlternateDeliveryLocation) other;
        return Intrinsics.areEqual(this.name, alternateDeliveryLocation.name) && Intrinsics.areEqual(this.address, alternateDeliveryLocation.address) && Intrinsics.areEqual(this.geocode, alternateDeliveryLocation.geocode) && Intrinsics.areEqual(this.locationType, alternateDeliveryLocation.locationType) && Intrinsics.areEqual(this.authorizationMessage, alternateDeliveryLocation.authorizationMessage) && Intrinsics.areEqual(this.accessCode, alternateDeliveryLocation.accessCode);
    }

    public final String getAccessCode() {
        return this.accessCode;
    }

    public final String getAddress() {
        return this.address;
    }

    public final String getAuthorizationMessage() {
        return this.authorizationMessage;
    }

    public final Geocode getGeocode() {
        return this.geocode;
    }

    public final String getLocationType() {
        return this.locationType;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.address;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Geocode geocode = this.geocode;
        int iHashCode3 = (iHashCode2 + (geocode == null ? 0 : geocode.hashCode())) * 31;
        String str3 = this.locationType;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.authorizationMessage;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.accessCode;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        String str = this.name;
        String str2 = this.address;
        Geocode geocode = this.geocode;
        String str3 = this.locationType;
        String str4 = this.authorizationMessage;
        String str5 = this.accessCode;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("AlternateDeliveryLocation(name=", str, ", address=", str2, ", geocode=");
        sbM.append(geocode);
        sbM.append(", locationType=");
        sbM.append(str3);
        sbM.append(", authorizationMessage=");
        return C0742g$$ExternalSyntheticOutline0.m(sbM, str4, ", accessCode=", str5, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
