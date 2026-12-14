package com.amazon.rabbit.android.accessinformation.api.toastalert;

import a.B$$ExternalSyntheticOutline0;
import a.V$$ExternalSyntheticOutline0;
import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.rabbit.android.keyforbusiness.lockbox.common.HandleDeliveryExceptionTask;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbitjj.locationProvider.LocationFusionMetricConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SecureAccessToastAlertContract.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0006\u0010\u0014\u001a\u00020\u0015J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004J\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006!"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/toastalert/SecureAccessToastAlertContract;", "Landroid/os/Parcelable;", "stopId", "", LocationFusionMetricConstants.KEY_SUBSTOP_IDS, "", HandleDeliveryExceptionTask.KEY_INGRESS_POINT, "Lcom/amazon/rabbit/android/accessinformation/api/toastalert/SecureAccessToastAlertIngressPoint;", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/amazon/rabbit/android/accessinformation/api/toastalert/SecureAccessToastAlertIngressPoint;)V", "getStopId", "()Ljava/lang/String;", "getSubstopIds", "()Ljava/util/List;", "getIngressPoint", "()Lcom/amazon/rabbit/android/accessinformation/api/toastalert/SecureAccessToastAlertIngressPoint;", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SecureAccessToastAlertContract implements Parcelable {
    public static final Parcelable.Creator<SecureAccessToastAlertContract> CREATOR = new Creator();
    private final SecureAccessToastAlertIngressPoint ingressPoint;
    private final String stopId;
    private final List<String> substopIds;

    /* JADX INFO: compiled from: SecureAccessToastAlertContract.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<SecureAccessToastAlertContract> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SecureAccessToastAlertContract createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new SecureAccessToastAlertContract(parcel.readString(), parcel.createStringArrayList(), SecureAccessToastAlertIngressPoint.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SecureAccessToastAlertContract[] newArray(int i2) {
            return new SecureAccessToastAlertContract[i2];
        }
    }

    public SecureAccessToastAlertContract(String stopId, List<String> substopIds, SecureAccessToastAlertIngressPoint ingressPoint) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(substopIds, "substopIds");
        Intrinsics.checkNotNullParameter(ingressPoint, "ingressPoint");
        this.stopId = stopId;
        this.substopIds = substopIds;
        this.ingressPoint = ingressPoint;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SecureAccessToastAlertContract copy$default(SecureAccessToastAlertContract secureAccessToastAlertContract, String str, List list, SecureAccessToastAlertIngressPoint secureAccessToastAlertIngressPoint, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = secureAccessToastAlertContract.stopId;
        }
        if ((i2 & 2) != 0) {
            list = secureAccessToastAlertContract.substopIds;
        }
        if ((i2 & 4) != 0) {
            secureAccessToastAlertIngressPoint = secureAccessToastAlertContract.ingressPoint;
        }
        return secureAccessToastAlertContract.copy(str, list, secureAccessToastAlertIngressPoint);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStopId() {
        return this.stopId;
    }

    public final List<String> component2() {
        return this.substopIds;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final SecureAccessToastAlertIngressPoint getIngressPoint() {
        return this.ingressPoint;
    }

    public final SecureAccessToastAlertContract copy(String stopId, List<String> substopIds, SecureAccessToastAlertIngressPoint ingressPoint) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(substopIds, "substopIds");
        Intrinsics.checkNotNullParameter(ingressPoint, "ingressPoint");
        return new SecureAccessToastAlertContract(stopId, substopIds, ingressPoint);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SecureAccessToastAlertContract)) {
            return false;
        }
        SecureAccessToastAlertContract secureAccessToastAlertContract = (SecureAccessToastAlertContract) other;
        return Intrinsics.areEqual(this.stopId, secureAccessToastAlertContract.stopId) && Intrinsics.areEqual(this.substopIds, secureAccessToastAlertContract.substopIds) && this.ingressPoint == secureAccessToastAlertContract.ingressPoint;
    }

    public final SecureAccessToastAlertIngressPoint getIngressPoint() {
        return this.ingressPoint;
    }

    public final String getStopId() {
        return this.stopId;
    }

    public final List<String> getSubstopIds() {
        return this.substopIds;
    }

    public int hashCode() {
        return this.ingressPoint.hashCode() + B$$ExternalSyntheticOutline0.m(this.stopId.hashCode() * 31, 31, this.substopIds);
    }

    public String toString() {
        String str = this.stopId;
        List<String> list = this.substopIds;
        SecureAccessToastAlertIngressPoint secureAccessToastAlertIngressPoint = this.ingressPoint;
        StringBuilder sbM = V$$ExternalSyntheticOutline0.m("SecureAccessToastAlertContract(stopId=", str, ", substopIds=", ", ingressPoint=", list);
        sbM.append(secureAccessToastAlertIngressPoint);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.stopId);
        dest.writeStringList(this.substopIds);
        this.ingressPoint.writeToParcel(dest, flags);
    }
}
