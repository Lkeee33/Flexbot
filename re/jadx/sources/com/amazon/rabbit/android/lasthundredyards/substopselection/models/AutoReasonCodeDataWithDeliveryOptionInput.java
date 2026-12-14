package com.amazon.rabbit.android.lasthundredyards.substopselection.models;

import com.amazon.lastmile.itinerary.models.GuidancePhotoAttribute;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AutoReasonCodeDataWithDeliveryOptionInput.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/substopselection/models/AutoReasonCodeDataWithDeliveryOptionInput;", "", "autoReasonCodeDataWithDeliveryOption", "Lcom/amazon/rabbit/android/lasthundredyards/substopselection/models/AutoReasonCodeDataWithDeliveryOption;", "guidancePhotoAttribute", "Lcom/amazon/lastmile/itinerary/models/GuidancePhotoAttribute;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/GuidancePhotoAttribute;", "<init>", "(Lcom/amazon/rabbit/android/lasthundredyards/substopselection/models/AutoReasonCodeDataWithDeliveryOption;Lcom/amazon/lastmile/itinerary/models/GuidancePhotoAttribute;)V", "getAutoReasonCodeDataWithDeliveryOption", "()Lcom/amazon/rabbit/android/lasthundredyards/substopselection/models/AutoReasonCodeDataWithDeliveryOption;", "getGuidancePhotoAttribute", "()Lcom/amazon/lastmile/itinerary/models/GuidancePhotoAttribute;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "LastHundredYardsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AutoReasonCodeDataWithDeliveryOptionInput {
    private final AutoReasonCodeDataWithDeliveryOption autoReasonCodeDataWithDeliveryOption;
    private final GuidancePhotoAttribute guidancePhotoAttribute;

    public AutoReasonCodeDataWithDeliveryOptionInput(AutoReasonCodeDataWithDeliveryOption autoReasonCodeDataWithDeliveryOption, GuidancePhotoAttribute guidancePhotoAttribute) {
        Intrinsics.checkNotNullParameter(autoReasonCodeDataWithDeliveryOption, "autoReasonCodeDataWithDeliveryOption");
        this.autoReasonCodeDataWithDeliveryOption = autoReasonCodeDataWithDeliveryOption;
        this.guidancePhotoAttribute = guidancePhotoAttribute;
    }

    public static /* synthetic */ AutoReasonCodeDataWithDeliveryOptionInput copy$default(AutoReasonCodeDataWithDeliveryOptionInput autoReasonCodeDataWithDeliveryOptionInput, AutoReasonCodeDataWithDeliveryOption autoReasonCodeDataWithDeliveryOption, GuidancePhotoAttribute guidancePhotoAttribute, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            autoReasonCodeDataWithDeliveryOption = autoReasonCodeDataWithDeliveryOptionInput.autoReasonCodeDataWithDeliveryOption;
        }
        if ((i2 & 2) != 0) {
            guidancePhotoAttribute = autoReasonCodeDataWithDeliveryOptionInput.guidancePhotoAttribute;
        }
        return autoReasonCodeDataWithDeliveryOptionInput.copy(autoReasonCodeDataWithDeliveryOption, guidancePhotoAttribute);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AutoReasonCodeDataWithDeliveryOption getAutoReasonCodeDataWithDeliveryOption() {
        return this.autoReasonCodeDataWithDeliveryOption;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GuidancePhotoAttribute getGuidancePhotoAttribute() {
        return this.guidancePhotoAttribute;
    }

    public final AutoReasonCodeDataWithDeliveryOptionInput copy(AutoReasonCodeDataWithDeliveryOption autoReasonCodeDataWithDeliveryOption, GuidancePhotoAttribute guidancePhotoAttribute) {
        Intrinsics.checkNotNullParameter(autoReasonCodeDataWithDeliveryOption, "autoReasonCodeDataWithDeliveryOption");
        return new AutoReasonCodeDataWithDeliveryOptionInput(autoReasonCodeDataWithDeliveryOption, guidancePhotoAttribute);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AutoReasonCodeDataWithDeliveryOptionInput)) {
            return false;
        }
        AutoReasonCodeDataWithDeliveryOptionInput autoReasonCodeDataWithDeliveryOptionInput = (AutoReasonCodeDataWithDeliveryOptionInput) other;
        return Intrinsics.areEqual(this.autoReasonCodeDataWithDeliveryOption, autoReasonCodeDataWithDeliveryOptionInput.autoReasonCodeDataWithDeliveryOption) && Intrinsics.areEqual(this.guidancePhotoAttribute, autoReasonCodeDataWithDeliveryOptionInput.guidancePhotoAttribute);
    }

    public final AutoReasonCodeDataWithDeliveryOption getAutoReasonCodeDataWithDeliveryOption() {
        return this.autoReasonCodeDataWithDeliveryOption;
    }

    public final GuidancePhotoAttribute getGuidancePhotoAttribute() {
        return this.guidancePhotoAttribute;
    }

    public int hashCode() {
        int iHashCode = this.autoReasonCodeDataWithDeliveryOption.hashCode() * 31;
        GuidancePhotoAttribute guidancePhotoAttribute = this.guidancePhotoAttribute;
        return iHashCode + (guidancePhotoAttribute == null ? 0 : guidancePhotoAttribute.hashCode());
    }

    public String toString() {
        return "AutoReasonCodeDataWithDeliveryOptionInput(autoReasonCodeDataWithDeliveryOption=" + this.autoReasonCodeDataWithDeliveryOption + ", guidancePhotoAttribute=" + this.guidancePhotoAttribute + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
