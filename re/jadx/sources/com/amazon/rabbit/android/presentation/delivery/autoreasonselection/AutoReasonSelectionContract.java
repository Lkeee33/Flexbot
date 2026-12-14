package com.amazon.rabbit.android.presentation.delivery.autoreasonselection;

import a.J$$ExternalSyntheticOutline0;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.core.impl.AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.onroad.core.data.disposition.DeliveryOption;
import com.amazon.rabbit.android.presentation.stops.DeliveryActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AutoReasonSelectionContract.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\nHÆ\u0003J=\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0006\u0010\u001a\u001a\u00020\u001bJ\u0014\u0010\u001c\u001a\u00020\u00072\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010 \u001a\u00020\u0003HÖ\u0081\u0004J\u0016\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u001bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006&"}, d2 = {"Lcom/amazon/rabbit/android/presentation/delivery/autoreasonselection/AutoReasonSelectionContract;", "Landroid/os/Parcelable;", "reasonCodeDisplayString", "", DeliveryActivity.DELIVERY_OPTION_KEY, "Lcom/amazon/rabbit/android/onroad/core/data/disposition/DeliveryOption;", "isNotesButtonVisible", "", "isDarkBackground", "autoReasonSelectionMetrics", "Lcom/amazon/rabbit/android/presentation/delivery/autoreasonselection/AutoReasonSelectionMetrics;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/onroad/core/data/disposition/DeliveryOption;ZZLcom/amazon/rabbit/android/presentation/delivery/autoreasonselection/AutoReasonSelectionMetrics;)V", "getReasonCodeDisplayString", "()Ljava/lang/String;", "getDeliveryOption", "()Lcom/amazon/rabbit/android/onroad/core/data/disposition/DeliveryOption;", "()Z", "getAutoReasonSelectionMetrics", "()Lcom/amazon/rabbit/android/presentation/delivery/autoreasonselection/AutoReasonSelectionMetrics;", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AutoReasonSelectionContract implements Parcelable {
    private final AutoReasonSelectionMetrics autoReasonSelectionMetrics;
    private final DeliveryOption deliveryOption;
    private final boolean isDarkBackground;
    private final boolean isNotesButtonVisible;
    private final String reasonCodeDisplayString;
    public static final Parcelable.Creator<AutoReasonSelectionContract> CREATOR = new Creator();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: AutoReasonSelectionContract.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<AutoReasonSelectionContract> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AutoReasonSelectionContract createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            DeliveryOption deliveryOption = (DeliveryOption) parcel.readParcelable(AutoReasonSelectionContract.class.getClassLoader());
            boolean z2 = false;
            if (parcel.readInt() != 0) {
                z2 = true;
            }
            return new AutoReasonSelectionContract(string, deliveryOption, z2, parcel.readInt() != 0, parcel.readInt() == 0 ? null : AutoReasonSelectionMetrics.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AutoReasonSelectionContract[] newArray(int i2) {
            return new AutoReasonSelectionContract[i2];
        }
    }

    public AutoReasonSelectionContract(String reasonCodeDisplayString, DeliveryOption deliveryOption, boolean z2, boolean z3, AutoReasonSelectionMetrics autoReasonSelectionMetrics) {
        Intrinsics.checkNotNullParameter(reasonCodeDisplayString, "reasonCodeDisplayString");
        Intrinsics.checkNotNullParameter(deliveryOption, "deliveryOption");
        this.reasonCodeDisplayString = reasonCodeDisplayString;
        this.deliveryOption = deliveryOption;
        this.isNotesButtonVisible = z2;
        this.isDarkBackground = z3;
        this.autoReasonSelectionMetrics = autoReasonSelectionMetrics;
    }

    public static /* synthetic */ AutoReasonSelectionContract copy$default(AutoReasonSelectionContract autoReasonSelectionContract, String str, DeliveryOption deliveryOption, boolean z2, boolean z3, AutoReasonSelectionMetrics autoReasonSelectionMetrics, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = autoReasonSelectionContract.reasonCodeDisplayString;
        }
        if ((i2 & 2) != 0) {
            deliveryOption = autoReasonSelectionContract.deliveryOption;
        }
        if ((i2 & 4) != 0) {
            z2 = autoReasonSelectionContract.isNotesButtonVisible;
        }
        if ((i2 & 8) != 0) {
            z3 = autoReasonSelectionContract.isDarkBackground;
        }
        if ((i2 & 16) != 0) {
            autoReasonSelectionMetrics = autoReasonSelectionContract.autoReasonSelectionMetrics;
        }
        AutoReasonSelectionMetrics autoReasonSelectionMetrics2 = autoReasonSelectionMetrics;
        boolean z4 = z2;
        return autoReasonSelectionContract.copy(str, deliveryOption, z4, z3, autoReasonSelectionMetrics2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getReasonCodeDisplayString() {
        return this.reasonCodeDisplayString;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DeliveryOption getDeliveryOption() {
        return this.deliveryOption;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsNotesButtonVisible() {
        return this.isNotesButtonVisible;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsDarkBackground() {
        return this.isDarkBackground;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final AutoReasonSelectionMetrics getAutoReasonSelectionMetrics() {
        return this.autoReasonSelectionMetrics;
    }

    public final AutoReasonSelectionContract copy(String reasonCodeDisplayString, DeliveryOption deliveryOption, boolean isNotesButtonVisible, boolean isDarkBackground, AutoReasonSelectionMetrics autoReasonSelectionMetrics) {
        Intrinsics.checkNotNullParameter(reasonCodeDisplayString, "reasonCodeDisplayString");
        Intrinsics.checkNotNullParameter(deliveryOption, "deliveryOption");
        return new AutoReasonSelectionContract(reasonCodeDisplayString, deliveryOption, isNotesButtonVisible, isDarkBackground, autoReasonSelectionMetrics);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AutoReasonSelectionContract)) {
            return false;
        }
        AutoReasonSelectionContract autoReasonSelectionContract = (AutoReasonSelectionContract) other;
        return Intrinsics.areEqual(this.reasonCodeDisplayString, autoReasonSelectionContract.reasonCodeDisplayString) && Intrinsics.areEqual(this.deliveryOption, autoReasonSelectionContract.deliveryOption) && this.isNotesButtonVisible == autoReasonSelectionContract.isNotesButtonVisible && this.isDarkBackground == autoReasonSelectionContract.isDarkBackground && Intrinsics.areEqual(this.autoReasonSelectionMetrics, autoReasonSelectionContract.autoReasonSelectionMetrics);
    }

    public final AutoReasonSelectionMetrics getAutoReasonSelectionMetrics() {
        return this.autoReasonSelectionMetrics;
    }

    public final DeliveryOption getDeliveryOption() {
        return this.deliveryOption;
    }

    public final String getReasonCodeDisplayString() {
        return this.reasonCodeDisplayString;
    }

    public int hashCode() {
        int iM = J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m((this.deliveryOption.hashCode() + (this.reasonCodeDisplayString.hashCode() * 31)) * 31, 31, this.isNotesButtonVisible), 31, this.isDarkBackground);
        AutoReasonSelectionMetrics autoReasonSelectionMetrics = this.autoReasonSelectionMetrics;
        return iM + (autoReasonSelectionMetrics == null ? 0 : autoReasonSelectionMetrics.hashCode());
    }

    public final boolean isDarkBackground() {
        return this.isDarkBackground;
    }

    public final boolean isNotesButtonVisible() {
        return this.isNotesButtonVisible;
    }

    public String toString() {
        String str = this.reasonCodeDisplayString;
        DeliveryOption deliveryOption = this.deliveryOption;
        boolean z2 = this.isNotesButtonVisible;
        boolean z3 = this.isDarkBackground;
        AutoReasonSelectionMetrics autoReasonSelectionMetrics = this.autoReasonSelectionMetrics;
        StringBuilder sb = new StringBuilder("AutoReasonSelectionContract(reasonCodeDisplayString=");
        sb.append(str);
        sb.append(", deliveryOption=");
        sb.append(deliveryOption);
        sb.append(", isNotesButtonVisible=");
        AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(sb, z2, ", isDarkBackground=", z3, ", autoReasonSelectionMetrics=");
        sb.append(autoReasonSelectionMetrics);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.reasonCodeDisplayString);
        dest.writeParcelable(this.deliveryOption, flags);
        dest.writeInt(this.isNotesButtonVisible ? 1 : 0);
        dest.writeInt(this.isDarkBackground ? 1 : 0);
        AutoReasonSelectionMetrics autoReasonSelectionMetrics = this.autoReasonSelectionMetrics;
        if (autoReasonSelectionMetrics == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            autoReasonSelectionMetrics.writeToParcel(dest, flags);
        }
    }
}
