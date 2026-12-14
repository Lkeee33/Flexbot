package com.amazon.rabbit.android.onroad.pickupalertconfirmation;

import a.B$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import a.g$$ExternalSyntheticOutline1;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.activity.BackEventCompat$$ExternalSyntheticOutline3;
import androidx.annotation.StringRes;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import com.amazon.ion.IonBufferConfiguration$Builder$$ExternalSyntheticLambda4;
import com.amazon.nav.triprequest.GraphLocation$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.util.ParcelableHelper;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CubeOutAlertContract.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u000e\u000fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0012\u0010\f\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000b\u0082\u0001\u0002\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/onroad/pickupalertconfirmation/CubeOutAlertContract;", "Landroid/os/Parcelable;", "<init>", "()V", "stopId", "", "getStopId", "()Ljava/lang/String;", "confirmationButtonText", "", "getConfirmationButtonText", "()I", "alertHandledFailedMessage", "getAlertHandledFailedMessage", "CubeOutDuringScanning", "CubeOutOutsideScanning", "Lcom/amazon/rabbit/android/onroad/pickupalertconfirmation/CubeOutAlertContract$CubeOutDuringScanning;", "Lcom/amazon/rabbit/android/onroad/pickupalertconfirmation/CubeOutAlertContract$CubeOutOutsideScanning;", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class CubeOutAlertContract implements Parcelable {

    /* JADX INFO: compiled from: CubeOutAlertContract.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u0000 12\u00020\u0001:\u00011Ba\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0001\u0010\f\u001a\u00020\n\u0012\b\b\u0001\u0010\r\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fB\u0011\b\u0016\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u000e\u0010\u0012J\u0018\u0010\u001f\u001a\u00020 2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\nH\u0016J\b\u0010\"\u001a\u00020\nH\u0016J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0003J\t\u0010'\u001a\u00020\nHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010)\u001a\u00020\nHÆ\u0003J\t\u0010*\u001a\u00020\nHÆ\u0003Jg\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\b\u0003\u0010\f\u001a\u00020\n2\b\b\u0003\u0010\r\u001a\u00020\nHÆ\u0001J\u0014\u0010,\u001a\u00020\u00032\b\u0010-\u001a\u0004\u0018\u00010.HÖ\u0083\u0004J\n\u0010/\u001a\u00020\nHÖ\u0081\u0004J\n\u00100\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0014\u0010\f\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0014\u0010\r\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001b¨\u00062"}, d2 = {"Lcom/amazon/rabbit/android/onroad/pickupalertconfirmation/CubeOutAlertContract$CubeOutDuringScanning;", "Lcom/amazon/rabbit/android/onroad/pickupalertconfirmation/CubeOutAlertContract;", "additionalPackagesAtCurrentStop", "", "pickupType", "", "trIdsScanned", "", "taskConvertedTrIds", "trIdsRemainingAtStopCount", "", "stopId", "confirmationButtonText", "alertHandledFailedMessage", "<init>", "(ZLjava/lang/String;Ljava/util/List;Ljava/util/List;ILjava/lang/String;II)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getAdditionalPackagesAtCurrentStop", "()Z", "getPickupType", "()Ljava/lang/String;", "getTrIdsScanned", "()Ljava/util/List;", "getTaskConvertedTrIds", "getTrIdsRemainingAtStopCount", "()I", "getStopId", "getConfirmationButtonText", "getAlertHandledFailedMessage", "writeToParcel", "", "flags", "describeContents", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "", "hashCode", "toString", "CREATOR", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CubeOutDuringScanning extends CubeOutAlertContract {

        /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final boolean additionalPackagesAtCurrentStop;
        private final int alertHandledFailedMessage;
        private final int confirmationButtonText;
        private final String pickupType;
        private final String stopId;
        private final List<String> taskConvertedTrIds;
        private final int trIdsRemainingAtStopCount;
        private final List<String> trIdsScanned;

        /* JADX INFO: renamed from: com.amazon.rabbit.android.onroad.pickupalertconfirmation.CubeOutAlertContract$CubeOutDuringScanning$CREATOR, reason: from kotlin metadata */
        /* JADX INFO: compiled from: CubeOutAlertContract.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/onroad/pickupalertconfirmation/CubeOutAlertContract$CubeOutDuringScanning$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/amazon/rabbit/android/onroad/pickupalertconfirmation/CubeOutAlertContract$CubeOutDuringScanning;", "<init>", "()V", "createFromParcel", "source", "Landroid/os/Parcel;", "newArray", "", MetricsConfigurationConstants.SIZE_KEY, "", "(I)[Lcom/amazon/rabbit/android/onroad/pickupalertconfirmation/CubeOutAlertContract$CubeOutDuringScanning;", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Companion implements Parcelable.Creator<CubeOutDuringScanning> {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public CubeOutDuringScanning createFromParcel(Parcel source) {
                Intrinsics.checkNotNullParameter(source, "source");
                return new CubeOutDuringScanning(source);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public CubeOutDuringScanning[] newArray(int size) {
                return new CubeOutDuringScanning[size];
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public CubeOutDuringScanning(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            boolean bool = ParcelableHelper.readBool(parcel);
            String strValueOf = String.valueOf(parcel.readString());
            List listCreateStringArrayList = parcel.createStringArrayList();
            List listEmptyList = listCreateStringArrayList == null ? CollectionsKt__CollectionsKt.emptyList() : listCreateStringArrayList;
            List listCreateStringArrayList2 = parcel.createStringArrayList();
            this(bool, strValueOf, listEmptyList, listCreateStringArrayList2 == null ? CollectionsKt__CollectionsKt.emptyList() : listCreateStringArrayList2, parcel.readInt(), parcel.readString(), parcel.readInt(), parcel.readInt());
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public CubeOutDuringScanning(boolean z2, String pickupType, List<String> trIdsScanned, @StringRes int i2, @StringRes int i3) {
            this(z2, pickupType, trIdsScanned, null, 0, null, i2, i3, 56, null);
            Intrinsics.checkNotNullParameter(pickupType, "pickupType");
            Intrinsics.checkNotNullParameter(trIdsScanned, "trIdsScanned");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public CubeOutDuringScanning(boolean z2, String pickupType, List<String> trIdsScanned, List<String> taskConvertedTrIds, @StringRes int i2, @StringRes int i3) {
            this(z2, pickupType, trIdsScanned, taskConvertedTrIds, 0, null, i2, i3, 48, null);
            Intrinsics.checkNotNullParameter(pickupType, "pickupType");
            Intrinsics.checkNotNullParameter(trIdsScanned, "trIdsScanned");
            Intrinsics.checkNotNullParameter(taskConvertedTrIds, "taskConvertedTrIds");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public CubeOutDuringScanning(boolean z2, String pickupType, List<String> trIdsScanned, List<String> taskConvertedTrIds, int i2, @StringRes int i3, @StringRes int i4) {
            this(z2, pickupType, trIdsScanned, taskConvertedTrIds, i2, null, i3, i4, 32, null);
            Intrinsics.checkNotNullParameter(pickupType, "pickupType");
            Intrinsics.checkNotNullParameter(trIdsScanned, "trIdsScanned");
            Intrinsics.checkNotNullParameter(taskConvertedTrIds, "taskConvertedTrIds");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CubeOutDuringScanning(boolean z2, String pickupType, List<String> trIdsScanned, List<String> taskConvertedTrIds, int i2, String str, @StringRes int i3, @StringRes int i4) {
            super(null);
            Intrinsics.checkNotNullParameter(pickupType, "pickupType");
            Intrinsics.checkNotNullParameter(trIdsScanned, "trIdsScanned");
            Intrinsics.checkNotNullParameter(taskConvertedTrIds, "taskConvertedTrIds");
            this.additionalPackagesAtCurrentStop = z2;
            this.pickupType = pickupType;
            this.trIdsScanned = trIdsScanned;
            this.taskConvertedTrIds = taskConvertedTrIds;
            this.trIdsRemainingAtStopCount = i2;
            this.stopId = str;
            this.confirmationButtonText = i3;
            this.alertHandledFailedMessage = i4;
        }

        public /* synthetic */ CubeOutDuringScanning(boolean z2, String str, List list, List list2, int i2, String str2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
            this(z2, str, list, (i5 & 8) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list2, (i5 & 16) != 0 ? 0 : i2, (i5 & 32) != 0 ? null : str2, i3, i4);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CubeOutDuringScanning copy$default(CubeOutDuringScanning cubeOutDuringScanning, boolean z2, String str, List list, List list2, int i2, String str2, int i3, int i4, int i5, Object obj) {
            if ((i5 & 1) != 0) {
                z2 = cubeOutDuringScanning.additionalPackagesAtCurrentStop;
            }
            if ((i5 & 2) != 0) {
                str = cubeOutDuringScanning.pickupType;
            }
            if ((i5 & 4) != 0) {
                list = cubeOutDuringScanning.trIdsScanned;
            }
            if ((i5 & 8) != 0) {
                list2 = cubeOutDuringScanning.taskConvertedTrIds;
            }
            if ((i5 & 16) != 0) {
                i2 = cubeOutDuringScanning.trIdsRemainingAtStopCount;
            }
            if ((i5 & 32) != 0) {
                str2 = cubeOutDuringScanning.stopId;
            }
            if ((i5 & 64) != 0) {
                i3 = cubeOutDuringScanning.confirmationButtonText;
            }
            if ((i5 & 128) != 0) {
                i4 = cubeOutDuringScanning.alertHandledFailedMessage;
            }
            int i6 = i3;
            int i7 = i4;
            int i8 = i2;
            String str3 = str2;
            return cubeOutDuringScanning.copy(z2, str, list, list2, i8, str3, i6, i7);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getAdditionalPackagesAtCurrentStop() {
            return this.additionalPackagesAtCurrentStop;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getPickupType() {
            return this.pickupType;
        }

        public final List<String> component3() {
            return this.trIdsScanned;
        }

        public final List<String> component4() {
            return this.taskConvertedTrIds;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getTrIdsRemainingAtStopCount() {
            return this.trIdsRemainingAtStopCount;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getStopId() {
            return this.stopId;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final int getConfirmationButtonText() {
            return this.confirmationButtonText;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final int getAlertHandledFailedMessage() {
            return this.alertHandledFailedMessage;
        }

        public final CubeOutDuringScanning copy(boolean additionalPackagesAtCurrentStop, String pickupType, List<String> trIdsScanned, List<String> taskConvertedTrIds, int trIdsRemainingAtStopCount, String stopId, @StringRes int confirmationButtonText, @StringRes int alertHandledFailedMessage) {
            Intrinsics.checkNotNullParameter(pickupType, "pickupType");
            Intrinsics.checkNotNullParameter(trIdsScanned, "trIdsScanned");
            Intrinsics.checkNotNullParameter(taskConvertedTrIds, "taskConvertedTrIds");
            return new CubeOutDuringScanning(additionalPackagesAtCurrentStop, pickupType, trIdsScanned, taskConvertedTrIds, trIdsRemainingAtStopCount, stopId, confirmationButtonText, alertHandledFailedMessage);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CubeOutDuringScanning)) {
                return false;
            }
            CubeOutDuringScanning cubeOutDuringScanning = (CubeOutDuringScanning) other;
            return this.additionalPackagesAtCurrentStop == cubeOutDuringScanning.additionalPackagesAtCurrentStop && Intrinsics.areEqual(this.pickupType, cubeOutDuringScanning.pickupType) && Intrinsics.areEqual(this.trIdsScanned, cubeOutDuringScanning.trIdsScanned) && Intrinsics.areEqual(this.taskConvertedTrIds, cubeOutDuringScanning.taskConvertedTrIds) && this.trIdsRemainingAtStopCount == cubeOutDuringScanning.trIdsRemainingAtStopCount && Intrinsics.areEqual(this.stopId, cubeOutDuringScanning.stopId) && this.confirmationButtonText == cubeOutDuringScanning.confirmationButtonText && this.alertHandledFailedMessage == cubeOutDuringScanning.alertHandledFailedMessage;
        }

        public final boolean getAdditionalPackagesAtCurrentStop() {
            return this.additionalPackagesAtCurrentStop;
        }

        @Override // com.amazon.rabbit.android.onroad.pickupalertconfirmation.CubeOutAlertContract
        public int getAlertHandledFailedMessage() {
            return this.alertHandledFailedMessage;
        }

        @Override // com.amazon.rabbit.android.onroad.pickupalertconfirmation.CubeOutAlertContract
        public int getConfirmationButtonText() {
            return this.confirmationButtonText;
        }

        public final String getPickupType() {
            return this.pickupType;
        }

        @Override // com.amazon.rabbit.android.onroad.pickupalertconfirmation.CubeOutAlertContract
        public String getStopId() {
            return this.stopId;
        }

        public final List<String> getTaskConvertedTrIds() {
            return this.taskConvertedTrIds;
        }

        public final int getTrIdsRemainingAtStopCount() {
            return this.trIdsRemainingAtStopCount;
        }

        public final List<String> getTrIdsScanned() {
            return this.trIdsScanned;
        }

        public int hashCode() {
            int iM = F$$ExternalSyntheticOutline0.m(this.trIdsRemainingAtStopCount, B$$ExternalSyntheticOutline0.m(B$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.additionalPackagesAtCurrentStop) * 31, 31, this.pickupType), 31, this.trIdsScanned), 31, this.taskConvertedTrIds), 31);
            String str = this.stopId;
            return Integer.hashCode(this.alertHandledFailedMessage) + F$$ExternalSyntheticOutline0.m(this.confirmationButtonText, (iM + (str == null ? 0 : str.hashCode())) * 31, 31);
        }

        public String toString() {
            boolean z2 = this.additionalPackagesAtCurrentStop;
            String str = this.pickupType;
            List<String> list = this.trIdsScanned;
            List<String> list2 = this.taskConvertedTrIds;
            int i2 = this.trIdsRemainingAtStopCount;
            String str2 = this.stopId;
            int i3 = this.confirmationButtonText;
            int i4 = this.alertHandledFailedMessage;
            StringBuilder sbM = GraphLocation$$ExternalSyntheticOutline0.m("CubeOutDuringScanning(additionalPackagesAtCurrentStop=", ", pickupType=", str, ", trIdsScanned=", z2);
            IonBufferConfiguration$Builder$$ExternalSyntheticLambda4.m(sbM, list, ", taskConvertedTrIds=", list2, ", trIdsRemainingAtStopCount=");
            g$$ExternalSyntheticOutline1.m(i2, ", stopId=", str2, ", confirmationButtonText=", sbM);
            return BackEventCompat$$ExternalSyntheticOutline3.m(i3, i4, ", alertHandledFailedMessage=", CrashDetailKeys.CLOSED_PARENTHESIS, sbM);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int flags) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            ParcelableHelper.writeBool(parcel, this.additionalPackagesAtCurrentStop);
            parcel.writeString(this.pickupType);
            parcel.writeStringList(this.trIdsScanned);
            parcel.writeStringList(this.taskConvertedTrIds);
            parcel.writeInt(this.trIdsRemainingAtStopCount);
            parcel.writeString(getStopId());
            parcel.writeInt(getConfirmationButtonText());
            parcel.writeInt(getAlertHandledFailedMessage());
        }
    }

    /* JADX INFO: compiled from: CubeOutAlertContract.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B'\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0007\u0010\u000bJ\b\u0010\u0011\u001a\u00020\u0005H\u0016J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0005H\u0016R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0006\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/onroad/pickupalertconfirmation/CubeOutAlertContract$CubeOutOutsideScanning;", "Lcom/amazon/rabbit/android/onroad/pickupalertconfirmation/CubeOutAlertContract;", "stopId", "", "confirmationButtonText", "", "alertHandledFailedMessage", "<init>", "(Ljava/lang/String;II)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getStopId", "()Ljava/lang/String;", "getConfirmationButtonText", "()I", "getAlertHandledFailedMessage", "describeContents", "writeToParcel", "", "flags", "CREATOR", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class CubeOutOutsideScanning extends CubeOutAlertContract {

        /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final int alertHandledFailedMessage;
        private final int confirmationButtonText;
        private final String stopId;

        /* JADX INFO: renamed from: com.amazon.rabbit.android.onroad.pickupalertconfirmation.CubeOutAlertContract$CubeOutOutsideScanning$CREATOR, reason: from kotlin metadata */
        /* JADX INFO: compiled from: CubeOutAlertContract.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/onroad/pickupalertconfirmation/CubeOutAlertContract$CubeOutOutsideScanning$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/amazon/rabbit/android/onroad/pickupalertconfirmation/CubeOutAlertContract$CubeOutOutsideScanning;", "<init>", "()V", "createFromParcel", "source", "Landroid/os/Parcel;", "newArray", "", MetricsConfigurationConstants.SIZE_KEY, "", "(I)[Lcom/amazon/rabbit/android/onroad/pickupalertconfirmation/CubeOutAlertContract$CubeOutOutsideScanning;", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Companion implements Parcelable.Creator<CubeOutOutsideScanning> {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public CubeOutOutsideScanning createFromParcel(Parcel source) {
                Intrinsics.checkNotNullParameter(source, "source");
                return new CubeOutOutsideScanning(source);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public CubeOutOutsideScanning[] newArray(int size) {
                return new CubeOutOutsideScanning[size];
            }
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public CubeOutOutsideScanning(Parcel parcel) {
            this(parcel.readString(), parcel.readInt(), parcel.readInt());
            Intrinsics.checkNotNullParameter(parcel, "parcel");
        }

        public CubeOutOutsideScanning(String str, @StringRes int i2, @StringRes int i3) {
            super(null);
            this.stopId = str;
            this.confirmationButtonText = i2;
            this.alertHandledFailedMessage = i3;
        }

        public /* synthetic */ CubeOutOutsideScanning(String str, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this((i4 & 1) != 0 ? null : str, i2, i3);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.amazon.rabbit.android.onroad.pickupalertconfirmation.CubeOutAlertContract
        public int getAlertHandledFailedMessage() {
            return this.alertHandledFailedMessage;
        }

        @Override // com.amazon.rabbit.android.onroad.pickupalertconfirmation.CubeOutAlertContract
        public int getConfirmationButtonText() {
            return this.confirmationButtonText;
        }

        @Override // com.amazon.rabbit.android.onroad.pickupalertconfirmation.CubeOutAlertContract
        public String getStopId() {
            return this.stopId;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int flags) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.writeString(getStopId());
            parcel.writeInt(getConfirmationButtonText());
            parcel.writeInt(getAlertHandledFailedMessage());
        }
    }

    private CubeOutAlertContract() {
    }

    public /* synthetic */ CubeOutAlertContract(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract int getAlertHandledFailedMessage();

    public abstract int getConfirmationButtonText();

    public abstract String getStopId();
}
