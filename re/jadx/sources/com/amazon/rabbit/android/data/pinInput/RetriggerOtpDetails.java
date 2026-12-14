package com.amazon.rabbit.android.data.pinInput;

import a.D$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RetriggerOtpDetails.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0087\b\u0018\u0000 &2\u00020\u0001:\u0001&B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nB\u0011\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\t\u0010\rJ\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0018H\u0016J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bHÆ\u0003JE\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bHÆ\u0001J\u0014\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0083\u0004J\n\u0010$\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010%\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006'"}, d2 = {"Lcom/amazon/rabbit/android/data/pinInput/RetriggerOtpDetails;", "Landroid/os/Parcelable;", "directedCustomerId", "", "customerAddressId", "marketplaceId", "useCase", ExecutionEventDaoConstants.COLUMN_RELEVANT_SCANNABLE_IDS, "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getDirectedCustomerId", "()Ljava/lang/String;", "getCustomerAddressId", "getMarketplaceId", "getUseCase", "getScannableIds", "()Ljava/util/List;", "writeToParcel", "", "flags", "", "describeContents", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", "CREATOR", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RetriggerOtpDetails implements Parcelable {
    private final String customerAddressId;
    private final String directedCustomerId;
    private final String marketplaceId;
    private final List<String> scannableIds;
    private final String useCase;

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.amazon.rabbit.android.data.pinInput.RetriggerOtpDetails$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RetriggerOtpDetails.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/data/pinInput/RetriggerOtpDetails$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/amazon/rabbit/android/data/pinInput/RetriggerOtpDetails;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", MetricsConfigurationConstants.SIZE_KEY, "", "(I)[Lcom/amazon/rabbit/android/data/pinInput/RetriggerOtpDetails;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<RetriggerOtpDetails> {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RetriggerOtpDetails createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new RetriggerOtpDetails(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RetriggerOtpDetails[] newArray(int size) {
            return new RetriggerOtpDetails[size];
        }
    }

    public RetriggerOtpDetails(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String string = parcel.readString();
        String string2 = parcel.readString();
        String str = string2 == null ? "" : string2;
        String string3 = parcel.readString();
        String str2 = string3 == null ? "" : string3;
        String string4 = parcel.readString();
        String str3 = string4 == null ? "" : string4;
        ArrayList arrayList = new ArrayList();
        parcel.readList(arrayList, String.class.getClassLoader());
        Unit unit = Unit.INSTANCE;
        this(string, str, str2, str3, arrayList);
    }

    public RetriggerOtpDetails(String str, String customerAddressId, String marketplaceId, String useCase, List<String> list) {
        Intrinsics.checkNotNullParameter(customerAddressId, "customerAddressId");
        Intrinsics.checkNotNullParameter(marketplaceId, "marketplaceId");
        Intrinsics.checkNotNullParameter(useCase, "useCase");
        this.directedCustomerId = str;
        this.customerAddressId = customerAddressId;
        this.marketplaceId = marketplaceId;
        this.useCase = useCase;
        this.scannableIds = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RetriggerOtpDetails copy$default(RetriggerOtpDetails retriggerOtpDetails, String str, String str2, String str3, String str4, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = retriggerOtpDetails.directedCustomerId;
        }
        if ((i2 & 2) != 0) {
            str2 = retriggerOtpDetails.customerAddressId;
        }
        if ((i2 & 4) != 0) {
            str3 = retriggerOtpDetails.marketplaceId;
        }
        if ((i2 & 8) != 0) {
            str4 = retriggerOtpDetails.useCase;
        }
        if ((i2 & 16) != 0) {
            list = retriggerOtpDetails.scannableIds;
        }
        List list2 = list;
        String str5 = str3;
        return retriggerOtpDetails.copy(str, str2, str5, str4, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDirectedCustomerId() {
        return this.directedCustomerId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCustomerAddressId() {
        return this.customerAddressId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMarketplaceId() {
        return this.marketplaceId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUseCase() {
        return this.useCase;
    }

    public final List<String> component5() {
        return this.scannableIds;
    }

    public final RetriggerOtpDetails copy(String directedCustomerId, String customerAddressId, String marketplaceId, String useCase, List<String> scannableIds) {
        Intrinsics.checkNotNullParameter(customerAddressId, "customerAddressId");
        Intrinsics.checkNotNullParameter(marketplaceId, "marketplaceId");
        Intrinsics.checkNotNullParameter(useCase, "useCase");
        return new RetriggerOtpDetails(directedCustomerId, customerAddressId, marketplaceId, useCase, scannableIds);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RetriggerOtpDetails)) {
            return false;
        }
        RetriggerOtpDetails retriggerOtpDetails = (RetriggerOtpDetails) other;
        return Intrinsics.areEqual(this.directedCustomerId, retriggerOtpDetails.directedCustomerId) && Intrinsics.areEqual(this.customerAddressId, retriggerOtpDetails.customerAddressId) && Intrinsics.areEqual(this.marketplaceId, retriggerOtpDetails.marketplaceId) && Intrinsics.areEqual(this.useCase, retriggerOtpDetails.useCase) && Intrinsics.areEqual(this.scannableIds, retriggerOtpDetails.scannableIds);
    }

    public final String getCustomerAddressId() {
        return this.customerAddressId;
    }

    public final String getDirectedCustomerId() {
        return this.directedCustomerId;
    }

    public final String getMarketplaceId() {
        return this.marketplaceId;
    }

    public final List<String> getScannableIds() {
        return this.scannableIds;
    }

    public final String getUseCase() {
        return this.useCase;
    }

    public int hashCode() {
        String str = this.directedCustomerId;
        int iM = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m((str == null ? 0 : str.hashCode()) * 31, 31, this.customerAddressId), 31, this.marketplaceId), 31, this.useCase);
        List<String> list = this.scannableIds;
        return iM + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        String str = this.directedCustomerId;
        String str2 = this.customerAddressId;
        String str3 = this.marketplaceId;
        String str4 = this.useCase;
        List<String> list = this.scannableIds;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("RetriggerOtpDetails(directedCustomerId=", str, ", customerAddressId=", str2, ", marketplaceId=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", useCase=", str4, ", scannableIds=");
        return D$$ExternalSyntheticOutline0.m(sbM, list, CrashDetailKeys.CLOSED_PARENTHESIS);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.directedCustomerId);
        parcel.writeString(this.customerAddressId);
        parcel.writeString(this.marketplaceId);
        parcel.writeString(this.useCase);
        parcel.writeList(this.scannableIds);
    }
}
