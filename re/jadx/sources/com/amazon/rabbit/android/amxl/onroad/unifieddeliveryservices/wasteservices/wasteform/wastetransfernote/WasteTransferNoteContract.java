package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.wasteform.wastetransfernote;

import com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util.AddressType;
import com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util.EWCCode;
import com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util.wasteform.WasteFormDataHandler;
import com.amazon.rabbit.android.data.feedback.dao.FeedbackDaoConstants;
import com.amazon.rabbit.android.data.unifieddeliveryservices.ServiceReference;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WasteTransferNoteContract.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001d\u001a\u00020\tHÆ\u0003J\t\u0010\u001e\u001a\u00020\u000bHÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003JE\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001J\u0014\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010$\u001a\u00020%HÖ\u0081\u0004J\n\u0010&\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006'"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wasteform/wastetransfernote/WasteTransferNoteContract;", "", "title", "", "wasteFormDataHandler", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/WasteFormDataHandler;", "serviceReference", "Lcom/amazon/rabbit/android/data/unifieddeliveryservices/ServiceReference;", "ewcCode", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/EWCCode;", FeedbackDaoConstants.COL_ADDRESS_TYPE, "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/AddressType;", "countryCode", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/WasteFormDataHandler;Lcom/amazon/rabbit/android/data/unifieddeliveryservices/ServiceReference;Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/EWCCode;Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/AddressType;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getWasteFormDataHandler", "()Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/WasteFormDataHandler;", "getServiceReference", "()Lcom/amazon/rabbit/android/data/unifieddeliveryservices/ServiceReference;", "getEwcCode", "()Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/EWCCode;", "getAddressType", "()Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/AddressType;", "getCountryCode", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WasteTransferNoteContract {
    private final AddressType addressType;
    private final String countryCode;
    private final EWCCode ewcCode;
    private final ServiceReference serviceReference;
    private final String title;
    private final WasteFormDataHandler wasteFormDataHandler;

    public WasteTransferNoteContract(String title, WasteFormDataHandler wasteFormDataHandler, ServiceReference serviceReference, EWCCode ewcCode, AddressType addressType, String countryCode) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(wasteFormDataHandler, "wasteFormDataHandler");
        Intrinsics.checkNotNullParameter(serviceReference, "serviceReference");
        Intrinsics.checkNotNullParameter(ewcCode, "ewcCode");
        Intrinsics.checkNotNullParameter(addressType, "addressType");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        this.title = title;
        this.wasteFormDataHandler = wasteFormDataHandler;
        this.serviceReference = serviceReference;
        this.ewcCode = ewcCode;
        this.addressType = addressType;
        this.countryCode = countryCode;
    }

    public static /* synthetic */ WasteTransferNoteContract copy$default(WasteTransferNoteContract wasteTransferNoteContract, String str, WasteFormDataHandler wasteFormDataHandler, ServiceReference serviceReference, EWCCode eWCCode, AddressType addressType, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = wasteTransferNoteContract.title;
        }
        if ((i2 & 2) != 0) {
            wasteFormDataHandler = wasteTransferNoteContract.wasteFormDataHandler;
        }
        if ((i2 & 4) != 0) {
            serviceReference = wasteTransferNoteContract.serviceReference;
        }
        if ((i2 & 8) != 0) {
            eWCCode = wasteTransferNoteContract.ewcCode;
        }
        if ((i2 & 16) != 0) {
            addressType = wasteTransferNoteContract.addressType;
        }
        if ((i2 & 32) != 0) {
            str2 = wasteTransferNoteContract.countryCode;
        }
        AddressType addressType2 = addressType;
        String str3 = str2;
        return wasteTransferNoteContract.copy(str, wasteFormDataHandler, serviceReference, eWCCode, addressType2, str3);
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
    public final ServiceReference getServiceReference() {
        return this.serviceReference;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final EWCCode getEwcCode() {
        return this.ewcCode;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final AddressType getAddressType() {
        return this.addressType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCountryCode() {
        return this.countryCode;
    }

    public final WasteTransferNoteContract copy(String title, WasteFormDataHandler wasteFormDataHandler, ServiceReference serviceReference, EWCCode ewcCode, AddressType addressType, String countryCode) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(wasteFormDataHandler, "wasteFormDataHandler");
        Intrinsics.checkNotNullParameter(serviceReference, "serviceReference");
        Intrinsics.checkNotNullParameter(ewcCode, "ewcCode");
        Intrinsics.checkNotNullParameter(addressType, "addressType");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        return new WasteTransferNoteContract(title, wasteFormDataHandler, serviceReference, ewcCode, addressType, countryCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WasteTransferNoteContract)) {
            return false;
        }
        WasteTransferNoteContract wasteTransferNoteContract = (WasteTransferNoteContract) other;
        return Intrinsics.areEqual(this.title, wasteTransferNoteContract.title) && Intrinsics.areEqual(this.wasteFormDataHandler, wasteTransferNoteContract.wasteFormDataHandler) && this.serviceReference == wasteTransferNoteContract.serviceReference && Intrinsics.areEqual(this.ewcCode, wasteTransferNoteContract.ewcCode) && this.addressType == wasteTransferNoteContract.addressType && Intrinsics.areEqual(this.countryCode, wasteTransferNoteContract.countryCode);
    }

    public final AddressType getAddressType() {
        return this.addressType;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final EWCCode getEwcCode() {
        return this.ewcCode;
    }

    public final ServiceReference getServiceReference() {
        return this.serviceReference;
    }

    public final String getTitle() {
        return this.title;
    }

    public final WasteFormDataHandler getWasteFormDataHandler() {
        return this.wasteFormDataHandler;
    }

    public int hashCode() {
        return this.countryCode.hashCode() + ((this.addressType.hashCode() + ((this.ewcCode.hashCode() + ((this.serviceReference.hashCode() + ((this.wasteFormDataHandler.hashCode() + (this.title.hashCode() * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public String toString() {
        return "WasteTransferNoteContract(title=" + this.title + ", wasteFormDataHandler=" + this.wasteFormDataHandler + ", serviceReference=" + this.serviceReference + ", ewcCode=" + this.ewcCode + ", addressType=" + this.addressType + ", countryCode=" + this.countryCode + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
