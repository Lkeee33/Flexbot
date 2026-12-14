package com.amazon.rabbit.android.accessinformation.api.model;

import a.B$$ExternalSyntheticOutline0;
import a.D$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Size;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.appcompat.view.menu.CascadingMenuPopup$$ExternalSyntheticOutline0;
import com.amazon.driversafety.enforcement.models.EnforcementSummary$$ExternalSyntheticOutline0;
import com.amazon.keygatewayservice.constants.AccessPointType;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import com.amazon.rabbit.android.ees.gateway.EesSyncManager$$ExternalSyntheticLambda0;
import com.amazon.rabbit.android.keyforbusiness.lockbox.common.HandleDeliveryExceptionTask;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.motivation.utils.QueryValidator;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DetailedAccessLevel.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001!B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\r\u001a\u00020\u0003J\u0006\u0010\u000e\u001a\u00020\u0003J\u0006\u0010\u000f\u001a\u00020\u0003J\u0006\u0010\u0010\u001a\u00020\u0005J\t\u0010\u0011\u001a\u00020\u0003HÂ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÂ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J/\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0006\u0010\u0015\u001a\u00020\u0016J\u0014\u0010\u0017\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\bHÖ\u0081\u0004J\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\""}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/model/DetailedAccessLevel;", "Landroid/os/Parcelable;", "accessCodesAvailable", "", "amazonAccessInfo", "Lcom/amazon/rabbit/android/accessinformation/api/model/DetailedAccessLevel$AmazonAccessInfo;", "preferredDeliveryReasonCodes", "", "", "<init>", "(ZLcom/amazon/rabbit/android/accessinformation/api/model/DetailedAccessLevel$AmazonAccessInfo;Ljava/util/List;)V", "getPreferredDeliveryReasonCodes", "()Ljava/util/List;", "hasNone", "hasAccessCodes", "hasAmazonAccess", "requireAmazonAccessInfo", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "AmazonAccessInfo", "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DetailedAccessLevel implements Parcelable {
    public static final Parcelable.Creator<DetailedAccessLevel> CREATOR = new Creator();
    private final boolean accessCodesAvailable;
    private final AmazonAccessInfo amazonAccessInfo;
    private final List<String> preferredDeliveryReasonCodes;

    /* JADX INFO: compiled from: DetailedAccessLevel.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001cB%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0001\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J)\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0003\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0004HÖ\u0081\u0004J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0010R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\u001d"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/model/DetailedAccessLevel$AmazonAccessInfo;", "Landroid/os/Parcelable;", QueryValidator.TR_ID_PARAM, "", "", "accessPoints", "Lcom/amazon/rabbit/android/accessinformation/api/model/DetailedAccessLevel$AmazonAccessInfo$AccessPointInfo;", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getTransportRequestIds", "()Ljava/util/List;", "getAccessPoints", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "AccessPointInfo", "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class AmazonAccessInfo implements Parcelable {
        public static final Parcelable.Creator<AmazonAccessInfo> CREATOR = new Creator();
        private final List<AccessPointInfo> accessPoints;
        private final List<String> transportRequestIds;

        /* JADX INFO: compiled from: DetailedAccessLevel.kt */
        @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\bHÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00030\nHÆ\u0003J\t\u0010 \u001a\u00020\fHÆ\u0003JU\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0006\u0010\"\u001a\u00020#J\u0014\u0010$\u001a\u00020\f2\b\u0010%\u001a\u0004\u0018\u00010&HÖ\u0083\u0004J\n\u0010'\u001a\u00020#HÖ\u0081\u0004J\n\u0010(\u001a\u00020\u0003HÖ\u0081\u0004J\u0016\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020#R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006."}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/model/DetailedAccessLevel$AmazonAccessInfo$AccessPointInfo;", "Landroid/os/Parcelable;", HandleDeliveryExceptionTask.KEY_ACCESS_POINT_ID, "", PlaceEnrichmentDaoImpl.COL_PLACE_ID, "name", "shortAddress", "accessPointType", "Lcom/amazon/keygatewayservice/constants/AccessPointType;", QueryValidator.TR_ID_PARAM, "", "hasAccessPointImage", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/keygatewayservice/constants/AccessPointType;Ljava/util/List;Z)V", "getAccessPointId", "()Ljava/lang/String;", "getPlaceId", "getName", "getShortAddress", "getAccessPointType", "()Lcom/amazon/keygatewayservice/constants/AccessPointType;", "getTransportRequestIds", "()Ljava/util/List;", "getHasAccessPointImage", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class AccessPointInfo implements Parcelable {
            public static final Parcelable.Creator<AccessPointInfo> CREATOR = new Creator();
            private final String accessPointId;
            private final AccessPointType accessPointType;
            private final boolean hasAccessPointImage;
            private final String name;
            private final String placeId;
            private final String shortAddress;
            private final List<String> transportRequestIds;

            /* JADX INFO: compiled from: DetailedAccessLevel.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<AccessPointInfo> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final AccessPointInfo createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    return new AccessPointInfo(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), AccessPointType.valueOf(parcel.readString()), parcel.createStringArrayList(), parcel.readInt() != 0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final AccessPointInfo[] newArray(int i2) {
                    return new AccessPointInfo[i2];
                }
            }

            public AccessPointInfo(String accessPointId, String placeId, String name, String shortAddress, AccessPointType accessPointType, List<String> transportRequestIds, boolean z2) {
                Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
                Intrinsics.checkNotNullParameter(placeId, "placeId");
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(shortAddress, "shortAddress");
                Intrinsics.checkNotNullParameter(accessPointType, "accessPointType");
                Intrinsics.checkNotNullParameter(transportRequestIds, "transportRequestIds");
                this.accessPointId = accessPointId;
                this.placeId = placeId;
                this.name = name;
                this.shortAddress = shortAddress;
                this.accessPointType = accessPointType;
                this.transportRequestIds = transportRequestIds;
                this.hasAccessPointImage = z2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ AccessPointInfo copy$default(AccessPointInfo accessPointInfo, String str, String str2, String str3, String str4, AccessPointType accessPointType, List list, boolean z2, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = accessPointInfo.accessPointId;
                }
                if ((i2 & 2) != 0) {
                    str2 = accessPointInfo.placeId;
                }
                if ((i2 & 4) != 0) {
                    str3 = accessPointInfo.name;
                }
                if ((i2 & 8) != 0) {
                    str4 = accessPointInfo.shortAddress;
                }
                if ((i2 & 16) != 0) {
                    accessPointType = accessPointInfo.accessPointType;
                }
                if ((i2 & 32) != 0) {
                    list = accessPointInfo.transportRequestIds;
                }
                if ((i2 & 64) != 0) {
                    z2 = accessPointInfo.hasAccessPointImage;
                }
                List list2 = list;
                boolean z3 = z2;
                AccessPointType accessPointType2 = accessPointType;
                String str5 = str3;
                return accessPointInfo.copy(str, str2, str5, str4, accessPointType2, list2, z3);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getAccessPointId() {
                return this.accessPointId;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getPlaceId() {
                return this.placeId;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getName() {
                return this.name;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getShortAddress() {
                return this.shortAddress;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final AccessPointType getAccessPointType() {
                return this.accessPointType;
            }

            public final List<String> component6() {
                return this.transportRequestIds;
            }

            /* JADX INFO: renamed from: component7, reason: from getter */
            public final boolean getHasAccessPointImage() {
                return this.hasAccessPointImage;
            }

            public final AccessPointInfo copy(String accessPointId, String placeId, String name, String shortAddress, AccessPointType accessPointType, List<String> transportRequestIds, boolean hasAccessPointImage) {
                Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
                Intrinsics.checkNotNullParameter(placeId, "placeId");
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(shortAddress, "shortAddress");
                Intrinsics.checkNotNullParameter(accessPointType, "accessPointType");
                Intrinsics.checkNotNullParameter(transportRequestIds, "transportRequestIds");
                return new AccessPointInfo(accessPointId, placeId, name, shortAddress, accessPointType, transportRequestIds, hasAccessPointImage);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof AccessPointInfo)) {
                    return false;
                }
                AccessPointInfo accessPointInfo = (AccessPointInfo) other;
                return Intrinsics.areEqual(this.accessPointId, accessPointInfo.accessPointId) && Intrinsics.areEqual(this.placeId, accessPointInfo.placeId) && Intrinsics.areEqual(this.name, accessPointInfo.name) && Intrinsics.areEqual(this.shortAddress, accessPointInfo.shortAddress) && this.accessPointType == accessPointInfo.accessPointType && Intrinsics.areEqual(this.transportRequestIds, accessPointInfo.transportRequestIds) && this.hasAccessPointImage == accessPointInfo.hasAccessPointImage;
            }

            public final String getAccessPointId() {
                return this.accessPointId;
            }

            public final AccessPointType getAccessPointType() {
                return this.accessPointType;
            }

            public final boolean getHasAccessPointImage() {
                return this.hasAccessPointImage;
            }

            public final String getName() {
                return this.name;
            }

            public final String getPlaceId() {
                return this.placeId;
            }

            public final String getShortAddress() {
                return this.shortAddress;
            }

            public final List<String> getTransportRequestIds() {
                return this.transportRequestIds;
            }

            public int hashCode() {
                return Boolean.hashCode(this.hasAccessPointImage) + B$$ExternalSyntheticOutline0.m((this.accessPointType.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.accessPointId.hashCode() * 31, 31, this.placeId), 31, this.name), 31, this.shortAddress)) * 31, 31, this.transportRequestIds);
            }

            public String toString() {
                String str = this.accessPointId;
                String str2 = this.placeId;
                String str3 = this.name;
                String str4 = this.shortAddress;
                AccessPointType accessPointType = this.accessPointType;
                List<String> list = this.transportRequestIds;
                boolean z2 = this.hasAccessPointImage;
                StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("AccessPointInfo(accessPointId=", str, ", placeId=", str2, ", name=");
                MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", shortAddress=", str4, ", accessPointType=");
                sbM.append(accessPointType);
                sbM.append(", transportRequestIds=");
                sbM.append(list);
                sbM.append(", hasAccessPointImage=");
                return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sbM, z2, CrashDetailKeys.CLOSED_PARENTHESIS);
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeString(this.accessPointId);
                dest.writeString(this.placeId);
                dest.writeString(this.name);
                dest.writeString(this.shortAddress);
                dest.writeString(this.accessPointType.name());
                dest.writeStringList(this.transportRequestIds);
                dest.writeInt(this.hasAccessPointImage ? 1 : 0);
            }
        }

        /* JADX INFO: compiled from: DetailedAccessLevel.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<AmazonAccessInfo> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final AmazonAccessInfo createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
                int i2 = parcel.readInt();
                ArrayList arrayList = new ArrayList(i2);
                int iM = 0;
                while (iM != i2) {
                    iM = EesSyncManager$$ExternalSyntheticLambda0.m(AccessPointInfo.CREATOR, parcel, arrayList, iM, 1);
                }
                return new AmazonAccessInfo(arrayListCreateStringArrayList, arrayList);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final AmazonAccessInfo[] newArray(int i2) {
                return new AmazonAccessInfo[i2];
            }
        }

        public AmazonAccessInfo(List<String> transportRequestIds, @Size(min = 1) List<AccessPointInfo> accessPoints) {
            Intrinsics.checkNotNullParameter(transportRequestIds, "transportRequestIds");
            Intrinsics.checkNotNullParameter(accessPoints, "accessPoints");
            this.transportRequestIds = transportRequestIds;
            this.accessPoints = accessPoints;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ AmazonAccessInfo copy$default(AmazonAccessInfo amazonAccessInfo, List list, List list2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = amazonAccessInfo.transportRequestIds;
            }
            if ((i2 & 2) != 0) {
                list2 = amazonAccessInfo.accessPoints;
            }
            return amazonAccessInfo.copy(list, list2);
        }

        public final List<String> component1() {
            return this.transportRequestIds;
        }

        public final List<AccessPointInfo> component2() {
            return this.accessPoints;
        }

        public final AmazonAccessInfo copy(List<String> transportRequestIds, @Size(min = 1) List<AccessPointInfo> accessPoints) {
            Intrinsics.checkNotNullParameter(transportRequestIds, "transportRequestIds");
            Intrinsics.checkNotNullParameter(accessPoints, "accessPoints");
            return new AmazonAccessInfo(transportRequestIds, accessPoints);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AmazonAccessInfo)) {
                return false;
            }
            AmazonAccessInfo amazonAccessInfo = (AmazonAccessInfo) other;
            return Intrinsics.areEqual(this.transportRequestIds, amazonAccessInfo.transportRequestIds) && Intrinsics.areEqual(this.accessPoints, amazonAccessInfo.accessPoints);
        }

        public final List<AccessPointInfo> getAccessPoints() {
            return this.accessPoints;
        }

        public final List<String> getTransportRequestIds() {
            return this.transportRequestIds;
        }

        public int hashCode() {
            return this.accessPoints.hashCode() + (this.transportRequestIds.hashCode() * 31);
        }

        public String toString() {
            return CascadingMenuPopup$$ExternalSyntheticOutline0.m("AmazonAccessInfo(transportRequestIds=", ", accessPoints=", CrashDetailKeys.CLOSED_PARENTHESIS, this.transportRequestIds, this.accessPoints);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeStringList(this.transportRequestIds);
            Iterator itM = EnforcementSummary$$ExternalSyntheticOutline0.m(this.accessPoints, dest);
            while (itM.hasNext()) {
                ((AccessPointInfo) itM.next()).writeToParcel(dest, flags);
            }
        }
    }

    /* JADX INFO: compiled from: DetailedAccessLevel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<DetailedAccessLevel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DetailedAccessLevel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new DetailedAccessLevel(parcel.readInt() != 0, parcel.readInt() == 0 ? null : AmazonAccessInfo.CREATOR.createFromParcel(parcel), parcel.createStringArrayList());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DetailedAccessLevel[] newArray(int i2) {
            return new DetailedAccessLevel[i2];
        }
    }

    public DetailedAccessLevel(boolean z2, AmazonAccessInfo amazonAccessInfo, List<String> preferredDeliveryReasonCodes) {
        Intrinsics.checkNotNullParameter(preferredDeliveryReasonCodes, "preferredDeliveryReasonCodes");
        this.accessCodesAvailable = z2;
        this.amazonAccessInfo = amazonAccessInfo;
        this.preferredDeliveryReasonCodes = preferredDeliveryReasonCodes;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final boolean getAccessCodesAvailable() {
        return this.accessCodesAvailable;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final AmazonAccessInfo getAmazonAccessInfo() {
        return this.amazonAccessInfo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DetailedAccessLevel copy$default(DetailedAccessLevel detailedAccessLevel, boolean z2, AmazonAccessInfo amazonAccessInfo, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = detailedAccessLevel.accessCodesAvailable;
        }
        if ((i2 & 2) != 0) {
            amazonAccessInfo = detailedAccessLevel.amazonAccessInfo;
        }
        if ((i2 & 4) != 0) {
            list = detailedAccessLevel.preferredDeliveryReasonCodes;
        }
        return detailedAccessLevel.copy(z2, amazonAccessInfo, list);
    }

    public final List<String> component3() {
        return this.preferredDeliveryReasonCodes;
    }

    public final DetailedAccessLevel copy(boolean accessCodesAvailable, AmazonAccessInfo amazonAccessInfo, List<String> preferredDeliveryReasonCodes) {
        Intrinsics.checkNotNullParameter(preferredDeliveryReasonCodes, "preferredDeliveryReasonCodes");
        return new DetailedAccessLevel(accessCodesAvailable, amazonAccessInfo, preferredDeliveryReasonCodes);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DetailedAccessLevel)) {
            return false;
        }
        DetailedAccessLevel detailedAccessLevel = (DetailedAccessLevel) other;
        return this.accessCodesAvailable == detailedAccessLevel.accessCodesAvailable && Intrinsics.areEqual(this.amazonAccessInfo, detailedAccessLevel.amazonAccessInfo) && Intrinsics.areEqual(this.preferredDeliveryReasonCodes, detailedAccessLevel.preferredDeliveryReasonCodes);
    }

    public final List<String> getPreferredDeliveryReasonCodes() {
        return this.preferredDeliveryReasonCodes;
    }

    public final boolean hasAccessCodes() {
        return this.accessCodesAvailable;
    }

    public final boolean hasAmazonAccess() {
        return this.amazonAccessInfo != null;
    }

    public final boolean hasNone() {
        return !this.accessCodesAvailable && this.amazonAccessInfo == null;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.accessCodesAvailable) * 31;
        AmazonAccessInfo amazonAccessInfo = this.amazonAccessInfo;
        return this.preferredDeliveryReasonCodes.hashCode() + ((iHashCode + (amazonAccessInfo == null ? 0 : amazonAccessInfo.hashCode())) * 31);
    }

    public final AmazonAccessInfo requireAmazonAccessInfo() {
        AmazonAccessInfo amazonAccessInfo = this.amazonAccessInfo;
        if (amazonAccessInfo != null) {
            return amazonAccessInfo;
        }
        throw new IllegalStateException("AmazonAccessInfo was null");
    }

    public String toString() {
        boolean z2 = this.accessCodesAvailable;
        AmazonAccessInfo amazonAccessInfo = this.amazonAccessInfo;
        List<String> list = this.preferredDeliveryReasonCodes;
        StringBuilder sb = new StringBuilder("DetailedAccessLevel(accessCodesAvailable=");
        sb.append(z2);
        sb.append(", amazonAccessInfo=");
        sb.append(amazonAccessInfo);
        sb.append(", preferredDeliveryReasonCodes=");
        return D$$ExternalSyntheticOutline0.m(sb, list, CrashDetailKeys.CLOSED_PARENTHESIS);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.accessCodesAvailable ? 1 : 0);
        AmazonAccessInfo amazonAccessInfo = this.amazonAccessInfo;
        if (amazonAccessInfo == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            amazonAccessInfo.writeToParcel(dest, flags);
        }
        dest.writeStringList(this.preferredDeliveryReasonCodes);
    }
}
