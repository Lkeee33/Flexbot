package com.amazon.rabbit.android.robot.trackrobotmission;

import a.B$$ExternalSyntheticOutline0;
import a.D$$ExternalSyntheticOutline1;
import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.ui.graphics.LinearGradient$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.LaunchSecureDeliveryWorkflowStateMachineActivity;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TrackRobotMissionContract.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u001e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000e\u0010\u0016\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0017J\u000e\u0010\u0018\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0019J\u000e\u0010\u001a\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u001bJ\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÀ\u0003¢\u0006\u0002\b\u001dJ\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÀ\u0003¢\u0006\u0002\b\u001fJ\u000e\u0010 \u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b!J\u000e\u0010\"\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b#J[\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0006\u0010%\u001a\u00020&J\u0014\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0083\u0004J\n\u0010+\u001a\u00020&HÖ\u0081\u0004J\n\u0010,\u001a\u00020\u0003HÖ\u0081\u0004J\u0016\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020&R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0014\u0010\t\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0014\u0010\n\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u00062"}, d2 = {"Lcom/amazon/rabbit/android/robot/trackrobotmission/TrackRobotMissionContract;", "Landroid/os/Parcelable;", "stopId", "", "substopId", "addressId", LaunchSecureDeliveryWorkflowStateMachineActivity.TR_IDS_EXTRA, "", ExecutionEventDaoConstants.COLUMN_RELEVANT_SCANNABLE_IDS, "addressLine", "addressName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getStopId$RabbitRobotDelivery_Kotlin_release", "()Ljava/lang/String;", "getSubstopId$RabbitRobotDelivery_Kotlin_release", "getAddressId$RabbitRobotDelivery_Kotlin_release", "getTrIds$RabbitRobotDelivery_Kotlin_release", "()Ljava/util/List;", "getScannableIds$RabbitRobotDelivery_Kotlin_release", "getAddressLine$RabbitRobotDelivery_Kotlin_release", "getAddressName$RabbitRobotDelivery_Kotlin_release", "component1", "component1$RabbitRobotDelivery_Kotlin_release", "component2", "component2$RabbitRobotDelivery_Kotlin_release", "component3", "component3$RabbitRobotDelivery_Kotlin_release", "component4", "component4$RabbitRobotDelivery_Kotlin_release", "component5", "component5$RabbitRobotDelivery_Kotlin_release", "component6", "component6$RabbitRobotDelivery_Kotlin_release", "component7", "component7$RabbitRobotDelivery_Kotlin_release", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "RabbitRobotDelivery-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TrackRobotMissionContract implements Parcelable {
    public static final Parcelable.Creator<TrackRobotMissionContract> CREATOR = new Creator();
    private final String addressId;
    private final String addressLine;
    private final String addressName;
    private final List<String> scannableIds;
    private final String stopId;
    private final String substopId;
    private final List<String> trIds;

    /* JADX INFO: compiled from: TrackRobotMissionContract.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<TrackRobotMissionContract> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TrackRobotMissionContract createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new TrackRobotMissionContract(parcel.readString(), parcel.readString(), parcel.readString(), parcel.createStringArrayList(), parcel.createStringArrayList(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TrackRobotMissionContract[] newArray(int i2) {
            return new TrackRobotMissionContract[i2];
        }
    }

    public TrackRobotMissionContract(String stopId, String substopId, String addressId, List<String> trIds, List<String> scannableIds, String addressLine, String addressName) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(substopId, "substopId");
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(trIds, "trIds");
        Intrinsics.checkNotNullParameter(scannableIds, "scannableIds");
        Intrinsics.checkNotNullParameter(addressLine, "addressLine");
        Intrinsics.checkNotNullParameter(addressName, "addressName");
        this.stopId = stopId;
        this.substopId = substopId;
        this.addressId = addressId;
        this.trIds = trIds;
        this.scannableIds = scannableIds;
        this.addressLine = addressLine;
        this.addressName = addressName;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TrackRobotMissionContract copy$default(TrackRobotMissionContract trackRobotMissionContract, String str, String str2, String str3, List list, List list2, String str4, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = trackRobotMissionContract.stopId;
        }
        if ((i2 & 2) != 0) {
            str2 = trackRobotMissionContract.substopId;
        }
        if ((i2 & 4) != 0) {
            str3 = trackRobotMissionContract.addressId;
        }
        if ((i2 & 8) != 0) {
            list = trackRobotMissionContract.trIds;
        }
        if ((i2 & 16) != 0) {
            list2 = trackRobotMissionContract.scannableIds;
        }
        if ((i2 & 32) != 0) {
            str4 = trackRobotMissionContract.addressLine;
        }
        if ((i2 & 64) != 0) {
            str5 = trackRobotMissionContract.addressName;
        }
        String str6 = str4;
        String str7 = str5;
        List list3 = list2;
        String str8 = str3;
        return trackRobotMissionContract.copy(str, str2, str8, list, list3, str6, str7);
    }

    /* JADX INFO: renamed from: component1$RabbitRobotDelivery_Kotlin_release, reason: from getter */
    public final String getStopId() {
        return this.stopId;
    }

    /* JADX INFO: renamed from: component2$RabbitRobotDelivery_Kotlin_release, reason: from getter */
    public final String getSubstopId() {
        return this.substopId;
    }

    /* JADX INFO: renamed from: component3$RabbitRobotDelivery_Kotlin_release, reason: from getter */
    public final String getAddressId() {
        return this.addressId;
    }

    public final List<String> component4$RabbitRobotDelivery_Kotlin_release() {
        return this.trIds;
    }

    public final List<String> component5$RabbitRobotDelivery_Kotlin_release() {
        return this.scannableIds;
    }

    /* JADX INFO: renamed from: component6$RabbitRobotDelivery_Kotlin_release, reason: from getter */
    public final String getAddressLine() {
        return this.addressLine;
    }

    /* JADX INFO: renamed from: component7$RabbitRobotDelivery_Kotlin_release, reason: from getter */
    public final String getAddressName() {
        return this.addressName;
    }

    public final TrackRobotMissionContract copy(String stopId, String substopId, String addressId, List<String> trIds, List<String> scannableIds, String addressLine, String addressName) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(substopId, "substopId");
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(trIds, "trIds");
        Intrinsics.checkNotNullParameter(scannableIds, "scannableIds");
        Intrinsics.checkNotNullParameter(addressLine, "addressLine");
        Intrinsics.checkNotNullParameter(addressName, "addressName");
        return new TrackRobotMissionContract(stopId, substopId, addressId, trIds, scannableIds, addressLine, addressName);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TrackRobotMissionContract)) {
            return false;
        }
        TrackRobotMissionContract trackRobotMissionContract = (TrackRobotMissionContract) other;
        return Intrinsics.areEqual(this.stopId, trackRobotMissionContract.stopId) && Intrinsics.areEqual(this.substopId, trackRobotMissionContract.substopId) && Intrinsics.areEqual(this.addressId, trackRobotMissionContract.addressId) && Intrinsics.areEqual(this.trIds, trackRobotMissionContract.trIds) && Intrinsics.areEqual(this.scannableIds, trackRobotMissionContract.scannableIds) && Intrinsics.areEqual(this.addressLine, trackRobotMissionContract.addressLine) && Intrinsics.areEqual(this.addressName, trackRobotMissionContract.addressName);
    }

    public final String getAddressId$RabbitRobotDelivery_Kotlin_release() {
        return this.addressId;
    }

    public final String getAddressLine$RabbitRobotDelivery_Kotlin_release() {
        return this.addressLine;
    }

    public final String getAddressName$RabbitRobotDelivery_Kotlin_release() {
        return this.addressName;
    }

    public final List<String> getScannableIds$RabbitRobotDelivery_Kotlin_release() {
        return this.scannableIds;
    }

    public final String getStopId$RabbitRobotDelivery_Kotlin_release() {
        return this.stopId;
    }

    public final String getSubstopId$RabbitRobotDelivery_Kotlin_release() {
        return this.substopId;
    }

    public final List<String> getTrIds$RabbitRobotDelivery_Kotlin_release() {
        return this.trIds;
    }

    public int hashCode() {
        return this.addressName.hashCode() + c$$ExternalSyntheticOutline0.m(B$$ExternalSyntheticOutline0.m(B$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.stopId.hashCode() * 31, 31, this.substopId), 31, this.addressId), 31, this.trIds), 31, this.scannableIds), 31, this.addressLine);
    }

    public String toString() {
        String str = this.stopId;
        String str2 = this.substopId;
        String str3 = this.addressId;
        List<String> list = this.trIds;
        List<String> list2 = this.scannableIds;
        String str4 = this.addressLine;
        String str5 = this.addressName;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("TrackRobotMissionContract(stopId=", str, ", substopId=", str2, ", addressId=");
        D$$ExternalSyntheticOutline1.m(str3, ", trIds=", ", scannableIds=", sbM, list);
        LinearGradient$$ExternalSyntheticOutline0.m(", addressLine=", str4, ", addressName=", sbM, list2);
        return G$$ExternalSyntheticOutline0.m(sbM, str5, CrashDetailKeys.CLOSED_PARENTHESIS);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.stopId);
        dest.writeString(this.substopId);
        dest.writeString(this.addressId);
        dest.writeStringList(this.trIds);
        dest.writeStringList(this.scannableIds);
        dest.writeString(this.addressLine);
        dest.writeString(this.addressName);
    }
}
