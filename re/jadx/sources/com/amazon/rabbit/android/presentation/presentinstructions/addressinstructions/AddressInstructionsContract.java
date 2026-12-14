package com.amazon.rabbit.android.presentation.presentinstructions.addressinstructions;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AddressInstructionsContract.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003JE\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/amazon/rabbit/android/presentation/presentinstructions/addressinstructions/AddressInstructionsContract;", "", "image", "", "locationText", PlaceEnrichmentDaoImpl.COL_PLACE_ADDRESS, "header", "locationNotes", "Lcom/amazon/rabbit/android/presentation/presentinstructions/addressinstructions/LocationNotes;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/presentation/presentinstructions/addressinstructions/LocationNotes;)V", "getImage", "()Ljava/lang/String;", "getLocationText", "getAddress", "getHeader", "getLocationNotes", "()Lcom/amazon/rabbit/android/presentation/presentinstructions/addressinstructions/LocationNotes;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AddressInstructionsContract {
    public static final int $stable = 0;
    private final String address;
    private final String header;
    private final String image;
    private final LocationNotes locationNotes;
    private final String locationText;

    public AddressInstructionsContract(String str, String str2, String str3, String str4, LocationNotes locationNotes) {
        this.image = str;
        this.locationText = str2;
        this.address = str3;
        this.header = str4;
        this.locationNotes = locationNotes;
    }

    public static /* synthetic */ AddressInstructionsContract copy$default(AddressInstructionsContract addressInstructionsContract, String str, String str2, String str3, String str4, LocationNotes locationNotes, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = addressInstructionsContract.image;
        }
        if ((i2 & 2) != 0) {
            str2 = addressInstructionsContract.locationText;
        }
        if ((i2 & 4) != 0) {
            str3 = addressInstructionsContract.address;
        }
        if ((i2 & 8) != 0) {
            str4 = addressInstructionsContract.header;
        }
        if ((i2 & 16) != 0) {
            locationNotes = addressInstructionsContract.locationNotes;
        }
        LocationNotes locationNotes2 = locationNotes;
        String str5 = str3;
        return addressInstructionsContract.copy(str, str2, str5, str4, locationNotes2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLocationText() {
        return this.locationText;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAddress() {
        return this.address;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final LocationNotes getLocationNotes() {
        return this.locationNotes;
    }

    public final AddressInstructionsContract copy(String image, String locationText, String address, String header, LocationNotes locationNotes) {
        return new AddressInstructionsContract(image, locationText, address, header, locationNotes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AddressInstructionsContract)) {
            return false;
        }
        AddressInstructionsContract addressInstructionsContract = (AddressInstructionsContract) other;
        return Intrinsics.areEqual(this.image, addressInstructionsContract.image) && Intrinsics.areEqual(this.locationText, addressInstructionsContract.locationText) && Intrinsics.areEqual(this.address, addressInstructionsContract.address) && Intrinsics.areEqual(this.header, addressInstructionsContract.header) && Intrinsics.areEqual(this.locationNotes, addressInstructionsContract.locationNotes);
    }

    public final String getAddress() {
        return this.address;
    }

    public final String getHeader() {
        return this.header;
    }

    public final String getImage() {
        return this.image;
    }

    public final LocationNotes getLocationNotes() {
        return this.locationNotes;
    }

    public final String getLocationText() {
        return this.locationText;
    }

    public int hashCode() {
        String str = this.image;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.locationText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.address;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.header;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        LocationNotes locationNotes = this.locationNotes;
        return iHashCode4 + (locationNotes != null ? locationNotes.hashCode() : 0);
    }

    public String toString() {
        String str = this.image;
        String str2 = this.locationText;
        String str3 = this.address;
        String str4 = this.header;
        LocationNotes locationNotes = this.locationNotes;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("AddressInstructionsContract(image=", str, ", locationText=", str2, ", address=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", header=", str4, ", locationNotes=");
        sbM.append(locationNotes);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
