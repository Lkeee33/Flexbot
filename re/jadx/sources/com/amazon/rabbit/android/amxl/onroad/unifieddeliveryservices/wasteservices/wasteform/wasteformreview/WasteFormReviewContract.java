package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.wasteform.wasteformreview;

import a.J$$ExternalSyntheticOutline0;
import a.L$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util.wasteform.WasteFormDataHandler;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WasteFormReviewContract.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteform/wasteformreview/WasteFormReviewContract;", "", "title", "", "wasteFormDataHandler", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/WasteFormDataHandler;", "getStationManagerSignature", "", "wasteFormTriggerButton", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/WasteFormDataHandler;ZLjava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getWasteFormDataHandler", "()Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/WasteFormDataHandler;", "getGetStationManagerSignature", "()Z", "getWasteFormTriggerButton", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WasteFormReviewContract {
    private final boolean getStationManagerSignature;
    private final String title;
    private final WasteFormDataHandler wasteFormDataHandler;
    private final String wasteFormTriggerButton;

    public WasteFormReviewContract(String title, WasteFormDataHandler wasteFormDataHandler, boolean z2, String str) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(wasteFormDataHandler, "wasteFormDataHandler");
        this.title = title;
        this.wasteFormDataHandler = wasteFormDataHandler;
        this.getStationManagerSignature = z2;
        this.wasteFormTriggerButton = str;
    }

    public /* synthetic */ WasteFormReviewContract(String str, WasteFormDataHandler wasteFormDataHandler, boolean z2, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, wasteFormDataHandler, z2, (i2 & 8) != 0 ? null : str2);
    }

    public static /* synthetic */ WasteFormReviewContract copy$default(WasteFormReviewContract wasteFormReviewContract, String str, WasteFormDataHandler wasteFormDataHandler, boolean z2, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = wasteFormReviewContract.title;
        }
        if ((i2 & 2) != 0) {
            wasteFormDataHandler = wasteFormReviewContract.wasteFormDataHandler;
        }
        if ((i2 & 4) != 0) {
            z2 = wasteFormReviewContract.getStationManagerSignature;
        }
        if ((i2 & 8) != 0) {
            str2 = wasteFormReviewContract.wasteFormTriggerButton;
        }
        return wasteFormReviewContract.copy(str, wasteFormDataHandler, z2, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final WasteFormDataHandler getWasteFormDataHandler() {
        return this.wasteFormDataHandler;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getGetStationManagerSignature() {
        return this.getStationManagerSignature;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getWasteFormTriggerButton() {
        return this.wasteFormTriggerButton;
    }

    public final WasteFormReviewContract copy(String title, WasteFormDataHandler wasteFormDataHandler, boolean getStationManagerSignature, String wasteFormTriggerButton) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(wasteFormDataHandler, "wasteFormDataHandler");
        return new WasteFormReviewContract(title, wasteFormDataHandler, getStationManagerSignature, wasteFormTriggerButton);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WasteFormReviewContract)) {
            return false;
        }
        WasteFormReviewContract wasteFormReviewContract = (WasteFormReviewContract) other;
        return Intrinsics.areEqual(this.title, wasteFormReviewContract.title) && Intrinsics.areEqual(this.wasteFormDataHandler, wasteFormReviewContract.wasteFormDataHandler) && this.getStationManagerSignature == wasteFormReviewContract.getStationManagerSignature && Intrinsics.areEqual(this.wasteFormTriggerButton, wasteFormReviewContract.wasteFormTriggerButton);
    }

    public final boolean getGetStationManagerSignature() {
        return this.getStationManagerSignature;
    }

    public final String getTitle() {
        return this.title;
    }

    public final WasteFormDataHandler getWasteFormDataHandler() {
        return this.wasteFormDataHandler;
    }

    public final String getWasteFormTriggerButton() {
        return this.wasteFormTriggerButton;
    }

    public int hashCode() {
        int iM = J$$ExternalSyntheticOutline0.m((this.wasteFormDataHandler.hashCode() + (this.title.hashCode() * 31)) * 31, 31, this.getStationManagerSignature);
        String str = this.wasteFormTriggerButton;
        return iM + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        String str = this.title;
        WasteFormDataHandler wasteFormDataHandler = this.wasteFormDataHandler;
        boolean z2 = this.getStationManagerSignature;
        String str2 = this.wasteFormTriggerButton;
        StringBuilder sb = new StringBuilder("WasteFormReviewContract(title=");
        sb.append(str);
        sb.append(", wasteFormDataHandler=");
        sb.append(wasteFormDataHandler);
        sb.append(", getStationManagerSignature=");
        return L$$ExternalSyntheticOutline0.m(", wasteFormTriggerButton=", str2, CrashDetailKeys.CLOSED_PARENTHESIS, sb, z2);
    }
}
