package com.amazon.rabbit.android.keyforbusiness.feedback.api.model;

import a.B$$ExternalSyntheticOutline0;
import a.J$$ExternalSyntheticOutline0;
import a.Z$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.camera.core.impl.AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0;
import com.amazon.keygatewayservice.constants.AccessPointType;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import com.amazon.rabbit.android.keyforbusiness.lockbox.common.HandleDeliveryExceptionTask;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.motivation.utils.QueryValidator;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SecureAccessFeedbackInput.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0016\u0017B'\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0012\u0010\u0010\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\rR\u0012\u0010\u0012\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\rR\u0012\u0010\u0014\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\r\u0082\u0001\u0001\u0018¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/feedback/api/model/SecureAccessFeedbackInput;", "Landroid/os/Parcelable;", HandleDeliveryExceptionTask.KEY_INGRESS_POINT, "Lcom/amazon/rabbit/android/keyforbusiness/feedback/api/model/IngressPoint;", "stopId", "", "substopsIds", "", "<init>", "(Lcom/amazon/rabbit/android/keyforbusiness/feedback/api/model/IngressPoint;Ljava/lang/String;Ljava/util/List;)V", "getIngressPoint", "()Lcom/amazon/rabbit/android/keyforbusiness/feedback/api/model/IngressPoint;", "getStopId", "()Ljava/lang/String;", "getSubstopsIds", "()Ljava/util/List;", "accessPointIdAttributeValue", "getAccessPointIdAttributeValue", "buildingIdAttributeValue", "getBuildingIdAttributeValue", "transportIdAttributeValue", "getTransportIdAttributeValue", "SingleAccessPoint", "AccessPointInfo", "Lcom/amazon/rabbit/android/keyforbusiness/feedback/api/model/SecureAccessFeedbackInput$SingleAccessPoint;", "RabbitSecureAccessFeedbackApi-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class SecureAccessFeedbackInput implements Parcelable {
    private final IngressPoint ingressPoint;
    private final String stopId;
    private final List<String> substopsIds;

    /* JADX INFO: compiled from: SecureAccessFeedbackInput.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B_\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\bHÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00030\nHÆ\u0003J\t\u0010#\u001a\u00020\fHÆ\u0003J\t\u0010$\u001a\u00020\fHÆ\u0003J\t\u0010%\u001a\u00020\fHÆ\u0003Ji\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\fHÆ\u0001J\u0006\u0010'\u001a\u00020(J\u0014\u0010)\u001a\u00020\f2\b\u0010*\u001a\u0004\u0018\u00010+HÖ\u0083\u0004J\n\u0010,\u001a\u00020(HÖ\u0081\u0004J\n\u0010-\u001a\u00020\u0003HÖ\u0081\u0004J\u0016\u0010.\u001a\u00020/2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u00020(R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\u000e\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u001b¨\u00063"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/feedback/api/model/SecureAccessFeedbackInput$AccessPointInfo;", "Landroid/os/Parcelable;", HandleDeliveryExceptionTask.KEY_ACCESS_POINT_ID, "", PlaceEnrichmentDaoImpl.COL_PLACE_ID, "name", "shortAddress", "accessPointType", "Lcom/amazon/keygatewayservice/constants/AccessPointType;", QueryValidator.TR_ID_PARAM, "", "hasAccessPointImage", "", "wasLastUnlockSuccessful", "isBlockedByBusinessHours", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/keygatewayservice/constants/AccessPointType;Ljava/util/List;ZZZ)V", "getAccessPointId", "()Ljava/lang/String;", "getPlaceId", "getName", "getShortAddress", "getAccessPointType", "()Lcom/amazon/keygatewayservice/constants/AccessPointType;", "getTransportRequestIds", "()Ljava/util/List;", "getHasAccessPointImage", "()Z", "getWasLastUnlockSuccessful", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "RabbitSecureAccessFeedbackApi-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class AccessPointInfo implements Parcelable {
        public static final Parcelable.Creator<AccessPointInfo> CREATOR = new Creator();
        private final String accessPointId;
        private final AccessPointType accessPointType;
        private final boolean hasAccessPointImage;
        private final boolean isBlockedByBusinessHours;
        private final String name;
        private final String placeId;
        private final String shortAddress;
        private final List<String> transportRequestIds;
        private final boolean wasLastUnlockSuccessful;

        /* JADX INFO: compiled from: SecureAccessFeedbackInput.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<AccessPointInfo> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final AccessPointInfo createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                String string = parcel.readString();
                String string2 = parcel.readString();
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                AccessPointType accessPointTypeValueOf = AccessPointType.valueOf(parcel.readString());
                ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
                boolean z2 = false;
                boolean z3 = true;
                if (parcel.readInt() != 0) {
                    z2 = true;
                }
                if (parcel.readInt() == 0) {
                    z3 = z2;
                }
                return new AccessPointInfo(string, string2, string3, string4, accessPointTypeValueOf, arrayListCreateStringArrayList, z2, z3, parcel.readInt() != 0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final AccessPointInfo[] newArray(int i2) {
                return new AccessPointInfo[i2];
            }
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public AccessPointInfo(String accessPointId, String placeId, AccessPointType accessPointType, List<String> transportRequestIds, boolean z2) {
            this(accessPointId, placeId, null, null, accessPointType, transportRequestIds, false, z2, false, 332, null);
            Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
            Intrinsics.checkNotNullParameter(placeId, "placeId");
            Intrinsics.checkNotNullParameter(accessPointType, "accessPointType");
            Intrinsics.checkNotNullParameter(transportRequestIds, "transportRequestIds");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public AccessPointInfo(String accessPointId, String placeId, String name, AccessPointType accessPointType, List<String> transportRequestIds, boolean z2) {
            this(accessPointId, placeId, name, null, accessPointType, transportRequestIds, false, z2, false, 328, null);
            Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
            Intrinsics.checkNotNullParameter(placeId, "placeId");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(accessPointType, "accessPointType");
            Intrinsics.checkNotNullParameter(transportRequestIds, "transportRequestIds");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public AccessPointInfo(String accessPointId, String placeId, String name, String shortAddress, AccessPointType accessPointType, List<String> transportRequestIds, boolean z2) {
            this(accessPointId, placeId, name, shortAddress, accessPointType, transportRequestIds, false, z2, false, 320, null);
            Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
            Intrinsics.checkNotNullParameter(placeId, "placeId");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(shortAddress, "shortAddress");
            Intrinsics.checkNotNullParameter(accessPointType, "accessPointType");
            Intrinsics.checkNotNullParameter(transportRequestIds, "transportRequestIds");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public AccessPointInfo(String accessPointId, String placeId, String name, String shortAddress, AccessPointType accessPointType, List<String> transportRequestIds, boolean z2, boolean z3) {
            this(accessPointId, placeId, name, shortAddress, accessPointType, transportRequestIds, z2, z3, false, 256, null);
            Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
            Intrinsics.checkNotNullParameter(placeId, "placeId");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(shortAddress, "shortAddress");
            Intrinsics.checkNotNullParameter(accessPointType, "accessPointType");
            Intrinsics.checkNotNullParameter(transportRequestIds, "transportRequestIds");
        }

        public AccessPointInfo(String accessPointId, String placeId, String name, String shortAddress, AccessPointType accessPointType, List<String> transportRequestIds, boolean z2, boolean z3, boolean z4) {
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
            this.wasLastUnlockSuccessful = z3;
            this.isBlockedByBusinessHours = z4;
        }

        public /* synthetic */ AccessPointInfo(String str, String str2, String str3, String str4, AccessPointType accessPointType, List list, boolean z2, boolean z3, boolean z4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, accessPointType, list, (i2 & 64) != 0 ? false : z2, z3, (i2 & 256) != 0 ? false : z4);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ AccessPointInfo copy$default(AccessPointInfo accessPointInfo, String str, String str2, String str3, String str4, AccessPointType accessPointType, List list, boolean z2, boolean z3, boolean z4, int i2, Object obj) {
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
            if ((i2 & 128) != 0) {
                z3 = accessPointInfo.wasLastUnlockSuccessful;
            }
            if ((i2 & 256) != 0) {
                z4 = accessPointInfo.isBlockedByBusinessHours;
            }
            boolean z5 = z3;
            boolean z6 = z4;
            List list2 = list;
            boolean z7 = z2;
            AccessPointType accessPointType2 = accessPointType;
            String str5 = str3;
            return accessPointInfo.copy(str, str2, str5, str4, accessPointType2, list2, z7, z5, z6);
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

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final boolean getWasLastUnlockSuccessful() {
            return this.wasLastUnlockSuccessful;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final boolean getIsBlockedByBusinessHours() {
            return this.isBlockedByBusinessHours;
        }

        public final AccessPointInfo copy(String accessPointId, String placeId, String name, String shortAddress, AccessPointType accessPointType, List<String> transportRequestIds, boolean hasAccessPointImage, boolean wasLastUnlockSuccessful, boolean isBlockedByBusinessHours) {
            Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
            Intrinsics.checkNotNullParameter(placeId, "placeId");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(shortAddress, "shortAddress");
            Intrinsics.checkNotNullParameter(accessPointType, "accessPointType");
            Intrinsics.checkNotNullParameter(transportRequestIds, "transportRequestIds");
            return new AccessPointInfo(accessPointId, placeId, name, shortAddress, accessPointType, transportRequestIds, hasAccessPointImage, wasLastUnlockSuccessful, isBlockedByBusinessHours);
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
            return Intrinsics.areEqual(this.accessPointId, accessPointInfo.accessPointId) && Intrinsics.areEqual(this.placeId, accessPointInfo.placeId) && Intrinsics.areEqual(this.name, accessPointInfo.name) && Intrinsics.areEqual(this.shortAddress, accessPointInfo.shortAddress) && this.accessPointType == accessPointInfo.accessPointType && Intrinsics.areEqual(this.transportRequestIds, accessPointInfo.transportRequestIds) && this.hasAccessPointImage == accessPointInfo.hasAccessPointImage && this.wasLastUnlockSuccessful == accessPointInfo.wasLastUnlockSuccessful && this.isBlockedByBusinessHours == accessPointInfo.isBlockedByBusinessHours;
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

        public final boolean getWasLastUnlockSuccessful() {
            return this.wasLastUnlockSuccessful;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isBlockedByBusinessHours) + J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(B$$ExternalSyntheticOutline0.m((this.accessPointType.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.accessPointId.hashCode() * 31, 31, this.placeId), 31, this.name), 31, this.shortAddress)) * 31, 31, this.transportRequestIds), 31, this.hasAccessPointImage), 31, this.wasLastUnlockSuccessful);
        }

        public final boolean isBlockedByBusinessHours() {
            return this.isBlockedByBusinessHours;
        }

        public String toString() {
            String str = this.accessPointId;
            String str2 = this.placeId;
            String str3 = this.name;
            String str4 = this.shortAddress;
            AccessPointType accessPointType = this.accessPointType;
            List<String> list = this.transportRequestIds;
            boolean z2 = this.hasAccessPointImage;
            boolean z3 = this.wasLastUnlockSuccessful;
            boolean z4 = this.isBlockedByBusinessHours;
            StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("AccessPointInfo(accessPointId=", str, ", placeId=", str2, ", name=");
            MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", shortAddress=", str4, ", accessPointType=");
            sbM.append(accessPointType);
            sbM.append(", transportRequestIds=");
            sbM.append(list);
            sbM.append(", hasAccessPointImage=");
            AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(sbM, z2, ", wasLastUnlockSuccessful=", z3, ", isBlockedByBusinessHours=");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sbM, z4, CrashDetailKeys.CLOSED_PARENTHESIS);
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
            dest.writeInt(this.wasLastUnlockSuccessful ? 1 : 0);
            dest.writeInt(this.isBlockedByBusinessHours ? 1 : 0);
        }
    }

    /* JADX INFO: compiled from: SecureAccessFeedbackInput.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u001a\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00070\tHÆ\u0003J7\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\tHÆ\u0001J\u0006\u0010#\u001a\u00020$J\u0014\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0083\u0004J\n\u0010)\u001a\u00020$HÖ\u0081\u0004J\n\u0010*\u001a\u00020\u0007HÖ\u0081\u0004J\u0016\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020$R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0007X\u0096\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0011R\u001a\u0010\u0018\u001a\u00020\u0007X\u0096\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u0011R\u001a\u0010\u001b\u001a\u00020\u0007X\u0096\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001d\u0010\u0011¨\u00060"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/feedback/api/model/SecureAccessFeedbackInput$SingleAccessPoint;", "Lcom/amazon/rabbit/android/keyforbusiness/feedback/api/model/SecureAccessFeedbackInput;", HandleDeliveryExceptionTask.KEY_INGRESS_POINT, "Lcom/amazon/rabbit/android/keyforbusiness/feedback/api/model/IngressPoint;", "accessPointInfo", "Lcom/amazon/rabbit/android/keyforbusiness/feedback/api/model/SecureAccessFeedbackInput$AccessPointInfo;", "stopId", "", "substopsIds", "", "<init>", "(Lcom/amazon/rabbit/android/keyforbusiness/feedback/api/model/IngressPoint;Lcom/amazon/rabbit/android/keyforbusiness/feedback/api/model/SecureAccessFeedbackInput$AccessPointInfo;Ljava/lang/String;Ljava/util/List;)V", "getIngressPoint", "()Lcom/amazon/rabbit/android/keyforbusiness/feedback/api/model/IngressPoint;", "getAccessPointInfo", "()Lcom/amazon/rabbit/android/keyforbusiness/feedback/api/model/SecureAccessFeedbackInput$AccessPointInfo;", "getStopId", "()Ljava/lang/String;", "getSubstopsIds", "()Ljava/util/List;", "accessPointIdAttributeValue", "getAccessPointIdAttributeValue$annotations", "()V", "getAccessPointIdAttributeValue", "buildingIdAttributeValue", "getBuildingIdAttributeValue$annotations", "getBuildingIdAttributeValue", "transportIdAttributeValue", "getTransportIdAttributeValue$annotations", "getTransportIdAttributeValue", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "RabbitSecureAccessFeedbackApi-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SingleAccessPoint extends SecureAccessFeedbackInput {
        public static final Parcelable.Creator<SingleAccessPoint> CREATOR = new Creator();
        private final String accessPointIdAttributeValue;
        private final AccessPointInfo accessPointInfo;
        private final String buildingIdAttributeValue;
        private final IngressPoint ingressPoint;
        private final String stopId;
        private final List<String> substopsIds;
        private final String transportIdAttributeValue;

        /* JADX INFO: compiled from: SecureAccessFeedbackInput.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<SingleAccessPoint> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final SingleAccessPoint createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new SingleAccessPoint(IngressPoint.valueOf(parcel.readString()), AccessPointInfo.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.createStringArrayList());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final SingleAccessPoint[] newArray(int i2) {
                return new SingleAccessPoint[i2];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SingleAccessPoint(IngressPoint ingressPoint, AccessPointInfo accessPointInfo, String stopId, List<String> substopsIds) {
            super(ingressPoint, stopId, substopsIds, null);
            Intrinsics.checkNotNullParameter(ingressPoint, "ingressPoint");
            Intrinsics.checkNotNullParameter(accessPointInfo, "accessPointInfo");
            Intrinsics.checkNotNullParameter(stopId, "stopId");
            Intrinsics.checkNotNullParameter(substopsIds, "substopsIds");
            this.ingressPoint = ingressPoint;
            this.accessPointInfo = accessPointInfo;
            this.stopId = stopId;
            this.substopsIds = substopsIds;
            this.accessPointIdAttributeValue = accessPointInfo.getAccessPointId();
            this.buildingIdAttributeValue = accessPointInfo.getPlaceId();
            this.transportIdAttributeValue = CollectionsKt___CollectionsKt.joinToString$default(accessPointInfo.getTransportRequestIds(), ",", null, null, 0, null, null, 62, null);
        }

        public /* synthetic */ SingleAccessPoint(IngressPoint ingressPoint, AccessPointInfo accessPointInfo, String str, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(ingressPoint, accessPointInfo, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SingleAccessPoint copy$default(SingleAccessPoint singleAccessPoint, IngressPoint ingressPoint, AccessPointInfo accessPointInfo, String str, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                ingressPoint = singleAccessPoint.ingressPoint;
            }
            if ((i2 & 2) != 0) {
                accessPointInfo = singleAccessPoint.accessPointInfo;
            }
            if ((i2 & 4) != 0) {
                str = singleAccessPoint.stopId;
            }
            if ((i2 & 8) != 0) {
                list = singleAccessPoint.substopsIds;
            }
            return singleAccessPoint.copy(ingressPoint, accessPointInfo, str, list);
        }

        public static /* synthetic */ void getAccessPointIdAttributeValue$annotations() {
        }

        public static /* synthetic */ void getBuildingIdAttributeValue$annotations() {
        }

        public static /* synthetic */ void getTransportIdAttributeValue$annotations() {
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final IngressPoint getIngressPoint() {
            return this.ingressPoint;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final AccessPointInfo getAccessPointInfo() {
            return this.accessPointInfo;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getStopId() {
            return this.stopId;
        }

        public final List<String> component4() {
            return this.substopsIds;
        }

        public final SingleAccessPoint copy(IngressPoint ingressPoint, AccessPointInfo accessPointInfo, String stopId, List<String> substopsIds) {
            Intrinsics.checkNotNullParameter(ingressPoint, "ingressPoint");
            Intrinsics.checkNotNullParameter(accessPointInfo, "accessPointInfo");
            Intrinsics.checkNotNullParameter(stopId, "stopId");
            Intrinsics.checkNotNullParameter(substopsIds, "substopsIds");
            return new SingleAccessPoint(ingressPoint, accessPointInfo, stopId, substopsIds);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SingleAccessPoint)) {
                return false;
            }
            SingleAccessPoint singleAccessPoint = (SingleAccessPoint) other;
            return this.ingressPoint == singleAccessPoint.ingressPoint && Intrinsics.areEqual(this.accessPointInfo, singleAccessPoint.accessPointInfo) && Intrinsics.areEqual(this.stopId, singleAccessPoint.stopId) && Intrinsics.areEqual(this.substopsIds, singleAccessPoint.substopsIds);
        }

        @Override // com.amazon.rabbit.android.keyforbusiness.feedback.api.model.SecureAccessFeedbackInput
        public String getAccessPointIdAttributeValue() {
            return this.accessPointIdAttributeValue;
        }

        public final AccessPointInfo getAccessPointInfo() {
            return this.accessPointInfo;
        }

        @Override // com.amazon.rabbit.android.keyforbusiness.feedback.api.model.SecureAccessFeedbackInput
        public String getBuildingIdAttributeValue() {
            return this.buildingIdAttributeValue;
        }

        @Override // com.amazon.rabbit.android.keyforbusiness.feedback.api.model.SecureAccessFeedbackInput
        public IngressPoint getIngressPoint() {
            return this.ingressPoint;
        }

        @Override // com.amazon.rabbit.android.keyforbusiness.feedback.api.model.SecureAccessFeedbackInput
        public String getStopId() {
            return this.stopId;
        }

        @Override // com.amazon.rabbit.android.keyforbusiness.feedback.api.model.SecureAccessFeedbackInput
        public List<String> getSubstopsIds() {
            return this.substopsIds;
        }

        @Override // com.amazon.rabbit.android.keyforbusiness.feedback.api.model.SecureAccessFeedbackInput
        public String getTransportIdAttributeValue() {
            return this.transportIdAttributeValue;
        }

        public int hashCode() {
            return this.substopsIds.hashCode() + c$$ExternalSyntheticOutline0.m((this.accessPointInfo.hashCode() + (this.ingressPoint.hashCode() * 31)) * 31, 31, this.stopId);
        }

        public String toString() {
            IngressPoint ingressPoint = this.ingressPoint;
            AccessPointInfo accessPointInfo = this.accessPointInfo;
            String str = this.stopId;
            List<String> list = this.substopsIds;
            StringBuilder sb = new StringBuilder("SingleAccessPoint(ingressPoint=");
            sb.append(ingressPoint);
            sb.append(", accessPointInfo=");
            sb.append(accessPointInfo);
            sb.append(", stopId=");
            return Z$$ExternalSyntheticOutline0.m(str, ", substopsIds=", CrashDetailKeys.CLOSED_PARENTHESIS, sb, list);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.ingressPoint.name());
            this.accessPointInfo.writeToParcel(dest, flags);
            dest.writeString(this.stopId);
            dest.writeStringList(this.substopsIds);
        }
    }

    private SecureAccessFeedbackInput(IngressPoint ingressPoint, String str, List<String> list) {
        this.ingressPoint = ingressPoint;
        this.stopId = str;
        this.substopsIds = list;
    }

    public /* synthetic */ SecureAccessFeedbackInput(IngressPoint ingressPoint, String str, List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(ingressPoint, str, list);
    }

    public abstract String getAccessPointIdAttributeValue();

    public abstract String getBuildingIdAttributeValue();

    public IngressPoint getIngressPoint() {
        return this.ingressPoint;
    }

    public String getStopId() {
        return this.stopId;
    }

    public List<String> getSubstopsIds() {
        return this.substopsIds;
    }

    public abstract String getTransportIdAttributeValue();
}
