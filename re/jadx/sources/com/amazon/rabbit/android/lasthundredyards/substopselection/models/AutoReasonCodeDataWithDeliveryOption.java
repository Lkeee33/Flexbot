package com.amazon.rabbit.android.lasthundredyards.substopselection.models;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.onroad.core.data.disposition.DeliveryOption;
import com.amazon.rabbit.android.presentation.stops.DeliveryActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AutoReasonCodeDataWithDeliveryOptionInput.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/substopselection/models/AutoReasonCodeDataWithDeliveryOption;", "", "substopId", "", DeliveryActivity.DELIVERY_OPTION_KEY, "Lcom/amazon/rabbit/android/onroad/core/data/disposition/DeliveryOption;", "localizedString", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/onroad/core/data/disposition/DeliveryOption;Ljava/lang/String;)V", "getSubstopId", "()Ljava/lang/String;", "getDeliveryOption", "()Lcom/amazon/rabbit/android/onroad/core/data/disposition/DeliveryOption;", "getLocalizedString", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "LastHundredYardsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AutoReasonCodeDataWithDeliveryOption {
    private final DeliveryOption deliveryOption;
    private final String localizedString;
    private final String substopId;

    public AutoReasonCodeDataWithDeliveryOption(String substopId, DeliveryOption deliveryOption, String localizedString) {
        Intrinsics.checkNotNullParameter(substopId, "substopId");
        Intrinsics.checkNotNullParameter(deliveryOption, "deliveryOption");
        Intrinsics.checkNotNullParameter(localizedString, "localizedString");
        this.substopId = substopId;
        this.deliveryOption = deliveryOption;
        this.localizedString = localizedString;
    }

    public static /* synthetic */ AutoReasonCodeDataWithDeliveryOption copy$default(AutoReasonCodeDataWithDeliveryOption autoReasonCodeDataWithDeliveryOption, String str, DeliveryOption deliveryOption, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = autoReasonCodeDataWithDeliveryOption.substopId;
        }
        if ((i2 & 2) != 0) {
            deliveryOption = autoReasonCodeDataWithDeliveryOption.deliveryOption;
        }
        if ((i2 & 4) != 0) {
            str2 = autoReasonCodeDataWithDeliveryOption.localizedString;
        }
        return autoReasonCodeDataWithDeliveryOption.copy(str, deliveryOption, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSubstopId() {
        return this.substopId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DeliveryOption getDeliveryOption() {
        return this.deliveryOption;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLocalizedString() {
        return this.localizedString;
    }

    public final AutoReasonCodeDataWithDeliveryOption copy(String substopId, DeliveryOption deliveryOption, String localizedString) {
        Intrinsics.checkNotNullParameter(substopId, "substopId");
        Intrinsics.checkNotNullParameter(deliveryOption, "deliveryOption");
        Intrinsics.checkNotNullParameter(localizedString, "localizedString");
        return new AutoReasonCodeDataWithDeliveryOption(substopId, deliveryOption, localizedString);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AutoReasonCodeDataWithDeliveryOption)) {
            return false;
        }
        AutoReasonCodeDataWithDeliveryOption autoReasonCodeDataWithDeliveryOption = (AutoReasonCodeDataWithDeliveryOption) other;
        return Intrinsics.areEqual(this.substopId, autoReasonCodeDataWithDeliveryOption.substopId) && Intrinsics.areEqual(this.deliveryOption, autoReasonCodeDataWithDeliveryOption.deliveryOption) && Intrinsics.areEqual(this.localizedString, autoReasonCodeDataWithDeliveryOption.localizedString);
    }

    public final DeliveryOption getDeliveryOption() {
        return this.deliveryOption;
    }

    public final String getLocalizedString() {
        return this.localizedString;
    }

    public final String getSubstopId() {
        return this.substopId;
    }

    public int hashCode() {
        return this.localizedString.hashCode() + ((this.deliveryOption.hashCode() + (this.substopId.hashCode() * 31)) * 31);
    }

    public String toString() {
        String str = this.substopId;
        DeliveryOption deliveryOption = this.deliveryOption;
        String str2 = this.localizedString;
        StringBuilder sb = new StringBuilder("AutoReasonCodeDataWithDeliveryOption(substopId=");
        sb.append(str);
        sb.append(", deliveryOption=");
        sb.append(deliveryOption);
        sb.append(", localizedString=");
        return G$$ExternalSyntheticOutline0.m(sb, str2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
