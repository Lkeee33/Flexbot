package com.amazon.rabbit.android.presentation.itemverification.model;

import a.J$$ExternalSyntheticOutline0;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.AppLaunchChecker$$ExternalSyntheticOutline0;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import com.amazon.rabbit.android.business.itemverification.VerificationFailureMetadata;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.itinerarycontract.tr.TransportObjectReason;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VerificationFailureSummaryData.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0087\b\u0018\u0000 ,2\u00020\u0001:\u0001,B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bB\u0011\b\u0016\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\n\u0010\u000eJ\u0018\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020 H\u0016J\b\u0010!\u001a\u00020 H\u0016J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0007HÆ\u0003J\t\u0010%\u001a\u00020\tHÆ\u0003J1\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0014\u0010'\u001a\u00020\u00052\b\u0010(\u001a\u0004\u0018\u00010)HÖ\u0083\u0004J\n\u0010*\u001a\u00020 HÖ\u0081\u0004J\n\u0010+\u001a\u00020\u0003HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006-"}, d2 = {"Lcom/amazon/rabbit/android/presentation/itemverification/model/VerificationFailureSummaryData;", "Landroid/os/Parcelable;", "stopId", "", "showSwipeToContinue", "", "transportObjectReason", "Lcom/amazon/rabbit/itinerarycontract/tr/TransportObjectReason;", "metadataType", "Lcom/amazon/rabbit/android/business/itemverification/VerificationFailureMetadata$MetadataType;", "<init>", "(Ljava/lang/String;ZLcom/amazon/rabbit/itinerarycontract/tr/TransportObjectReason;Lcom/amazon/rabbit/android/business/itemverification/VerificationFailureMetadata$MetadataType;)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getStopId", "()Ljava/lang/String;", "setStopId", "(Ljava/lang/String;)V", "getShowSwipeToContinue", "()Z", "setShowSwipeToContinue", "(Z)V", "getTransportObjectReason", "()Lcom/amazon/rabbit/itinerarycontract/tr/TransportObjectReason;", "setTransportObjectReason", "(Lcom/amazon/rabbit/itinerarycontract/tr/TransportObjectReason;)V", "getMetadataType", "()Lcom/amazon/rabbit/android/business/itemverification/VerificationFailureMetadata$MetadataType;", "writeToParcel", "", "flags", "", "describeContents", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "toString", "CREATOR", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VerificationFailureSummaryData implements Parcelable {
    private final VerificationFailureMetadata.MetadataType metadataType;
    private boolean showSwipeToContinue;
    private String stopId;
    private TransportObjectReason transportObjectReason;

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.amazon.rabbit.android.presentation.itemverification.model.VerificationFailureSummaryData$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: VerificationFailureSummaryData.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/presentation/itemverification/model/VerificationFailureSummaryData$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/amazon/rabbit/android/presentation/itemverification/model/VerificationFailureSummaryData;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", MetricsConfigurationConstants.SIZE_KEY, "", "(I)[Lcom/amazon/rabbit/android/presentation/itemverification/model/VerificationFailureSummaryData;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<VerificationFailureSummaryData> {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public VerificationFailureSummaryData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new VerificationFailureSummaryData(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public VerificationFailureSummaryData[] newArray(int size) {
            return new VerificationFailureSummaryData[size];
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public VerificationFailureSummaryData(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String string = parcel.readString();
        string = string == null ? "" : string;
        boolean z2 = parcel.readByte() != 0;
        String string2 = parcel.readString();
        this(string, z2, TransportObjectReason.valueOf(string2 == null ? TransportObjectReason.UNKNOWN.toString() : string2), VerificationFailureMetadata.MetadataType.INSTANCE.fromOrdinal(parcel.readInt()));
    }

    public VerificationFailureSummaryData(String stopId, boolean z2, TransportObjectReason transportObjectReason, VerificationFailureMetadata.MetadataType metadataType) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(transportObjectReason, "transportObjectReason");
        Intrinsics.checkNotNullParameter(metadataType, "metadataType");
        this.stopId = stopId;
        this.showSwipeToContinue = z2;
        this.transportObjectReason = transportObjectReason;
        this.metadataType = metadataType;
    }

    public static /* synthetic */ VerificationFailureSummaryData copy$default(VerificationFailureSummaryData verificationFailureSummaryData, String str, boolean z2, TransportObjectReason transportObjectReason, VerificationFailureMetadata.MetadataType metadataType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = verificationFailureSummaryData.stopId;
        }
        if ((i2 & 2) != 0) {
            z2 = verificationFailureSummaryData.showSwipeToContinue;
        }
        if ((i2 & 4) != 0) {
            transportObjectReason = verificationFailureSummaryData.transportObjectReason;
        }
        if ((i2 & 8) != 0) {
            metadataType = verificationFailureSummaryData.metadataType;
        }
        return verificationFailureSummaryData.copy(str, z2, transportObjectReason, metadataType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStopId() {
        return this.stopId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getShowSwipeToContinue() {
        return this.showSwipeToContinue;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TransportObjectReason getTransportObjectReason() {
        return this.transportObjectReason;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final VerificationFailureMetadata.MetadataType getMetadataType() {
        return this.metadataType;
    }

    public final VerificationFailureSummaryData copy(String stopId, boolean showSwipeToContinue, TransportObjectReason transportObjectReason, VerificationFailureMetadata.MetadataType metadataType) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(transportObjectReason, "transportObjectReason");
        Intrinsics.checkNotNullParameter(metadataType, "metadataType");
        return new VerificationFailureSummaryData(stopId, showSwipeToContinue, transportObjectReason, metadataType);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VerificationFailureSummaryData)) {
            return false;
        }
        VerificationFailureSummaryData verificationFailureSummaryData = (VerificationFailureSummaryData) other;
        return Intrinsics.areEqual(this.stopId, verificationFailureSummaryData.stopId) && this.showSwipeToContinue == verificationFailureSummaryData.showSwipeToContinue && this.transportObjectReason == verificationFailureSummaryData.transportObjectReason && this.metadataType == verificationFailureSummaryData.metadataType;
    }

    public final VerificationFailureMetadata.MetadataType getMetadataType() {
        return this.metadataType;
    }

    public final boolean getShowSwipeToContinue() {
        return this.showSwipeToContinue;
    }

    public final String getStopId() {
        return this.stopId;
    }

    public final TransportObjectReason getTransportObjectReason() {
        return this.transportObjectReason;
    }

    public int hashCode() {
        return this.metadataType.hashCode() + ((this.transportObjectReason.hashCode() + J$$ExternalSyntheticOutline0.m(this.stopId.hashCode() * 31, 31, this.showSwipeToContinue)) * 31);
    }

    public final void setShowSwipeToContinue(boolean z2) {
        this.showSwipeToContinue = z2;
    }

    public final void setStopId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.stopId = str;
    }

    public final void setTransportObjectReason(TransportObjectReason transportObjectReason) {
        Intrinsics.checkNotNullParameter(transportObjectReason, "<set-?>");
        this.transportObjectReason = transportObjectReason;
    }

    public String toString() {
        String str = this.stopId;
        boolean z2 = this.showSwipeToContinue;
        TransportObjectReason transportObjectReason = this.transportObjectReason;
        VerificationFailureMetadata.MetadataType metadataType = this.metadataType;
        StringBuilder sbM = AppLaunchChecker$$ExternalSyntheticOutline0.m("VerificationFailureSummaryData(stopId=", str, ", showSwipeToContinue=", ", transportObjectReason=", z2);
        sbM.append(transportObjectReason);
        sbM.append(", metadataType=");
        sbM.append(metadataType);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.stopId);
        parcel.writeByte(this.showSwipeToContinue ? (byte) 1 : (byte) 0);
        parcel.writeString(this.transportObjectReason.name());
        parcel.writeInt(this.metadataType.ordinal());
    }
}
